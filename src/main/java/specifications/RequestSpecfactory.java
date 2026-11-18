package specifications;

import basesetup.BaseURI;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class RequestSpecfactory {

    public static RequestSpecification getRequestSpec()
    {
        BaseURI.setup();
        return new RequestSpecBuilder()
                .setBaseUri(RestAssured.baseURI)
                .setContentType(ContentType.JSON)
                .build();
    }
}
