package Chaining;

import com.github.javafaker.Faker;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.SkipException;
import org.testng.annotations.Test;

import java.nio.file.Files;
import java.nio.file.Path;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;

public class CreateUser {

    @Test
    public void test_create_user(ITestContext context) {
        String id = createUserAndGetId();
        System.out.println("Generated ID: " + id);
        context.getSuite().setAttribute("user_id",id);
    }

    static String createUserAndGetId() {
        String bearerToken = getBearerToken();
        Faker faker = new Faker();
        JSONObject data = new JSONObject();
        data.put("name", faker.name().fullName());
        data.put("email", faker.internet().emailAddress());
        data.put("status", "inactive");

        Response response = given()
                .header("Authorization", "Bearer " + bearerToken)
                .contentType("application/json")
                .body(data.toString())
                .when()
                .post("https://gorest.co.in/public/v3/users");

        response.then()
                .statusCode(201)
                .body("id", notNullValue());

        return response.jsonPath().getString("id");

    }

    static String getBearerToken() {
        String bearerToken = System.getenv("GOREST_API_TOKEN");
        if (bearerToken == null || bearerToken.isBlank()) {
            bearerToken = System.getProperty("gorest.api.token");
        }
        if (bearerToken == null || bearerToken.isBlank()) {
            bearerToken = readTokenFromEnvFile();
        }
        if (bearerToken == null || bearerToken.isBlank()) {
            throw new SkipException(
                    "Set GOREST_API_TOKEN, -Dgorest.api.token, or .env to run GoRest tests");
        }
        return bearerToken;
    }

    private static String readTokenFromEnvFile() {
        try {
            Path envFile = Path.of(".env");
            if (!Files.exists(envFile)) {
                return null;
            }

            return Files.readAllLines(envFile).stream()
                    .map(String::trim)
                    .filter(line -> line.startsWith("GOREST_API_TOKEN="))
                    .map(line -> line.substring("GOREST_API_TOKEN=".length()).trim())
                    .filter(value -> !value.isBlank()
                            && !"replace_with_your_gorest_api_token".equals(value))
                    .findFirst()
                    .orElse(null);
        } catch (Exception exception) {
            return null;
        }
    }
}
