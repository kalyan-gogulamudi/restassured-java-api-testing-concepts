import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class ParsingJsonResponseData {

    //    @Test(priority = 1)
    void testJsonResponse() {

        //Approach1
        /*given()
                .contentType("application/json")
                .when()
                .get("https://reqres.in/api/users?page=2")
                .then()
                .statusCode(200)
                .header("Content-Type", "application/json; charset=utf-8")
                .log().all()
                .body("data[2].avatar", equalTo("https://reqres.in/img/faces/9-image.jpg"));

         */

        //Approach2
        Response response = given()
                .contentType("application/json")
                .when()
                .get("https://reqres.in/api/users?page=2");

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.header("Content-Type"), "application/json; charset=utf-8");

        String email = response.jsonPath().get("data[2].email").toString();
        Assert.assertEquals(email, "tobias.funke@reqres.in");
    }


    @Test(priority = 2)
    void testJsonResponseBodyData() {


        Response response = given()
                .contentType(ContentType.JSON)
                .when()
                .get("https://reqres.in/api/users?page=2");

        /*Assert.assertEquals(response.getStatusCode(),200);
        Assert.assertEquals(response.header("Content-Type"),"application/json; charset=utf-8");
        String email=response.jsonPath().get("data[2].email").toString();
        Assert.assertEquals(email,"tobias.funke@reqres.in");*/

        //JSONObject class
        JSONObject jo = new JSONObject(response.getBody().asString()); // converting the response body to JSONObject
        /*for (int i = 0; i < jo.getJSONArray("data").length(); i++) {
            String email = jo.getJSONArray("data").getJSONObject(i).get("email").toString();
            System.out.println(email);
        }

         */
        boolean status = false;
        for (int i = 0; i < jo.getJSONArray("data").length(); i++) {
            String email = jo.getJSONArray("data").getJSONObject(i).get("email").toString();
            if (email.equals("george.edwards@reqres.in")) {
                status = true;
                break;
            }
        }
        Assert.assertEquals(status, true);

        boolean status1=false;
        for (int i = 0; i < jo.getJSONArray("data").length(); i++) {
            String avator = jo.getJSONArray("data").getJSONObject(i).get("avatar").toString();
            if (avator.equals("https://reqres.in/img/faces/11-image.jpg")) {
                status1 = true;
                break;
            }
        }
        Assert.assertEquals(status1,true);
    }
}
