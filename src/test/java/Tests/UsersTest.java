package Tests;
import Endpoints.GetUsers;
import TestData.UserData;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;

import java.util.List;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class UsersTest extends BaseTest {

    static String page = ConfProperties.getProperty("Page");
    static Response response = GetUsers.getUsers(page);
    static JsonPath jsonPath = response.then().log().all().extract().jsonPath();
    static List<UserData> users = jsonPath.getList("data", UserData.class);

    @Test
    void checkStatusCode() {
        Assertions.assertEquals(response.statusCode(), 200);
    }

    @Test
     void checkPageRetutnsAsRequested() {
        Assertions.assertEquals(jsonPath.getString("page"), page);
    }

    @Test
     void checkSchemaJson() {
        response.then().body(JsonSchemaValidator.matchesJsonSchemaInClasspath("UserSchema.json"));
    }

    @Test
    void checkAvatarId() {
        users.stream().forEach(x -> Assertions.assertTrue(x.getAvatar().contains(x.getId().toString())));
    }

    @Test
    void checkEmail() {
        Assertions.assertTrue(users.stream().allMatch(x -> x.getEmail().endsWith("@reqres.in")));
    }
}
