package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import utilities.JsonUtils;

import static base_urls.ContactListAppBaseUrl.spec;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static stepdefinitions.CreateUserStepDefinitions.json;
import static stepdefinitions.CreateUserStepDefinitions.response;

public class UpdateUserStepDefinitions {



    @Given("user sets the payload for user body update")
    public void user_sets_the_payload_for_user_body_update() {
        JsonUtils.setJson(json, "firstName", "Mary");
        JsonUtils.setJson(json, "lastName", "Star");
        JsonUtils.setJson(json, "email", "marystar@ondia.com");
        JsonUtils.setJson(json, "password", "1234567");
        System.out.println(json);
    }

    @When("user sends patch request to update user")
    public void user_sends_patch_request_to_update_user() {
        response = given(spec).body(json).patch("/users/me");
        response.prettyPrint();
    }

    @Then("user validates status code and updated user body")
    public void user_validates_status_code_and_updated_user_body() {
        response.then().statusCode(200).body(
                "firstName", equalTo(json.get("firstName").asText()),
                "lastName", equalTo(json.get("lastName").asText()),
                "email", equalTo(json.get("email").asText())
        );
    }
}
