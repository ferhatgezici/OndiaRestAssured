package stepdefinitions;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.javafaker.Faker;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.hamcrest.Matcher;
import org.hamcrest.Matchers;
import org.testng.Assert;
import utilities.ConfigReader;
import utilities.JsonUtils;

import java.io.IOException;

import static base_urls.ContactListAppBaseUrl.spec;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class CreateUserStepDefinitions {
    public static JsonNode json;
    public static Response response;

    @When("user sets the payload for user body")
    public void userSetsThePayloadForUserBody() throws IOException {
        json = JsonUtils.readJson("/user_body");
       // json.get("email");
       //((ObjectNode)json).put("email", Faker.instance().internet().emailAddress());
     // JsonUtils.setJson(json,"email",Faker.instance().internet().emailAddress());
        System.out.println(json);
    }

    @When("user sends post request to create user")
    public void user_sends_post_request_to_create_user() {
        response = given(spec).body(json).post("users");

       response.prettyPrint();

    }

    @Then("user validates status code and created user body")
    public void user_validates_status_code_and_created_user_body() {
      //Assert.assertEquals(response.statusCode(), 201);
       response.then().statusCode(201)
               .body("user.firstName", equalTo(json.get("firstName").asText())
                       ,"user.lastName",equalTo(json.get("lastName").asText())
                      ,"user.email",Matchers.equalTo(json.get("email").asText()));
//Header olarak token ekleniyor. Bundan sonraki requestlerde authorization aranmayacak.
        spec.header("Authorization", "Bearer " + response.jsonPath().getString("token"));

    };


}
