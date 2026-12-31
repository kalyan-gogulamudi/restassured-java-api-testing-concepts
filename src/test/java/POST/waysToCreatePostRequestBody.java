package POST;

import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;

import static io.restassured.RestAssured.*;

/*
different ways to create Post request body
1) Post request body using HashMap
2) Post request body creation using Org.json
3) Post request body creation using POJO class
4) Post request body creation json file data

 */

public class waysToCreatePostRequestBody {
    int id;
    //1) Post request body using HashMap

    //    @Test(priority = 1)
    void testPostUsingHashMap() {
        HashMap data = new HashMap<>();
        data.put("name", "Kalyan");
        data.put("job", "QA");

        id = given()
                .contentType("application/json")
                .body(data)
                .when()
                .post("https://reqres.in/api/users")
                .jsonPath().getInt("id");
    }

    @Test(priority = 2, dependsOnMethods = {"testPostUsingExternalFile"})
    void testDelete() {

        given()
                .when()
                .delete("https://reqres.in/api/users/" + id)
                .then()
                .statusCode(204)
                .log().all();

    }

    //    @Test(priority = 1)
    void testPostUsingJsonLibrary() {

        JSONObject data = new JSONObject();
        data.put("name", "Test");
        data.put("job", "QA");


        id = given()
                .contentType("application/json")
                .body(data.toString())
                .when()
                .post("https://reqres.in/api/users")
                .jsonPath().getInt("id");
    }


    //3) Post request body creation using POJO class
//    @Test(priority = 1)
    void testPostUsingPOJOClass() {

        Pojo_PostRequest data = new Pojo_PostRequest();
        data.setName("test");
        data.setJob("QA");

        id = given()
                .contentType("application/json")
                .body(data)
                .when()
                .post("https://reqres.in/api/users")
                .jsonPath().getInt("id");
    }


    @Test(priority = 1)
    void testPostUsingExternalFile() throws FileNotFoundException {

        File f = new File(".\\testdata\\payload\\create_request.json");
        FileReader fr = new FileReader(f);
        JSONTokener jt = new JSONTokener(fr);
        JSONObject data = new JSONObject(jt);

        id = given()
                .contentType("application/json")
                .body(data.toString())
                .when()
                .post("https://reqres.in/api/users")
                .jsonPath().getInt("id");
    }


}
