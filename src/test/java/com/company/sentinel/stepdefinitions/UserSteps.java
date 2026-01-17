package com.company.sentinel.stepdefinitions;

import io.cucumber.java.en.*;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class UserSteps {

    Response response;

    @Given("user API is available")
    public void user_api_available() {
        baseURI = "https://api.example.com";
    }

    @When("I fetch user details")
    public void fetch_user_details() {
        response = get("/users/1");
    }

    @Then("response status should be {int}")
    public void validate_status(int statusCode) {
        response.then().statusCode(statusCode);
    }
}
