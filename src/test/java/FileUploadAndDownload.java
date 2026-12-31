import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;
import java.nio.file.Files;

import static io.restassured.RestAssured.given;

public class FileUploadAndDownload {

    @Test
    void singleFileUpload() throws Exception {
        File uploadFile = Files.createTempFile("rest-assured-upload-", ".txt").toFile();
        Files.writeString(uploadFile.toPath(), "REST Assured file upload test");

        Response response = given()
                .multiPart("file", uploadFile)
                .when()
                .post("https://httpbin.org/post");

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertTrue(response.jsonPath().getString("files.file")
                .contains("REST Assured file upload test"));

        Assert.assertTrue(uploadFile.delete());
    }

    @Test
    void multipleFileUpload() throws Exception {
        File firstFile = Files.createTempFile("rest-assured-first-", ".txt").toFile();
        File secondFile = Files.createTempFile("rest-assured-second-", ".txt").toFile();
        Files.writeString(firstFile.toPath(), "First uploaded file");
        Files.writeString(secondFile.toPath(), "Second uploaded file");

        Response response = given()
                .multiPart("firstFile", firstFile)
                .multiPart("secondFile", secondFile)
                .when()
                .post("https://httpbin.org/post");

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertTrue(response.jsonPath().getString("files.firstFile")
                .contains("First uploaded file"));
        Assert.assertTrue(response.jsonPath().getString("files.secondFile")
                .contains("Second uploaded file"));

        Assert.assertTrue(firstFile.delete());
        Assert.assertTrue(secondFile.delete());
    }

    @Test
    void fileDownload() {
        byte[] downloadedData = given()
                .when()
                .get("https://httpbin.org/robots.txt")
                .then()
                .statusCode(200)
                .extract()
                .asByteArray();

        Assert.assertTrue(downloadedData.length > 0);

    }
}
