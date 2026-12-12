package core;

import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.stream.ImageInputStream;
import javax.imageio.stream.ImageOutputStream;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;

/**
 * Turns an uploaded image into a product photo: a square JPEG (center crop) of at most {@link #SIZE} pixels.
 * Re-encoding also drops any metadata in the upload, such as the camera's GPS location.
 */
public final class PhotoProcessor {
    public static final int SIZE = 800;
    private static final int MIN_SIDE = 100;
    private static final long MAX_PIXELS = 50_000_000L;
    private static final Set<String> FORMATS = Set.of("jpeg", "png", "gif");

    private PhotoProcessor() {
    }

    /** The upload is not an image we can use; the message is shown to the admin. */
    public static class BadImageException extends Exception {
        public BadImageException(String message) {
            super(message);
        }
    }

    public static byte[] toSquareJpeg(byte[] upload) throws BadImageException {
        BufferedImage source = decode(upload);
        int side = Math.min(source.getWidth(), source.getHeight());
        if (side < MIN_SIDE) {
            throw new BadImageException("The photo is too small. Use one at least " + MIN_SIDE + " pixels wide and tall.");
        }
        int x = (source.getWidth() - side) / 2;
        int y = (source.getHeight() - side) / 2;
        int out = Math.min(SIZE, side);

        BufferedImage square = new BufferedImage(out, out, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = square.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        g.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g.setColor(Color.WHITE); // background for transparent PNG/GIF pixels
        g.fillRect(0, 0, out, out);
        g.transform(orientation(exifOrientation(upload), out));
        g.drawImage(source, 0, 0, out, out, x, y, x + side, y + side, null);
        g.dispose();
        return encodeJpeg(square);
    }

    private static BufferedImage decode(byte[] upload) throws BadImageException {
        try (ImageInputStream in = ImageIO.createImageInputStream(new ByteArrayInputStream(upload))) {
            Iterator<ImageReader> readers = in == null ? null : ImageIO.getImageReaders(in);
            if (readers == null || !readers.hasNext()) {
                throw new BadImageException("That file isn't a photo we can read. Upload a JPEG, PNG or GIF image.");
            }
            ImageReader reader = readers.next();
            try {
                if (!FORMATS.contains(reader.getFormatName().toLowerCase(Locale.ROOT))) {
                    throw new BadImageException("Upload a JPEG, PNG or GIF image.");
                }
                reader.setInput(in, true, true);
                long pixels = (long) reader.getWidth(0) * reader.getHeight(0);
                if (pixels > MAX_PIXELS) {
                    throw new BadImageException("The photo is too large. Use one under 50 megapixels.");
                }
                BufferedImage image = reader.read(0);
                if (image == null) {
                    throw new BadImageException("That photo couldn't be read. Try saving it as a JPEG or PNG.");
                }
                return image;
            } finally {
                reader.dispose();
            }
        } catch (IOException | RuntimeException e) {
            throw new BadImageException("That photo couldn't be read. Try saving it as a JPEG or PNG.");
        }
    }

    private static byte[] encodeJpeg(BufferedImage image) {
        ImageWriter writer = ImageIO.getImageWritersByFormatName("jpeg").next();
        ImageWriteParam param = writer.getDefaultWriteParam();
        param.setCompressionMode(ImageWriteParam.MODE_EXPLICIT);
        param.setCompressionQuality(0.88f);
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (ImageOutputStream out = ImageIO.createImageOutputStream(bytes)) {
            writer.setOutput(out);
            writer.write(null, new IIOImage(image, null, null), param);
        } catch (IOException e) {
            throw new IllegalStateException("JPEG encoding failed", e);
        } finally {
            writer.dispose();
        }
        return bytes.toByteArray();
    }

    /**
     * Phones often store photos sideways with an EXIF "orientation" tag saying how to turn them.
     * Returns that tag (1 to 8) from a JPEG, or 1 (upright) when there is none.
     */
    static int exifOrientation(byte[] b) {
        if (b.length < 4 || (b[0] & 0xFF) != 0xFF || (b[1] & 0xFF) != 0xD8) {
            return 1;
        }
        int pos = 2;
        while (pos + 4 <= b.length && (b[pos] & 0xFF) == 0xFF) {
            int marker = b[pos + 1] & 0xFF;
            int length = ((b[pos + 2] & 0xFF) << 8) | (b[pos + 3] & 0xFF);
            if (marker == 0xDA || length < 2) {
                break; // image data starts; no more metadata segments
            }
            int start = pos + 4;
            if (marker == 0xE1 && start + 14 <= b.length && start + length - 2 <= b.length
                    && b[start] == 'E' && b[start + 1] == 'x' && b[start + 2] == 'i' && b[start + 3] == 'f') {
                return tiffOrientation(b, start + 6, start + length - 2);
            }
            pos += 2 + length;
        }
        return 1;
    }

    private static int tiffOrientation(byte[] b, int tiff, int end) {
        boolean little = b[tiff] == 'I' && b[tiff + 1] == 'I';
        if (!little && !(b[tiff] == 'M' && b[tiff + 1] == 'M')) {
            return 1;
        }
        int ifd = tiff + (int) read32(b, tiff + 4, little);
        if (ifd < tiff || ifd + 2 > end) {
            return 1;
        }
        int entries = read16(b, ifd, little);
        for (int i = 0; i < entries; i++) {
            int entry = ifd + 2 + i * 12;
            if (entry + 12 > end) {
                break;
            }
            if (read16(b, entry, little) == 0x0112) {
                int value = read16(b, entry + 8, little);
                return value >= 1 && value <= 8 ? value : 1;
            }
        }
        return 1;
    }

    private static int read16(byte[] b, int at, boolean little) {
        int b0 = b[at] & 0xFF, b1 = b[at + 1] & 0xFF;
        return little ? (b1 << 8) | b0 : (b0 << 8) | b1;
    }

    private static long read32(byte[] b, int at, boolean little) {
        long first = read16(b, at, little), second = read16(b, at + 2, little);
        return little ? (second << 16) | first : (first << 16) | second;
    }

    /** The transform that turns an n x n square stored with the given EXIF orientation upright. */
    static AffineTransform orientation(int exif, int n) {
        return switch (exif) {
            case 2 -> new AffineTransform(-1, 0, 0, 1, n, 0);  // mirrored
            case 3 -> new AffineTransform(-1, 0, 0, -1, n, n); // upside down
            case 4 -> new AffineTransform(1, 0, 0, -1, 0, n);  // mirrored, upside down
            case 5 -> new AffineTransform(0, 1, 1, 0, 0, 0);   // mirrored, turned
            case 6 -> new AffineTransform(0, 1, -1, 0, n, 0);  // needs a quarter turn clockwise
            case 7 -> new AffineTransform(0, -1, -1, 0, n, n); // mirrored, turned
            case 8 -> new AffineTransform(0, -1, 1, 0, 0, n);  // needs a quarter turn counter-clockwise
            default -> new AffineTransform();
        };
    }
}
