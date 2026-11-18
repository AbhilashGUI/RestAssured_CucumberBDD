package stepdefinitions;

import Client.Authclient;
import Client.BookingClient;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
//import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import payloads.Auth;
import payloads.Booking;
import payloads.BookingDates;

//import java.util.LinkedHashMap;
//import java.util.Map;

public class CRUDOperations {

    Response response;
    String token;
    int bookingId;
    Booking booking;
    Booking fullbooking;
    Booking patchbooking;

   /***@Given("the booking API base URI is configured")
   public void configurebaseuri()
   {
       RestAssured.baseURI="https://restful-booker.herokuapp.com";

   }***/

    @Given("I have valid authentication credentials")
    public void createauthpayload()
    {
        Auth auth=new Auth();
        auth.setUsername("admin");
        auth.setPassword("password123");

        Authclient authclient=new Authclient();
        response=authclient.generatetoken(auth);
        Assert.assertEquals(response.getStatusCode(),200);
        token=response.jsonPath().getString("token");
        Assert.assertNotNull(token,"Token is  null");
        System.out.println("Token is generated successfully");

    }


   @Given("I have a valid booking details")
   public void  createbookingpayload() {

      booking=new Booking();
      booking.setFirstname("Krishna");
      booking.setLastname("Murthy");
      booking.setDepositpaid(true);
      booking.setTotalprice(262);
      booking.setAdditionalneeds("Lunch");

       BookingDates bookingdates=new BookingDates();
       bookingdates.setCheckin("2026-11-17");
       bookingdates.setCheckout("2026-11-30");
       booking.setBookingdates(bookingdates);


   }
     @When("I send a POST request to create a booking")
    public void createbooking()
     {

         BookingClient bookingclient=new BookingClient();

         response=bookingclient.createBooking(booking);

         System.out.println("Response status code: "+response.getStatusCode());
         response.prettyPrint();

     }

     @Then("the response status code should be {int}")
    public void verifystatuscode(int statuscode)
     {
         Assert.assertEquals(response.getStatusCode(),statuscode,"Status code mismatch");
     }

     @Then("the booking Id should be generated")
     public void validatebookingid()
     {
         bookingId=response.jsonPath().getInt("bookingid");

         Assert.assertTrue(
                 bookingId > 0,
                 "Booking ID was not generated"
         );

         System.out.println("Generated Booking ID: "
                 + bookingId);
     }

     @When("I retrieve the booking using the generated ID")
    public void retrieveBoooking()
     {
         BookingClient bookingclient=new BookingClient();

         response=bookingclient.getBooking(bookingId);
         response.prettyPrint();


     }

     @Then("the retrieved booking should contain the correct firstname")
    public void validatefirstname()
     {
         String actualfirstname=response.jsonPath().getString("firstname");
         Assert.assertEquals(actualfirstname,"Krishna","first name mismatch");

     }

     @When("I send the PUT request to update the booking")
     public void updatebooking() {

         BookingClient bookingclient=new BookingClient();

         fullbooking=new Booking();

         fullbooking.setFirstname("Ravi");
         fullbooking.setLastname("Kishan");
         fullbooking.setTotalprice(987);
         fullbooking.setDepositpaid(true);
         fullbooking.setAdditionalneeds("Breakfast");

         BookingDates bookingDates = new BookingDates();
         bookingDates.setCheckin("2026-12-01");
         bookingDates.setCheckout("2026-12-15");
         fullbooking.setBookingdates(bookingDates);

         response = bookingclient.updateBooking(bookingId, token, fullbooking);
         response.prettyPrint();
     }
         @Then("the PUT response should contain the updated firstname")
         public void validateputresponse()
         {
             Assert.assertEquals(response.jsonPath().getString("firstname"), "Ravi");

             Assert.assertEquals(response.jsonPath().getString("lastname"), "Kishan");

             Assert.assertEquals(response.jsonPath().getInt("totalprice"), 987);

             Assert.assertEquals(response.jsonPath().getString("additionalneeds"), "Breakfast");
         }



         @When("I send a PATCH request to update the booking firstname")
         public void partialupdatebooking()
         {

             BookingClient bookingclient=new BookingClient();

             patchbooking=new Booking();

             patchbooking.setFirstname("VivekVardhan");

             response=bookingclient.partialupdatebooking(bookingId,token,patchbooking);

             response.prettyPrint();


     }

     @Then("the PATCH response should contain the updated firstname")
    public void validpatchresponse()
     {
         String actualfirstname=response.jsonPath().getString("firstname");
         Assert.assertEquals(actualfirstname,"VivekVardhan","patch update failed");
     }


     @When("I send a DELETE request for booking")
     public void deletebooking()
     {
         BookingClient bookingclient=new BookingClient();

         response= bookingclient.deletebooking(bookingId,token);
         response.prettyPrint();
     }

     @Then("the booking should be deleted successfully")
     public void validatedelete()
     {
         Assert.assertEquals(response.getStatusCode(),201,"Booking deletion failed");
     }

     @When("I retrieve the booking again using the same ID")
    public void retrievebookingafterdelete()
     {
         BookingClient bookingclient=new BookingClient();

         response= bookingclient.getBooking(bookingId);
         response.prettyPrint();
     }

     @Then("the booking should no longer exists")
     public void validatebookingdeleted()
     {
        Assert.assertEquals(response.getStatusCode(),404,"Booking still exists after deletion");
     }


}

