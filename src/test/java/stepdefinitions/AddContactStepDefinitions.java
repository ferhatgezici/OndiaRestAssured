package stepdefinitions;

import com.fasterxml.jackson.databind.JsonNode;
import com.github.javafaker.Faker;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.JsonUtils;

import static base_urls.ContactListAppBaseUrl.spec;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static stepdefinitions.CreateUserStepDefinitions.response;
import static utilities.Authentication.getToken;

public class AddContactStepDefinitions {

    public static JsonNode json;

    @Given("user sets the payload for contact body")
    public void user_sets_the_payload_for_contact_body() {
        json = JsonUtils.readJson("contact_body");
        JsonUtils.setJson(json, "firstName", Faker.instance().name().firstName());
        JsonUtils.setJson(json, "lastName", Faker.instance().name().lastName());
    }

    @When("user sends post request to create contact")
    public void user_sends_post_request_to_create_contact() {
        getToken();//Daha önce sep'te token olmadığı için, bu method ile ekliyoruz.
        response = given(spec).body(json).post("/contacts");
        response.prettyPrint();
    }

    @Then("user validates status code and created contact body")
    public void user_validates_status_code_and_created_contact_body() {
        response.then()
                .statusCode(201)
                .body(
                        "firstName", equalTo(json.get("firstName").asText()),
                        "lastName", equalTo(json.get("lastName").asText()),
                        "birthdate", equalTo(json.get("birthdate").asText()),
                        "email", equalTo(json.get("email").asText()),
                        "phone", equalTo(json.get("phone").asText()),
                        "street1", equalTo(json.get("street1").asText()),
                        "street2", equalTo(json.get("street2").asText()),
                        "city", equalTo(json.get("city").asText()),
                        "stateProvince", equalTo(json.get("stateProvince").asText()),
                        "postalCode", equalTo(json.get("postalCode").asText()),
                        "country", equalTo(json.get("country").asText())
                );
    }
}
