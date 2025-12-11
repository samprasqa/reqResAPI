package Endpoints;

import Tests.BaseTest;
import io.restassured.response.Response;

public class GetUsers extends BaseTest {

    public static Response getUsers(String page){
        return reqSpec.queryParam("page",page).get("/users");
    }
}
