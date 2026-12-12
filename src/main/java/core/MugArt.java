package core;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Draws a mug illustration as SVG from a product's name, color and size, so every product
 * (including ones the admin adds later) gets a matching picture without uploading images.
 *
 * <ul>
 *   <li>Color: a palette name ("Sage Green"), a hex code ("#7a2738"), or any name containing a
 *       basic color word ("Pastel Blue").</li>
 *   <li>Size (oz): small sizes draw a short espresso cup, large sizes a tall latte mug.</li>
 *   <li>Design: picked from words in the name: stripe, pinstripe, dot, heart, wave, mountain,
 *       galaxy/star, botanical/leaf, sunrise/sunset, speckled, gingham, terrazzo, monogram,
 *       dipped. A "phrase in quotes" in the name is printed on the mug.</li>
 * </ul>
 */
public final class MugArt {

    private static final Map<String, String> PALETTE = new LinkedHashMap<>();
    private static final Map<String, String> BASIC = new LinkedHashMap<>();
    private static final Pattern HEX = Pattern.compile("#([0-9a-fA-F]{6}|[0-9a-fA-F]{3})");
    private static final Pattern QUOTED = Pattern.compile("[\"“”]([^\"“”]{1,40})[\"“”]");

    static {
        PALETTE.put("Ceramic White", "#f3efe8");
        PALETTE.put("Cream", "#efe4cc");
        PALETTE.put("Speckled Oat", "#dccfb6");
        PALETTE.put("Sand", "#d6c2a0");
        PALETTE.put("Butter Yellow", "#f2d675");
        PALETTE.put("Mustard Yellow", "#d4a02a");
        PALETTE.put("Coral", "#ee8a6c");
        PALETTE.put("Terracotta", "#c56a4c");
        PALETTE.put("Blush Pink", "#ecbcbc");
        PALETTE.put("Rose Gold", "#d6a596");
        PALETTE.put("Burgundy", "#7b2b3a");
        PALETTE.put("Lavender", "#b8a9d9");
        PALETTE.put("Sky Blue", "#93c6e4");
        PALETTE.put("Ocean Blue", "#2e6e9e");
        PALETTE.put("Cobalt", "#2a4aa8");
        PALETTE.put("Navy", "#23304d");
        PALETTE.put("Teal", "#2a8a88");
        PALETTE.put("Mint", "#a9dcc6");
        PALETTE.put("Sage Green", "#9db08a");
        PALETTE.put("Forest Green", "#2f5b45");
        PALETTE.put("Slate Gray", "#6b7684");
        PALETTE.put("Charcoal", "#3b3f46");
        PALETTE.put("Matte Black", "#26262a");
        PALETTE.put("Sunshine Yellow", "#f4c814");
        PALETTE.put("Apple Green", "#7fae35");
        PALETTE.put("Turquoise", "#2fa3d3");
        PALETTE.put("Seafoam", "#6aa596");
        PALETTE.put("Honey Brown", "#8a5427");

        BASIC.put("white", "#f3efe8");
        BASIC.put("black", "#26262a");
        BASIC.put("gray", "#808891");
        BASIC.put("grey", "#808891");
        BASIC.put("silver", "#c0c4c8");
        BASIC.put("gold", "#d4af37");
        BASIC.put("red", "#c0392b");
        BASIC.put("orange", "#e67e22");
        BASIC.put("yellow", "#f1c40f");
        BASIC.put("green", "#4f8a5b");
        BASIC.put("blue", "#3a6ea5");
        BASIC.put("purple", "#7d5ba6");
        BASIC.put("pink", "#e8a0b4");
        BASIC.put("brown", "#8a5a3c");
    }

    private MugArt() {
    }

    /** Named colors offered to the admin (any other name or a hex code also works). */
    public static List<String> paletteNames() {
        return new ArrayList<>(PALETTE.keySet());
    }

    /** Resolves a color name to a hex code. Always returns a safe "#rrggbb" value. */
    public static String colorHex(String color) {
        if (color == null || color.isBlank()) {
            return "#c9c2b8";
        }
        String c = color.trim();
        for (Map.Entry<String, String> e : PALETTE.entrySet()) {
            if (e.getKey().equalsIgnoreCase(c)) {
                return e.getValue();
            }
        }
        Matcher m = HEX.matcher(c);
        if (m.matches()) {
            String h = m.group(1).toLowerCase(Locale.ROOT);
            if (h.length() == 3) {
                h = "" + h.charAt(0) + h.charAt(0) + h.charAt(1) + h.charAt(1) + h.charAt(2) + h.charAt(2);
            }
            return "#" + h;
        }
        String lower = c.toLowerCase(Locale.ROOT);
        for (Map.Entry<String, String> e : PALETTE.entrySet()) {
            if (lower.contains(e.getKey().toLowerCase(Locale.ROOT))) {
                return e.getValue();
            }
        }
        for (Map.Entry<String, String> e : BASIC.entrySet()) {
            if (lower.contains(e.getKey())) {
                return e.getValue();
            }
        }
        // Unknown name: derive a stable soft color from it.
        float hue = Math.floorMod(lower.hashCode(), 360) / 360f;
        int rgb = java.awt.Color.HSBtoRGB(hue, 0.35f, 0.78f);
        return hex((rgb >> 16) & 255, (rgb >> 8) & 255, rgb & 255);
    }

    /** A pale background tint of the given hex color. */
    public static String tint(String hex) {
        return mix(hex, "#fbf8f3", 0.80);
    }

    /** Renders the mug as a standalone 400x400 SVG document. */
    public static String svg(String name, String color, int sizeOz) {
        String n = name == null ? "" : name;
        return new Renderer(n.hashCode(), n, colorHex(color), sizeOz).render();
    }

    // ---------------------------------------------------------------- color math

    private static int[] rgb(String hex) {
        int v = Integer.parseInt(hex.substring(1), 16);
        return new int[]{(v >> 16) & 255, (v >> 8) & 255, v & 255};
    }

    private static String hex(int r, int g, int b) {
        return String.format(Locale.ROOT, "#%02x%02x%02x", clamp8(r), clamp8(g), clamp8(b));
    }

    private static int clamp8(int v) {
        return Math.max(0, Math.min(255, v));
    }

    /** Darker (factor &lt; 1) version of a color. */
    static String shade(String hex, double factor) {
        int[] c = rgb(hex);
        return hex((int) Math.round(c[0] * factor), (int) Math.round(c[1] * factor), (int) Math.round(c[2] * factor));
    }

    /** Blend of two colors; weight is the share of {@code other}. */
    static String mix(String hex, String other, double weight) {
        int[] a = rgb(hex);
        int[] b = rgb(other);
        return hex((int) Math.round(a[0] + (b[0] - a[0]) * weight),
                (int) Math.round(a[1] + (b[1] - a[1]) * weight),
                (int) Math.round(a[2] + (b[2] - a[2]) * weight));
    }

    /** WCAG relative luminance, 0 (black) to 1 (white). */
    static double luminance(String hex) {
        int[] c = rgb(hex);
        double[] lin = new double[3];
        for (int i = 0; i < 3; i++) {
            double s = c[i] / 255.0;
            lin[i] = s <= 0.03928 ? s / 12.92 : Math.pow((s + 0.055) / 1.055, 2.4);
        }
        return 0.2126 * lin[0] + 0.7152 * lin[1] + 0.0722 * lin[2];
    }

    private static String esc(String text) {
        return text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                .replace("\"", "&quot;").replace("'", "&#39;");
    }

    // ---------------------------------------------------------------- drawing

    private static final class Renderer {
        private static final String PAPER = "#fbf7f0";

        private final StringBuilder s = new StringBuilder(16_000);
        private final String name;
        private final String base;
        private final String ink;
        private final Random rnd;
        private final double w;
        private final double h;
        private final double cx;
        private final double top;
        private final double bottom;
        private final double left;
        private final double right;
        private final double ry;

        Renderer(long seed, String name, String base, int sizeOz) {
            this.name = name;
            this.base = base;
            this.rnd = new Random(seed);
            this.ink = luminance(base) > 0.42 ? "#26324a" : PAPER;
            double oz = Math.max(2, Math.min(32, sizeOz <= 0 ? 12 : sizeOz));
            this.h = clamp(100 + 6.5 * oz, 120, 245);
            this.w = clamp(140 + 3.5 * oz, 150, 215);
            this.bottom = 336;
            this.top = bottom - h;
            this.cx = 182;
            this.left = cx - w / 2;
            this.right = cx + w / 2;
            this.ry = w * 0.13;
        }

        // Cylinder mapping: u runs 0..1 across the visible front (left edge to right edge),
        // v is a height on the mug; points on the front bulge down like the rim ellipse.
        private double x(double u) {
            return cx - (w / 2) * Math.cos(Math.PI * u);
        }

        private double y(double u, double v) {
            return v + ry * Math.sin(Math.PI * u);
        }

        private double squash(double u) {
            return Math.max(0.15, Math.sin(Math.PI * u));
        }

        String render() {
            String body = "M" + f(left) + "," + f(top) + " L" + f(left) + "," + f(bottom)
                    + " A" + f(w / 2) + "," + f(ry) + " 0 0 0 " + f(right) + "," + f(bottom)
                    + " L" + f(right) + "," + f(top) + " Z";

            s.append("<svg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 400 400' width='400' height='400'>");
            s.append("<title>").append(esc(name)).append("</title><defs>");
            s.append("<clipPath id='body'><path d='").append(body).append("'/></clipPath>");
            s.append("<linearGradient id='wrap' x1='0' x2='1' y1='0' y2='0'>")
                    .append("<stop offset='0' stop-color='#000' stop-opacity='.34'/>")
                    .append("<stop offset='.14' stop-color='#000' stop-opacity='.1'/>")
                    .append("<stop offset='.3' stop-color='#fff' stop-opacity='.16'/>")
                    .append("<stop offset='.46' stop-color='#fff' stop-opacity='0'/>")
                    .append("<stop offset='.8' stop-color='#000' stop-opacity='.08'/>")
                    .append("<stop offset='1' stop-color='#000' stop-opacity='.36'/>")
                    .append("</linearGradient>");
            s.append("<linearGradient id='inside' x1='0' y1='0' x2='0' y2='1'>")
                    .append("<stop offset='0' stop-color='#f6f1e9'/>")
                    .append("<stop offset='.55' stop-color='#e8e0d4'/>")
                    .append("<stop offset='1' stop-color='#c9bfb0'/>")
                    .append("</linearGradient>");
            s.append("<filter id='shadow' x='-30%' y='-80%' width='160%' height='260%'><feGaussianBlur stdDeviation='8'/></filter>");
            s.append("<filter id='soft'><feGaussianBlur stdDeviation='1.6'/></filter>");
            s.append("</defs>");

            ellipse(cx + w * 0.1, bottom + ry * 0.75, w * 0.66, ry * 0.55 + 7, "#3b2f25", 0.22, " filter='url(#shadow)'");
            handle();

            s.append("<path d='").append(body).append("' fill='").append(base).append("'/>");
            s.append("<g clip-path='url(#body)'>");
            design();
            rect(left, top - ry, w, h + 2 * ry + 4, "url(#wrap)", 1);
            s.append("<rect x='").append(f(left + w * 0.17)).append("' y='").append(f(top))
                    .append("' width='").append(f(w * 0.07)).append("' height='").append(f(h + ry))
                    .append("' fill='#fff' opacity='.22' filter='url(#soft)'/>");
            rect(left + w * 0.27, top, w * 0.018, h + ry, "#fff", 0.14);
            s.append("</g>");

            // foot line
            s.append("<path d='M").append(f(left)).append(',').append(f(bottom))
                    .append(" A").append(f(w / 2)).append(',').append(f(ry)).append(" 0 0 0 ")
                    .append(f(right)).append(',').append(f(bottom))
                    .append("' fill='none' stroke='").append(shade(base, 0.6))
                    .append("' stroke-opacity='.45' stroke-width='2'/>");

            // rim and the inside of the mug
            double t = Math.max(6, w * 0.035);
            ellipse(cx, top, w / 2, ry, mix(base, "#ffffff", 0.18), 1,
                    " stroke='" + shade(base, 0.8) + "' stroke-width='1'");
            ellipse(cx, top + t * 0.25, w / 2 - t, ry - t * 0.55, "url(#inside)", 1, "");
            double a1 = Math.toRadians(200);
            double a2 = Math.toRadians(262);
            double gx = w / 2 * 0.985;
            double gy = ry * 0.97;
            s.append("<path d='M").append(f(cx + gx * Math.cos(a1))).append(',').append(f(top + gy * Math.sin(a1)))
                    .append(" A").append(f(gx)).append(',').append(f(gy)).append(" 0 0 1 ")
                    .append(f(cx + gx * Math.cos(a2))).append(',').append(f(top + gy * Math.sin(a2)))
                    .append("' fill='none' stroke='#fff' stroke-opacity='.55' stroke-width='1.6' stroke-linecap='round'/>");

            s.append("</svg>");
            return s.toString();
        }

        private void handle() {
            double y1 = top + h * 0.22;
            double y2 = top + h * 0.66;
            double bx = right + w * 0.44;
            String d = "M" + f(right - 10) + "," + f(y1)
                    + " C" + f(bx) + "," + f(y1 - h * 0.08) + " " + f(bx) + "," + f(y2 + h * 0.08)
                    + " " + f(right - 10) + "," + f(y2);
            double hw = w * 0.11;
            stroke(d, shade(base, 0.72), hw, 1);
            stroke(d, base, hw * 0.62, 1);
            stroke(d, mix(base, "#ffffff", 0.45), hw * 0.16, 0.55);
        }

        private void design() {
            String n = name.toLowerCase(Locale.ROOT);
            Matcher quoted = QUOTED.matcher(name);
            if (quoted.find() && !quoted.group(1).isBlank()) {
                quote(quoted.group(1).trim());
            } else if (has(n, "monogram", "initial")) {
                monogram();
            } else if (has(n, "dipped", "two-tone", "two tone")) {
                dipped();
            } else if (has(n, "terrazzo", "confetti")) {
                terrazzo();
            } else if (has(n, "pinstripe")) {
                pinstripes();
            } else if (has(n, "stripe", "breton")) {
                stripes();
            } else if (has(n, "gingham", "check", "plaid")) {
                gingham();
            } else if (has(n, "dot", "polka", "spot")) {
                dots();
            } else if (has(n, "heart", "love")) {
                hearts();
            } else if (has(n, "wave", "ocean", "sea")) {
                waves();
            } else if (has(n, "mountain", "alpine", "peak", "summit")) {
                mountains();
            } else if (has(n, "galaxy", "star", "night", "moon")) {
                stars();
            } else if (has(n, "botanical", "leaf", "leaves", "fern", "garden", "floral")) {
                leaves();
            } else if (has(n, "sunrise", "sunset", "sun")) {
                sun();
            } else if (has(n, "speckle", "stoneware", "oat")) {
                speckles();
            } else {
                bands();
            }
        }

        /** True when any keyword starts a word in the lower-cased name. */
        private static boolean has(String lowerName, String... keywords) {
            for (String k : keywords) {
                if (Pattern.compile("\\b" + Pattern.quote(k)).matcher(lowerName).find()) {
                    return true;
                }
            }
            return false;
        }

        // ------------------------------------------------------------ designs

        private void bands() {
            band(top + h * 0.15, h * 0.028, ink, 0.85);
            band(top + h * 0.205, h * 0.011, ink, 0.85);
            band(bottom - h * 0.13, h * 0.011, ink, 0.85);
        }

        private void stripes() {
            for (double v = top + h * 0.16; v < bottom + ry; v += h * 0.13) {
                band(v, h * 0.05, ink, 0.9);
            }
        }

        private void pinstripes() {
            int n = 18;
            for (int i = 1; i < n; i++) {
                double u = i / (double) n;
                double sw = 2.6 * squash(u);
                rect(x(u) - sw / 2, top - ry, sw, h + 2 * ry + 4, ink, 0.85);
            }
        }

        private void dots() {
            double r = w * 0.03;
            int row = 0;
            for (double v = top + h * 0.17; v < bottom + ry * 0.4; v += h * 0.145, row++) {
                int n = 8;
                double offset = row % 2 == 0 ? 0.3 : 0.8;
                for (int j = 0; j < n; j++) {
                    double u = (j + offset) / n;
                    if (u < 1) {
                        ellipse(x(u), y(u, v), r * squash(u), r, ink, 0.92, "");
                    }
                }
            }
        }

        private void hearts() {
            double sz = w * 0.032;
            String heart = "M0," + f(0.9 * sz)
                    + " C" + f(-1.25 * sz) + "," + f(0.05 * sz) + " " + f(-0.85 * sz) + "," + f(-0.95 * sz) + " 0," + f(-0.3 * sz)
                    + " C" + f(0.85 * sz) + "," + f(-0.95 * sz) + " " + f(1.25 * sz) + "," + f(0.05 * sz) + " 0," + f(0.9 * sz) + " Z";
            int row = 0;
            for (double v = top + h * 0.2; v < bottom + ry * 0.3; v += h * 0.17, row++) {
                int n = 6;
                double offset = row % 2 == 0 ? 0.35 : 0.85;
                for (int j = 0; j < n; j++) {
                    double u = (j + offset) / n;
                    if (u < 1) {
                        s.append("<path transform='translate(").append(f(x(u))).append(',').append(f(y(u, v)))
                                .append(") scale(").append(f2(squash(u))).append(",1)' d='").append(heart)
                                .append("' fill='").append(ink).append("' fill-opacity='.9'/>");
                    }
                }
            }
        }

        private void waves() {
            for (int k = 0; k < 4; k++) {
                double v0 = top + h * (0.3 + 0.155 * k);
                double amp = h * 0.032;
                StringBuilder d = new StringBuilder();
                for (int i = 0; i <= 100; i++) {
                    double u = i / 100.0;
                    double py = y(u, v0) + amp * Math.sin(2 * Math.PI * 2.5 * u + k * 0.9);
                    d.append(i == 0 ? "M" : " L").append(f(x(u))).append(',').append(f(py));
                }
                s.append("<path d='").append(d).append("' fill='none' stroke='").append(ink)
                        .append("' stroke-width='").append(f(w * 0.018))
                        .append("' stroke-linecap='round' stroke-opacity='.9'/>");
            }
        }

        private void mountains() {
            double horizon = top + h * 0.8;
            ellipse(x(0.66), y(0.66, top + h * 0.28), w * 0.065, w * 0.065, ink, 0.9, "");
            ridge(new double[][]{{0.12, 0.36}, {0.36, 0.48}, {0.6, 0.34}, {0.86, 0.42}}, 1.6, horizon,
                    shade(base, 0.72), true);
            ridge(new double[][]{{0.0, 0.2}, {0.25, 0.27}, {0.5, 0.22}, {0.74, 0.3}, {1.0, 0.18}}, 1.9, horizon,
                    shade(base, 0.52), false);
        }

        private double ridgeHeight(double[][] peaks, double slope, double u) {
            double best = 0;
            for (double[] p : peaks) {
                best = Math.max(best, p[1] - Math.abs(u - p[0]) * slope);
            }
            return best;
        }

        private void ridge(double[][] peaks, double slope, double horizon, String fill, boolean snow) {
            StringBuilder d = new StringBuilder("M" + f(x(0)) + "," + f(bottom + ry + 4));
            for (int i = 0; i <= 240; i++) {
                double u = i / 240.0;
                d.append(" L").append(f(x(u))).append(',').append(f(y(u, horizon) - ridgeHeight(peaks, slope, u) * h));
            }
            d.append(" L").append(f(x(1))).append(',').append(f(bottom + ry + 4)).append(" Z");
            s.append("<path d='").append(d).append("' fill='").append(fill).append("'/>");
            if (!snow) {
                return;
            }
            double dh = 0.07;
            double du = dh / slope;
            for (double[] p : peaks) {
                double pu = p[0];
                double ph = p[1];
                s.append("<path d='M").append(pt(pu - du, horizon, ph - dh))
                        .append(" L").append(pt(pu, horizon, ph))
                        .append(" L").append(pt(pu + du, horizon, ph - dh))
                        .append(" L").append(pt(pu + du * 0.35, horizon, ph - dh * 0.65))
                        .append(" L").append(pt(pu - du * 0.3, horizon, ph - dh * 0.8))
                        .append(" Z' fill='").append(PAPER).append("'/>");
            }
        }

        private String pt(double u, double horizon, double height) {
            return f(x(u)) + "," + f(y(u, horizon) - height * h);
        }

        private void stars() {
            double mx = x(0.3);
            double my = y(0.3, top + h * 0.32);
            double r = w * 0.075;
            s.append("<path d='M").append(f(mx)).append(',').append(f(my - r))
                    .append(" A").append(f(r)).append(',').append(f(r)).append(" 0 1 0 ").append(f(mx)).append(',').append(f(my + r))
                    .append(" A").append(f(r * 0.62)).append(',').append(f(r)).append(" 0 1 1 ").append(f(mx)).append(',').append(f(my - r))
                    .append(" Z' fill='").append(ink).append("'/>");
            for (int i = 0; i < 34; i++) {
                double u = 0.04 + rnd.nextDouble() * 0.92;
                double v = top + h * 0.1 + rnd.nextDouble() * h * 0.95;
                double px = x(u);
                double py = y(u, v);
                double size = 0.7 + rnd.nextDouble() * 1.9;
                double opacity = 0.55 + rnd.nextDouble() * 0.45;
                if (Math.hypot(px - mx, py - my) < r * 1.6) {
                    continue;
                }
                if (size > 2.1) {
                    double sp = size * 2.3;
                    double sx = sp * squash(u);
                    s.append("<path d='M").append(f(px)).append(',').append(f(py - sp))
                            .append(" Q").append(f(px)).append(',').append(f(py)).append(' ').append(f(px + sx)).append(',').append(f(py))
                            .append(" Q").append(f(px)).append(',').append(f(py)).append(' ').append(f(px)).append(',').append(f(py + sp))
                            .append(" Q").append(f(px)).append(',').append(f(py)).append(' ').append(f(px - sx)).append(',').append(f(py))
                            .append(" Q").append(f(px)).append(',').append(f(py)).append(' ').append(f(px)).append(',').append(f(py - sp))
                            .append(" Z' fill='").append(ink).append("' fill-opacity='").append(f2(opacity)).append("'/>");
                } else {
                    ellipse(px, py, size * squash(u), size, ink, opacity, "");
                }
            }
        }

        private void speckles() {
            for (int i = 0; i < 130; i++) {
                double u = rnd.nextDouble();
                double v = top + rnd.nextDouble() * (h + ry);
                double r = 0.5 + Math.pow(rnd.nextDouble(), 2) * 1.7;
                ellipse(x(u), y(u, v), r * squash(u), r, "#4a3b2e", 0.3 + rnd.nextDouble() * 0.45, "");
            }
        }

        private void gingham() {
            double g = h * 0.1;
            for (double v = top - ry; v < bottom + ry; v += g * 2) {
                band(v, g, ink, 0.32);
            }
            int n = 14;
            for (int i = 0; i < n; i += 2) {
                double x1 = x(i / (double) n);
                double x2 = x((i + 1) / (double) n);
                rect(x1, top - ry, x2 - x1, h + 2 * ry + 4, ink, 0.32);
            }
        }

        private void leaves() {
            double[] positions = {0.1, 0.3, 0.5, 0.7, 0.9};
            for (int i = 0; i < positions.length; i++) {
                double u = positions[i] + (rnd.nextDouble() - 0.5) * 0.04;
                double sh = h * (0.42 + rnd.nextDouble() * 0.22) * (i % 2 == 0 ? 1 : 0.85);
                double bend = (rnd.nextDouble() - 0.5) * 18;
                s.append("<g transform='translate(").append(f(x(u))).append(',').append(f(y(u, bottom - h * 0.04)))
                        .append(") scale(").append(f2(squash(u))).append(",1)' fill='").append(ink).append("'>");
                s.append("<path d='M0,0 Q").append(f(bend * 0.2)).append(',').append(f(-sh * 0.55)).append(' ')
                        .append(f(bend)).append(',').append(f(-sh)).append("' fill='none' stroke='").append(ink)
                        .append("' stroke-width='1.8' stroke-linecap='round'/>");
                double leaf = w * 0.055;
                int k = 0;
                for (double t = 0.22; t < 0.95; t += 0.14, k++) {
                    double lx = 2 * (1 - t) * t * (bend * 0.2) + t * t * bend;
                    double ly = 2 * (1 - t) * t * (-sh * 0.55) + t * t * (-sh);
                    double side = k % 2 == 0 ? 1 : -1;
                    double lw = leaf * (1.1 - t * 0.5);
                    double ecx = lx + side * lw * 0.85;
                    s.append("<ellipse cx='").append(f(ecx)).append("' cy='").append(f(ly))
                            .append("' rx='").append(f(lw)).append("' ry='").append(f(lw * 0.42))
                            .append("' transform='rotate(").append(f(side * -35)).append(' ').append(f(ecx)).append(' ').append(f(ly))
                            .append(")'/>");
                }
                s.append("<ellipse cx='").append(f(bend)).append("' cy='").append(f(-sh - leaf * 0.5))
                        .append("' rx='").append(f(leaf * 0.36)).append("' ry='").append(f(leaf * 0.8)).append("'/>");
                s.append("</g>");
            }
        }

        private void sun() {
            double horizon = top + h * 0.6;
            double r = w * 0.16;
            double yh = y(0.5, horizon);
            s.append("<path d='M").append(f(cx - r)).append(',').append(f(yh))
                    .append(" A").append(f(r)).append(',').append(f(r)).append(" 0 0 1 ").append(f(cx + r)).append(',').append(f(yh))
                    .append(" Z' fill='").append(ink).append("' fill-opacity='.92'/>");
            for (int deg = 195; deg <= 345; deg += 25) {
                double a = Math.toRadians(deg);
                double r1 = r + w * 0.03;
                double r2 = r + w * 0.085;
                s.append("<line x1='").append(f(cx + r1 * Math.cos(a))).append("' y1='").append(f(yh + r1 * Math.sin(a)))
                        .append("' x2='").append(f(cx + r2 * Math.cos(a))).append("' y2='").append(f(yh + r2 * Math.sin(a)))
                        .append("' stroke='").append(ink).append("' stroke-width='").append(f(w * 0.016))
                        .append("' stroke-linecap='round'/>");
            }
            band(horizon + h * 0.045, h * 0.02, ink, 0.9);
            band(horizon + h * 0.095, h * 0.013, ink, 0.75);
            band(horizon + h * 0.14, h * 0.008, ink, 0.6);
        }

        private void monogram() {
            String letter = "K";
            for (char ch : name.toCharArray()) {
                if (Character.isLetterOrDigit(ch)) {
                    letter = String.valueOf(Character.toUpperCase(ch));
                    break;
                }
            }
            String gold = "#dcb862";
            double yc = (top + bottom) / 2 + ry * 0.55;
            double r = Math.min(w * 0.26, h * 0.32);
            s.append("<circle cx='").append(f(cx)).append("' cy='").append(f(yc)).append("' r='").append(f(r))
                    .append("' fill='none' stroke='").append(gold).append("' stroke-width='2.4'/>");
            s.append("<circle cx='").append(f(cx)).append("' cy='").append(f(yc)).append("' r='").append(f(r - 5))
                    .append("' fill='none' stroke='").append(gold).append("' stroke-width='1' stroke-opacity='.8'/>");
            s.append("<text x='").append(f(cx)).append("' y='").append(f(yc + r * 0.42))
                    .append("' text-anchor='middle' font-family=\"Georgia, 'Times New Roman', serif\" font-weight='700' font-size='")
                    .append(f(r * 1.25)).append("' fill='").append(gold).append("'>").append(esc(letter)).append("</text>");
        }

        private void dipped() {
            String clay = "#ece0cc";
            double vd = top + h * 0.5;
            double amp = h * 0.022;
            double phase = rnd.nextDouble() * 6;
            StringBuilder d = new StringBuilder();
            for (int i = 0; i <= 80; i++) {
                double u = i / 80.0;
                d.append(i == 0 ? "M" : " L").append(f(x(u))).append(',')
                        .append(f(y(u, vd) + amp * Math.sin(2 * Math.PI * 3 * u + phase)));
            }
            d.append(" L").append(f(right + 2)).append(',').append(f(bottom + ry + 6))
                    .append(" L").append(f(left - 2)).append(',').append(f(bottom + ry + 6)).append(" Z");
            s.append("<path d='").append(d).append("' fill='").append(clay).append("'/>");
            for (int i = 0; i < 40; i++) {
                double u = rnd.nextDouble();
                double v = vd + amp * 2 + rnd.nextDouble() * (bottom + ry - vd);
                double r = 0.5 + rnd.nextDouble() * 1.1;
                ellipse(x(u), y(u, v), r * squash(u), r, "#8a7560", 0.45, "");
            }
            for (int k = 0; k < 3; k++) {
                double u = 0.2 + rnd.nextDouble() * 0.6;
                double y0 = y(u, vd) + amp * Math.sin(2 * Math.PI * 3 * u + phase) - 3;
                double len = h * (0.06 + rnd.nextDouble() * 0.08);
                double dw = w * 0.04 * squash(u);
                s.append("<rect x='").append(f(x(u) - dw / 2)).append("' y='").append(f(y0))
                        .append("' width='").append(f(dw)).append("' height='").append(f(len))
                        .append("' rx='").append(f(dw / 2)).append("' fill='").append(base).append("'/>");
            }
        }

        private void terrazzo() {
            String[] chips = {"#c56a4c", "#9db08a", "#d4a02a", "#23304d", "#ecbcbc", "#2a8a88", "#3b3f46"};
            for (int i = 0; i < 70; i++) {
                double u = 0.02 + rnd.nextDouble() * 0.96;
                double v = top + rnd.nextDouble() * (h + ry);
                double px = x(u);
                double py = y(u, v);
                double size = 3.5 + rnd.nextDouble() * 5.5;
                double sx = squash(u);
                int points = 3 + rnd.nextInt(3);
                double rot = rnd.nextDouble() * Math.PI * 2;
                StringBuilder d = new StringBuilder();
                for (int p = 0; p < points; p++) {
                    double ang = rot + p * Math.PI * 2 / points + (rnd.nextDouble() - 0.5) * 0.6;
                    double rr = size * (0.6 + rnd.nextDouble() * 0.5);
                    d.append(p == 0 ? "M" : " L").append(f(px + Math.cos(ang) * rr * sx)).append(',')
                            .append(f(py + Math.sin(ang) * rr));
                }
                s.append("<path d='").append(d).append(" Z' fill='").append(chips[rnd.nextInt(chips.length)])
                        .append("' fill-opacity='.9'/>");
            }
        }

        private void quote(String phrase) {
            List<String> lines = new ArrayList<>();
            int mid = phrase.length() / 2;
            int split = -1;
            if (phrase.length() > 11) {
                for (int i = 0; i < phrase.length(); i++) {
                    if (phrase.charAt(i) == ' ' && (split < 0 || Math.abs(i - mid) < Math.abs(split - mid))) {
                        split = i;
                    }
                }
            }
            if (split > 0) {
                lines.add(phrase.substring(0, split).trim());
                lines.add(phrase.substring(split + 1).trim());
            } else {
                lines.add(phrase);
            }
            int maxLen = 4;
            for (String line : lines) {
                maxLen = Math.max(maxLen, line.length());
            }
            double fs = Math.min(h * 0.2, w * 0.78 / (maxLen * 0.5));
            double lh = fs * 1.02;
            double yc = (top + bottom) / 2 + ry * 0.75;
            double y0 = yc - (lines.size() - 1) * lh / 2 + fs * 0.32;
            for (int i = 0; i < lines.size(); i++) {
                s.append("<text x='").append(f(cx)).append("' y='").append(f(y0 + i * lh))
                        .append("' text-anchor='middle' font-family=\"'Brush Script MT', 'Segoe Script', 'Lucida Handwriting', cursive\" font-size='")
                        .append(f(fs)).append("' fill='").append(ink).append("'>").append(esc(lines.get(i))).append("</text>");
            }
            double ys = y0 + (lines.size() - 1) * lh + fs * 0.38;
            s.append("<path d='M").append(f(cx - w * 0.17)).append(',').append(f(ys))
                    .append(" Q").append(f(cx)).append(',').append(f(ys + fs * 0.28)).append(' ')
                    .append(f(cx + w * 0.17)).append(',').append(f(ys))
                    .append("' fill='none' stroke='").append(ink).append("' stroke-width='1.8' stroke-linecap='round'/>");
        }

        // ------------------------------------------------------------ primitives

        /** A horizontal band that follows the curve of the mug. */
        private void band(double v, double bh, String fill, double opacity) {
            s.append("<path d='M").append(f(left - 2)).append(',').append(f(v))
                    .append(" A").append(f(w / 2 + 2)).append(',').append(f(ry)).append(" 0 0 0 ")
                    .append(f(right + 2)).append(',').append(f(v))
                    .append(" L").append(f(right + 2)).append(',').append(f(v + bh))
                    .append(" A").append(f(w / 2 + 2)).append(',').append(f(ry)).append(" 0 0 1 ")
                    .append(f(left - 2)).append(',').append(f(v + bh))
                    .append(" Z' fill='").append(fill).append("' fill-opacity='").append(f2(opacity)).append("'/>");
        }

        private void rect(double rx, double ry0, double rw, double rh, String fill, double opacity) {
            s.append("<rect x='").append(f(rx)).append("' y='").append(f(ry0)).append("' width='").append(f(rw))
                    .append("' height='").append(f(rh)).append("' fill='").append(fill)
                    .append("' fill-opacity='").append(f2(opacity)).append("'/>");
        }

        private void ellipse(double ex, double ey, double erx, double ery, String fill, double opacity, String extra) {
            s.append("<ellipse cx='").append(f(ex)).append("' cy='").append(f(ey)).append("' rx='").append(f(erx))
                    .append("' ry='").append(f(ery)).append("' fill='").append(fill)
                    .append("' fill-opacity='").append(f2(opacity)).append('\'').append(extra).append("/>");
        }

        private void stroke(String d, String color, double width, double opacity) {
            s.append("<path d='").append(d).append("' fill='none' stroke='").append(color)
                    .append("' stroke-width='").append(f(width)).append("' stroke-linecap='round' stroke-opacity='")
                    .append(f2(opacity)).append("'/>");
        }

        private static double clamp(double v, double lo, double hi) {
            return Math.max(lo, Math.min(hi, v));
        }

        private static String f(double v) {
            return String.format(Locale.ROOT, "%.1f", v);
        }

        private static String f2(double v) {
            return String.format(Locale.ROOT, "%.2f", v);
        }
    }
}
