package stepDefinition;

import Resource.RequestBody;
import Resource.Util;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.hamcrest.Matcher;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import pojo2.Location;
import pojo2.loc;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;

public class stepDefinition {


    RequestSpecification res;
    Response response;
    Util u=new Util();
    JsonPath js;
    @Given("call AddPlaceAPI with body using POST method")
    public void call_add_place_api_with_body_using_post_method() throws IOException {
        // Write code here that turns the phrase above into concrete actions
       RequestBody r=new RequestBody();
       res=given().spec(u.ReqSpec()).body(r.Request());
    }
    @When("Place should be added with statuscode {string}")
    public void place_should_be_added_with_statuscode(String string) {
        // Write code here that turns the phrase above into concrete actions
        response =res.when().post("/maps/api/place/add/json").then()
                .spec(u.ResSpec()).extract().response();
    }
    @Then("{string} in response body should have {string}")
    public void in_response_body_should_have(String string, String string2) {
        // Write code here that turns the phrase above into concrete actions
        js=response.jsonPath();
        assertEquals(js.get(string).toString(),string2);
    }
    @Then("{string} in respomse body should have {string}")
    public void in_respomse_body_should_have(String string, String string2) {
        // Write code here that turns the phrase above into concrete actions
        assertEquals(js.get(string).toString(),string2);
    }
}
