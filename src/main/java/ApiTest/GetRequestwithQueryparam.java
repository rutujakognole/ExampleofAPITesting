package ApiTest;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.apache.http.HttpStatus;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class GetRequestwithQueryparam {

    @Test
    public void verifyGetMethodWithQueryParam() {
        SoftAssert sf = new SoftAssert();
        RestAssured.baseURI = "https://reqres.in/api/users";
        Response response = (Response) RestAssured.given()
                .header("x-api-key", "reqres-free-v1")
                .header("Content-Type", "application/json")
                .queryParam("Page","2")
                .log().all()
                .when()
                .get()
                .then()
                .log().all()
                .statusCode(HttpStatus.SC_OK)
                .extract().response();
        sf.assertEquals(response.jsonPath().getString("data[0].id"), "1");
        sf.assertEquals(response.jsonPath().getString("data[0].email"), "george.bluth@reqres.in");
        sf.assertEquals(response.jsonPath().getString("data[0].first_name"), "George");
        sf.assertEquals(response.jsonPath().getString("data[0].last_name"), "Bluth");
        sf.assertAll();
    }
}
