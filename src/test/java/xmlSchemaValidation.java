import io.restassured.matcher.RestAssuredMatchers;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class xmlSchemaValidation {

    @Test(priority = 1)
    void testXMLSchemaValidation() {
        given()
                .when()
                .get("https://gorest.in/public/v2/users.xml")
                .then()
                .statusCode(200)
                .assertThat()
                .body(RestAssuredMatchers.matchesXsdInClasspath("xmlSchema.xsd"));
    }
}
