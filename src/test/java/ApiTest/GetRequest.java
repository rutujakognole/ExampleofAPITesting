package ApiTest;


import org.testng.annotations.Test;

public class GetRequest {

    //RestAssured : Used for configure and initialized API Request
    //Response : It represent the HTTP response  return by server


    @Test
    public void verifyGetMethod() {
        RestAssured.baseURI = "https://reqres.in/api/users/2`";
        RestAssured.given()
                .header("Content-Type", "application/json")
                .when()
                .get("/2")
                .then()
                .statusCode(200);
    }
}
