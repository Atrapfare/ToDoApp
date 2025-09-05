# Spring Boot RESTful API

> REST resources at <http://localhost:8080/api/v1/>.
> See the list of resources in the [Swagger UI](http://localhost:8080/api/v1/swagger-ui)

## IDE tasks

IntelliJ offers the "Maven" tool window on the right side.

- Development mode: Choose rest-api -> Plugins -> spring-boot -> spring-boot:run to run and have live reload (on save).
- Create `jar`: Choose rest-api -> Plugins -> spring-boot -> spring-boot:re-package to create `target/rest-api.jar`.

## Documentation

- General references: <https://docs.spring.io/spring-boot/docs/current/reference/htmlsingle>
- Application
  properties: <https://docs.spring.io/spring-boot/docs/current/reference/html/appendix-application-properties.html>

## Troubleshooting

If there is no table `pe2.todo`, `pe2.assignee` or `pe2.to_do_assignee_list`, stop `spring-boot:run` and re-run that
task again.

## Development

Navigate with `cd` to api folder.

```bash
# for development: build and run in live-reload mode (rebuild on save)
./mvnw spring-boot:run
```

## Testing

You can test the api with following project. Follow its README.
[https://github.tik.uni-stuttgart.de/ISTE-ESE/pe2-api-tests-ex4.git](https://github.tik.uni-stuttgart.de/ISTE-ESE/pe2-api-tests-ex4.git)

## Advanced Usage

In case you installed the JDK locally, you can use the Windows Terminal / bash to execute commands:

```bash
# build and package executable --> appears in target/rest-api.jar
./mvnw clean install

# build and package executable without running tests
./mvnw clean install -DskipTests

# run the created JAR file
java -jar ./target/rest-api.jar
```
