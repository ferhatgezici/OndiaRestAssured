package stepdefinitions;

import com.fasterxml.jackson.databind.JsonNode;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;

import static base_urls.ContactListAppBaseUrl.spec;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static stepdefinitions.CreateUserStepDefinitions.json;
import static stepdefinitions.CreateUserStepDefinitions.response;


public class GetUserStepDefinitions {



    @Given("user sends get request to get user info")
    public void user_sends_get_request_to_get_user_info() {
        response = given(spec).get("/users/me");
        response.prettyPrint();
    }

    @Then("user validates status code and user info")
    public void user_validates_status_code_and_user_info() {

        response.then().statusCode(200).body(
                "firstName", equalTo(json.get("firstName").asText()),
                "lastName", equalTo(json.get("lastName").asText()),
                "email", equalTo(json.get("email").asText())
        );

    }

}