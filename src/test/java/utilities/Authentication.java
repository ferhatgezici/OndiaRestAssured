package utilities;

import io.restassured.response.Response;

import static base_urls.ContactListAppBaseUrl.spec;
import static io.restassured.RestAssured.given;
import static stepdefinitions.CreateUserStepDefinitions.response;
import static utilities.JsonUtils.readJson;

public class Authentication {

    public static void getToken() {
        Response response = given(spec)
                .body(readJson("credentials"))
                .post("/users/login");
        //response.prettyPrint();
        spec.header("Authorization", "Bearer " + response.jsonPath().getString("token"));
       // spec.header("Authorization", "Bearer " + response.jsonPath().getString("_id"));
    }


}