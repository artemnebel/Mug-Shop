# Mug Shop

A small online mug store built with Java Servlets, JSP/JSTL and an embedded Apache Derby database.

- **Shop:** browse 20 mugs, filter by color and size, search, sort, add to cart and check out (a demo: no payment is taken).
- **Admin:** sign in to create, read, update and delete products in the `product` table, including uploading a product photo.

## Requirements

| Tool | Version |
| --- | --- |
| JDK | 17 or newer (tested with 21) |
| Apache Tomcat | 10.1.x (tested with 10.1.63). Tomcat 9 will **not** work: this app uses the `jakarta.*` servlet API. |
| IntelliJ IDEA | Ultimate, which includes Tomcat support. Maven is bundled with IntelliJ. |

Download Tomcat 10.1 as a zip from <https://tomcat.apache.org/download-10.cgi> and unzip it anywhere, for example `C:\tomcat\apache-tomcat-10.1.x`.

You do **not** need to install or set up a database. On first start the app creates an embedded Derby
database in your home folder (`~/mugstoredb`) and fills it with the 20 mugs.

The pages load Bootstrap and the Nunito font from the internet, so the browser needs a connection for the styling.

## Run it in IntelliJ IDEA with Tomcat

1. **Get the project.** *File > New > Project from Version Control*, paste this repository's URL and click *Clone*.
   (Or download the ZIP, unzip it and use *File > Open* on the folder that contains `pom.xml`.)
2. **Let IntelliJ load it as a Maven project.** Click *Trust Project* if asked and wait for the Maven import to finish.
   Check that a JDK 17+ is selected in *File > Project Structure > Project > SDK*.
3. **Add your Tomcat to IntelliJ (one time).** *Settings > Build, Execution, Deployment > Application Servers*,
   click **+**, choose *Tomcat Server* and select the Tomcat folder you unzipped.
4. **Run.** Choose **Mug Shop (Tomcat)** in the run configuration list in the toolbar and click **Run**.
   - If IntelliJ says the application server is not found (your Tomcat version is different), open
     *Run > Edit Configurations*, pick your Tomcat in **Application server**, and run again.
   - If there is no **Mug Shop (Tomcat)** in the list, create it: *Run > Edit Configurations > + > Tomcat Server > Local*.
     On the **Deployment** tab click **+ > Artifact > `WebStore:war exploded`** and set **Application context** to `/mugstore`.
5. The shop opens at <http://localhost:8080/mugstore/>.

## Run it without IntelliJ

```
mvn package
```

Copy `target/mugstore.war` into Tomcat's `webapps` folder, then start Tomcat with `bin\startup.bat` (Windows)
or `bin/startup.sh` (macOS/Linux) and open <http://localhost:8080/mugstore/>.

## Admin

Click **Admin** in the header and sign in with:

- Username: `admin`
- Password: `12345` (set the `SHOESTORE_PASSWORD` environment variable to use a different one)

The admin pages are `product_create.jsp`, `product_read.jsp`, `product_update.jsp` and `product_delete.jsp`.
Their forms POST to servlets in `com.example`, which use `entity.ProductsDAO` to work with the `product` table.

## Database

- Embedded Apache Derby, stored in `mugstoredb` in your home folder. To use another location, add the JVM option
  `-Dshoestore.db=jdbc:derby:C:/path/to/db;create=true` (in IntelliJ: *Edit Configurations > Server > VM options*).
- The schema and data come from the Flyway migrations in `src/main/resources/db/migrations`:
  `V1` creates the `product` table, `V2` adds the 20 mugs, `V3` matches them to their photos,
  `V4` creates `product_photo` for photos uploaded in the admin.
- To start over, stop Tomcat and delete the `mugstoredb` folder. It is recreated on the next start.
- Only one running copy of the app can open the database at a time. If the app can't start the database,
  stop any other Tomcat that is running it.

## Project layout

```
src/main/java/com/example   servlets (shop, cart, checkout, admin CRUD, login, photo upload)
src/main/java/entity        Products, ProductsDAO, ProductPhotoDAO, cart and order classes
src/main/java/core          DB connection + Flyway, image helpers
src/main/resources/db/migrations   Flyway SQL migrations
src/main/webapp             JSP pages, CSS, product photos (images/mugs)
.run/Tomcat.run.xml         IntelliJ run configuration "Mug Shop (Tomcat)"
```

## Photo credits

The product photos in `src/main/webapp/images/mugs` are Creative Commons photos from Flickr
(CC BY 2.0 and CC BY-SA 2.0), cropped and resized. Each photographer and license is listed on the
site's **Photo credits** page (`credits.jsp`, linked in the footer).
