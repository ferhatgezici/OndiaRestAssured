package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;

public class firststepdefinitons {
    Response response;
    @Given("user sends get request to check health")
    public void user_sends_get_request_to_check_health() {
         response=RestAssured.get("https://restful-booker.herokuapp.com/ping");
         response.prettyPrint();
    }

    @Then("user validates status code")
    public void user_validates_status_code() {
        Assert.assertEquals(response.statusCode(),201);
        Assert.assertEquals(response.asString(),"Created");



    }
}
