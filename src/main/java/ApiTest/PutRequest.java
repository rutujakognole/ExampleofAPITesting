package ApiTest;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.apache.http.HttpStatus;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class PutRequest {

    @Test
    public void verifyPuttAPIwithvalidData() {
        SoftAssert sf = new SoftAssert();
        RestAssured.baseURI = "https://reqres.in/api/users/2";
        JSONObject obj = new JSONObject();
        obj.put("name", "Rutuja");
        obj.put("company", "Cartech");
        obj.put("Address", "Pune,India");
        Response response = RestAssured
                .given()
                .header("Content-Type", "application/json")
                .header("x-api-key", "reqres-free-v1")
                .body(obj.toJSONString())
                .log().all()
                .when()
                .put()
                .then().log().all()
                .statusCode(HttpStatus.SC_OK)
                .extract().response();
        sf.assertEquals(response.jsonPath().getString("name"), "Rutuja", "name should be Rutuja");
        sf.assertEquals(response.jsonPath().getString("company"), "Cartech", "company should be Cartech");
        sf.assertAll();


    }
}



