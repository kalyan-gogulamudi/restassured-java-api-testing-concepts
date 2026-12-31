import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

import static io.restassured.RestAssured.given;

public class ParsingXMLResponse {

    //    @Test(priority = 1)
    void testXMLResponse() {
        Response response = given()
                .when()
                .get("https://gorest.in/public/v2/users.xml");

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertTrue(response.header("Content-Type").startsWith("application/xml"));

        Assert.assertEquals(response.xmlPath().getString("users.user.id[0]"), "1001");
        Assert.assertEquals(response.xmlPath().getString("users.user.id[1]"), "1002");
    }


    @Test(priority = 2)
    void testXMLResponseBody() {
        Response response = given()
                .when()
                .get("https://gorest.in/public/v2/users.xml");

        Assert.assertEquals(response.statusCode(), 200);

        XmlPath xmlPath = new XmlPath(response.asString());
        List<Integer> ids = xmlPath.getList("users.user.id", Integer.class);
        List<String> names = xmlPath.getList("users.user.name", String.class);

        Assert.assertEquals(ids.size(), 10);
        Assert.assertEquals(names.size(), 10);
        Assert.assertEquals(ids.get(0), Integer.valueOf(1001));
        Assert.assertEquals(names.get(0), "Aarav Sharma");
        Assert.assertEquals(ids.get(1), Integer.valueOf(1002));
        Assert.assertEquals(names.get(1), "Priya Mehta");

        // Verify an ID is present in the response.
        List<String> userIds = xmlPath.getList("users.user.id", String.class);
        Assert.assertTrue(userIds.contains("1009"), "Expected user ID 1009 in XML response");
    }
}
