# Reader

Reader is an open-source Java library for extracting structured data on manga series and volumes from publisher catalogs. It is part of Livrerian and can be used as a dependency in other Java projects.

## Project status

Reader v2 is under development on `rewrite/reader-v2`. The existing version is available on `master`. The v2 branch currently provides the Maven build for the rewrite. Its library API and catalog integrations are still in development.

## Initial scope

The first release will focus on manga editions published for the Mexican market. The target catalogs are Panini Manga México, Editorial Kamite, MangaLine Ediciones México, Distrito Manga México, Devir Manga México, Mishin Ediciones, and Planeta Cómic México.

Reader will use jsoup to extract series and volume data and return Java models that callers can use directly. JSON export with Jackson is planned. The command-line interface will be developed separately as a consumer of the library.

## Build from source

You need JDK 25 and Maven. From the repository root, run:

```sh
mvn clean install
```

This builds the standard JAR and installs `com.livrerian:reader:1.0-SNAPSHOT` in your local Maven repository.

After installing it locally, add the dependency to another Maven project targeting Java 25 or newer:

```xml
<dependency>
    <groupId>com.livrerian</groupId>
    <artifactId>reader</artifactId>
    <version>1.0-SNAPSHOT</version>
</dependency>
```

To also build the optional JAR with bundled dependencies, run `mvn clean package -Pfat-jar`.

## Contributing to v2

Create topic branches from `rewrite/reader-v2` and target that branch when opening pull requests. Keep each pull request focused on one change.

## License

Reader is open-source software released under the [MIT License](LICENSE).
You can use it in personal and commercial projects.
