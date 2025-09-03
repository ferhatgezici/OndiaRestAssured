package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

import static base_urls.ContactListAppBaseUrl.spec;
import static io.restassured.RestAssured.given;
import static stepdefinitions.AddContactStepDefinitions.json;
import static stepdefinitions.CreateUserStepDefinitions.response;
import static utilities.Authentication.getToken;

public class GetContactStepDefinitions {
    @Given("user sends get request to get add user info")
    public void user_sends_get_request_to_get_add_user_info() {
        getToken();//Daha önce sep'te token olmadığı için, bu method ile ekliyoruz.
        response = given(spec).body(json).get("/contacts/_id");
        response.prettyPrint();
    }
    @Then("user validates status code and contact body")
    public void user_validates_status_code_and_contact_body() {

    }

}
