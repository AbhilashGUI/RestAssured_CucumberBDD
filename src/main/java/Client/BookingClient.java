package Client;

import endpoints.Routes;
import io.restassured.response.Response;
import payloads.Booking;
import specifications.RequestSpecfactory;

//import java.util.Map;

import static io.restassured.RestAssured.given;

public class BookingClient {

    public Response createBooking(Booking booking)
    {
        return given()
                .spec(RequestSpecfactory.getRequestSpec())
                .body(booking)
                .when()
                .post(Routes.Create_Booking);


    }

    public Response getBooking(int bookingId)
    {
        return given()
                .spec(RequestSpecfactory.getRequestSpec())
                .pathParam("id",bookingId)
                .when()
                .get(Routes.Get_booking);

    }


    public Response updateBooking(int bookingId,String token,Booking booking)
    {
        return given()
                .spec(RequestSpecfactory.getRequestSpec())
                .cookie("token",token)
                .pathParam("id",bookingId)
                .body(booking)
                .when().put(Routes.Update_booking);


    }


    public Response partialupdatebooking(int bookingid, String token,Booking booking)

    {

        return given()
                .spec(RequestSpecfactory.getRequestSpec())
                .cookie("token",token)
                .pathParam("id",bookingid)
                .body(booking)
                //.body(new Gson().toJson(booking))
                .when().patch(Routes.PartialUpdate_booking);


    }
    public Response deletebooking(int bookingId, String token)
    {
        return given()
                .spec(RequestSpecfactory.getRequestSpec())
                .cookie("token",token)
                .pathParam("id",bookingId)
                .when().delete(Routes.Delete_booking);


    }
}
