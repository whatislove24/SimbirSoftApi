package api;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class BaseApiTest {

    protected static RequestSpecification requestSpec;

    static {
        Properties properties = new Properties();

        try (InputStream inputStream = BaseApiTest.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {

            properties.load(inputStream);

        } catch (IOException e) {
            throw new RuntimeException("Не удалось прочитать config.properties", e);
        }

        String baseUrl = System.getenv().getOrDefault(
                "BASE_URL",
                properties.getProperty("base.url")
        );

        String basePath = System.getenv().getOrDefault(
                "BASE_PATH",
                properties.getProperty("base.path")
        );

        requestSpec = new RequestSpecBuilder()
                .setBaseUri(baseUrl)
                .setBasePath(basePath)
                .setContentType(ContentType.JSON)
                .log(io.restassured.filter.log.LogDetail.ALL)
                .build();
    }
}