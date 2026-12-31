import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.Map;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class CookiesDemo {

    //    @Test(priority = 1)
    void testCookies() {
        given()
                .when()
                .get("https://www.google.com/")
                .then()
                .cookie("AEC", "test")
                .statusCode(200)
                .log().all();

    }

    @Test(priority = 1)
    void getCookiesInfo() {
        Response response = given()
                .when()
                .get("https://www.google.com/");


        //get single cookie info
        String cookie_value = response.getCookie("AEC");
        System.out.println("Cookie value is ===>" + cookie_value);

        //get all cookies info
        Map<String, String> cookies_values=response.getCookies();
//        System.out.println("Cookies Key are ===>"+cookies_values.keySet());
//        System.out.println("Cookies values are ===>"+cookies_values.values());
//        System.out.println("Cookies values are ===>"+cookies_values.entrySet());

        for (String k:cookies_values.keySet()){
            String cookie_val=response.getCookie(k);
            System.out.println(k+"   "+cookie_val);

        }
    }
}
