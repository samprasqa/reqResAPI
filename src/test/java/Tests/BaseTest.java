package Tests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.BeforeAll;

public class BaseTest {
    protected static RequestSpecification reqSpec;

    @BeforeAll
    static void setup(){
        reqSpec = RestAssured.given().log().all()
                .baseUri(ConfProperties.getProperty("URL"))
                .header("x-api-key",ConfProperties.getProperty("API_key"))
                .contentType(ContentType.JSON);
    }
}
