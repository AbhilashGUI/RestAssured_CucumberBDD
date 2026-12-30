package Independentcases.CreateandGet;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import org.testng.Assert;

import java.util.HashMap;
import java.util.Map;

public class CreateandGetbooking {

    Response response;
    int bookingId;
    Map<String, Object> bookingData;

    @Given("the booking API base URI is configured")
    public void configureBaseURI() {

        RestAssured.baseURI =
                "https://restful-booker.herokuapp.com";
    }

    @Given("I have a valid booking details")
    public void createBookingPayload() {

        bookingData = new HashMap<>();

        bookingData.put("firstname", "Abhilash");
        bookingData.put("lastname", "Sharma");
        bookingData.put("totalprice", 256);
        bookingData.put("depositpaid", true);

        Map<String, String> bookingDates = new HashMap<>();

        bookingDates.put("checkin", "2026-11-20");
        bookingDates.put("checkout", "2026-11-25");

        bookingData.put("bookingdates", bookingDates);
        bookingData.put("additionalneeds", "Breakfast");
    }

    @When("I send a POST request to create a booking")
    public void createBooking() {

        response = RestAssured
                .given()
                .log().all()
                .contentType("application/json")
                .accept("application/json")
                .body(bookingData)
                .when()
                .post("https://restful-booker.herokuapp.com/booking");

        System.out.println("========== RESPONSE ==========");
        response.then().log().all();


    }


    @Then("the response status code should be {int}")
    public void validateStatusCode(int statusCode) {

        Assert.assertEquals(
                response.getStatusCode(),
                statusCode,
                "Status code mismatch"
        );
    }

    @Then("the booking ID should be generated")
    public void validateBookingID() {

        bookingId = response.jsonPath().getInt("bookingid");

        Assert.assertTrue(
                bookingId > 0,
                "Booking ID was not generated"
        );

        System.out.println("Generated Booking ID: " + bookingId);
    }

    @When("I send a GET request using the generated booking ID")
    public void getBooking() {

            System.out.println("Fetching Booking ID: " + bookingId);

            response = RestAssured
                    .given()
                    .log().all()
                    .accept("*/*")
                    .pathParam("id", bookingId)
                    .when()
                    .get("https://restful-booker.herokuapp.com/booking/{id}");

            System.out.println("========== GET RESPONSE ==========");
            response.then().log().all();
        }

        @Then("the booking details should match the submitted data")
        public void validateBookingDetails () {

            Assert.assertEquals(
                    response.jsonPath().getString("firstname"),
                    bookingData.get("firstname")
            );

            Assert.assertEquals(
                    response.jsonPath().getString("lastname"),
                    bookingData.get("lastname")
            );

            Assert.assertEquals(
                    response.jsonPath().getInt("totalprice"),
                    ((Number) bookingData.get("totalprice")).intValue()
            );

            Assert.assertEquals(
                    response.jsonPath().getBoolean("depositpaid"),
                    bookingData.get("depositpaid")
            );

            Map<String, String> bookingDates =
                    (Map<String, String>) bookingData.get("bookingdates");

            Assert.assertEquals(
                    response.jsonPath().getString("bookingdates.checkin"),
                    bookingDates.get("checkin")
            );

            Assert.assertEquals(
                    response.jsonPath().getString("bookingdates.checkout"),
                    bookingDates.get("checkout")
            );

            Assert.assertEquals(
                    response.jsonPath().getString("additionalneeds"),
                    bookingData.get("additionalneeds")
            );

        }

   }


