# Blog API

A Java exercise in modelling posts, categories, comments and users. Follow a request from the controller through the service to its repository.

## API map

Resource paths under `/api/v1/` include post, user, category, comment. See the [Java sources](Lab11/src/main/java) for HTTP methods and request models.

## Local setup

Use JDK 17+, Maven and MySQL. Create an isolated database named `blog_system`. Set `SPRING_DATASOURCE_USERNAME` and `SPRING_DATASOURCE_PASSWORD` in your shell. Override `SPRING_DATASOURCE_URL` for a different database host. Hibernate updates the schema at startup.

From the repository root:

```sh
cd Lab11
mvn test-compile
mvn spring-boot:run
```

Use a local database with sample posts and users.
