import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class Authentications {


    @Test(priority = 1)
    void testBasicAuthentication(){

        given()
                .auth().basic("postman","password")
                .when()
                .get("https://postman-echo.com/basic-auth")
                .then()
                .statusCode(200)
                .body("authenticated",equalTo(true))
                .log().all();

    }

    @Test(priority = 2)
    void testDigestAuthentication(){

        given()
                .auth().digest("postman","password")
                .when()
                .get("https://postman-echo.com/digest-auth")
                .then()
                .statusCode(200)
                .body("authenticated",equalTo(true))
                .log().all();

    }

    @Test(priority = 3)
    void testPreemptiveAuthentication(){

        given()
                .auth().preemptive().basic("postman","password")
                .when()
                .get("https://postman-echo.com/basic-auth")
                .then()
                .statusCode(200)
                .body("authenticated",equalTo(true))
                .log().all();
    }

//    @Test(priority = 4)
    void testBearerTokenAuthentication(){

        String bearToken="token";

        given()
                .header("Authorization", "Bearer "+bearToken)
                .when()
                .get("https://api.github.com/user/repos")
                .then()
                .statusCode(200)
                .log().all();

    }

//    @Test(priority = 4)
//    void testOAuth1Authentication(){
//        given()
//                .auth().oauth("consumerKey","comsumersecret","tokenSecrete")
//                .when()
//                .get("url")
//                .then()
//                .statusCode(200)
//                .log().all();
//
//    }

//    @Test(priority = 4)
    void testOAuth2Authentication(){

        given()
                .auth().oauth2("token")
                .when()
                .get("https://api.github.com/user/repos")
                .then()
                .statusCode(200)
                .log().all();

    }


//    @Test(priority = 4)
    void testAPIKeyAuthentication(){

        given()
                .queryParam("appID","tetft")
                .pathParams("mypath","/test/user/v2")
                .queryParam("q","Delhi")
                .queryParam("units","metrics")
                .queryParam("cnt","7")

                .when()
                .get("https://test,com/{mypath}")
                .then()
                .statusCode(200)
                .log().all();

    }
}
