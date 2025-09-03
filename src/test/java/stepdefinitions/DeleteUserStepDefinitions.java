package stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.hamcrest.Matchers;

import static base_urls.ContactListAppBaseUrl.spec;
import static io.restassured.RestAssured.given;
import static stepdefinitions.CreateUserStepDefinitions.response;


public class DeleteUserStepDefinitions {



    @When("user sends delete request to delete user")
    public void user_sends_delete_request_to_delete_user() {
        response = given(spec).delete("/users/me");
        response.prettyPrint();
    }

    @Then("user validates status code and deleted user")
    public void user_validates_status_code_and_deleted_user() {
        response
                .then()
                .statusCode(200)
                .body(Matchers.isEmptyString());
    }
}
