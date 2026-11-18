package Client;

import endpoints.Routes;
import io.restassured.response.Response;
import payloads.Auth;
import specifications.RequestSpecfactory;

import static io.restassured.RestAssured.given;

public class Authclient {

    public Response  generatetoken(Auth auth)
    {
        return given()
                .spec(RequestSpecfactory.getRequestSpec())
                .body(auth)
                .when()
                .post(Routes.Auth);
    }
}
