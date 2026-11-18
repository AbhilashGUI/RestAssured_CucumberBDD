package stepdefinitions;

import Client.Authclient;
import Client.BookingClient;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import payloads.Auth;
public class Negativescenarios {

    Response response;


    /***@Given("the booking API base URI is configured")
    public void configurationsetup()
    {
        RestAssured.baseURI="https://restful-booker.herokuapp.com";
    }***/

    @Given("I have invalid authentication credentials")
    public void invalidauthenticationcredentials() {
        Auth auth = new Auth();
        auth.setUsername("admin");
        auth.setPassword("admin");

        Authclient authclient = new Authclient();
        response = authclient.generatetoken(auth);
        response.prettyPrint();

    }

    @Then("the authentication response should indicate bad credentials")
    public void validateinvalidauthentication() {
        Assert.assertEquals(response.getStatusCode(), 200, "Unexpected authentication status code");


        String reason = response.jsonPath().getString("reason");

        Assert.assertEquals(reason,"Bad credentials", "Invalid credentials were not rejected");

        Assert.assertNull(response.jsonPath().getString("token")," A token should not be generated for invalid credentials");

    }



    @When("I retrieve a booking using non-existent ID")
    public void retrievebookingusinginvalidID()
    {
        BookingClient bookingClient=new BookingClient();
        int invalidbookingid=64664654;
        response=bookingClient.getBooking(invalidbookingid);
        response.prettyPrint();
    }
    @Then("the booking should not be found")
    public void validatebookingnotfound()
    {
        Assert.assertEquals(response.getStatusCode(),404);
    }
}
