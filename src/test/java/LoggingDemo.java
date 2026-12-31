import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class LoggingDemo {

    @Test(priority = 1)
    void testlogs() {
        Response response = given()
                .when()
                .get("https://www.google.com/")
                .then()
                .statusCode(200)
//                .log().body()
//                .log().cookies()
                .log().headers()
                .log().all()
                .extract()
                .response();

        response.then().log().status();
    }
}
