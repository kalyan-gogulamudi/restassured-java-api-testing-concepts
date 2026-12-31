package Chaining;

import com.github.javafaker.Faker;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class UpdateUser {

    @Test
    public void test_update_created_user(ITestContext context) {
//        String id = CreateUser.createUserAndGetId();
        String id =  context.getSuite().getAttribute("user_id").toString();
        Faker faker = new Faker();
        JSONObject updateData = new JSONObject();
        updateData.put("name", faker.name().fullName());
        updateData.put("email", faker.internet().emailAddress());
        updateData.put("status", "active");

        Response response = given()
                .header("Authorization", "Bearer " + CreateUser.getBearerToken())
                .contentType("application/json")
                .pathParam("id", id)
                .body(updateData.toString())
                .when()
                .patch("https://gorest.co.in/public/v3/users/{id}");

        response.then()
                .statusCode(200)
                .body("id", equalTo(id))
                .body("name", notNullValue());

        System.out.println("Updated user ID: " + response.jsonPath().getString("id"));
    }
}
