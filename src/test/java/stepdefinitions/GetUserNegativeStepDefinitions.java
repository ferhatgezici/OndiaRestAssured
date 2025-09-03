package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;

import static base_urls.ContactListAppBaseUrl.spec;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static stepdefinitions.CreateUserStepDefinitions.json;
import static stepdefinitions.CreateUserStepDefinitions.response;


public class GetUserNegativeStepDefinitions {



    @Then("user validates status code and body negative")
    public void user_validates_status_code_and_body_negative() {

        response
                .then()
                .statusCode(404)
                .body("error", equalTo("Please authenticate."));

    }

    }

