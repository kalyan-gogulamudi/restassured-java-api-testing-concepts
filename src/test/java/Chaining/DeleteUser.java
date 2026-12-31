package Chaining;

import org.testng.ITestContext;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class DeleteUser {

    @Test
    public void test_delete_created_user(ITestContext context) {
//        String id = CreateUser.createUserAndGetId();

        String id =  context.getSuite().getAttribute("user_id").toString();
        given()
                .header("Authorization", "Bearer " + CreateUser.getBearerToken())
                .pathParam("id", id)
                .when()
                .delete("https://gorest.co.in/public/v3/users/{id}")
                .then()
                .statusCode(204);

        System.out.println("Deleted user ID: " + id);
    }
}
