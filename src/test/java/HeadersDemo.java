import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class HeadersDemo {

//    @Test(priority = 1)
    void testHeaders() {
        given()
                .when()
                .get("https://www.google.com/")
                .then()
                .statusCode(200)
                .header("Content-Type", containsString("text/html"));

    }


    @Test(priority = 1)
    void getHeaders() {
       Response resposne=given()
                .when()
                .get("https://www.google.com/");

       //get single header info
        String header_val=resposne.getHeader("Content-Type");
        System.out.println("Content type header value is ==>"+header_val);

        Headers myheaders = resposne.getHeaders();
        for (Header hd:myheaders){
            System.out.println(hd.getName()+"   "+hd.getValue());
        }

    }
}
