package Chaining;

import io.restassured.response.Response;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class GetUser {

    @Test
    public void test_get_created_user(ITestContext context) {
//        String id = CreateUser.createUserAndGetId();
        String id= context.getSuite().getAttribute("user_id").toString();

        Response response = given()
                .header("Authorization", "Bearer " + CreateUser.getBearerToken())
                .pathParam("id", id)
                .when()
                .get("https://gorest.co.in/public/v3/users/{id}");

        response.then()
                .statusCode(200)
                .body("id", equalTo(id));

        System.out.println("Retrieved user ID: " + response.jsonPath().getString("id"));
    }
}
