import POST.Pojo_PostRequest;
import org.testng.annotations.Test;
import org.testng.Assert;
import tools.jackson.databind.ObjectMapper;

// POJO --> Serialize --> JSON object --> Deserialize --> POJO
public class SerializationAndDeSeriialization {

    // Serialization : Pojo -->Json
    @Test
    void convertPojoToJson() throws Exception {

        // Create Java object using POJO class
        Pojo_PostRequest user_pojo = new Pojo_PostRequest();
        user_pojo.setJob("QA");
        user_pojo.setName("test");

        // Convert Java object --> JSON object (serialization)
        ObjectMapper objectMapper = new ObjectMapper();
        String jsonData = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(user_pojo);

        System.out.println(jsonData);
        Assert.assertTrue(jsonData.contains("\"name\""));
        Assert.assertTrue(jsonData.contains("\"job\""));
    }

    // De-Serialization : Json -->Pojo
    @Test
    void convertJsonToPOjo() throws Exception {

        String jsonData = """
                {
                  "job": "QA",
                  "name": "test"
                }
                """;

        //convert jsondata -->pojo

        ObjectMapper objectMapper = new ObjectMapper();
        Pojo_PostRequest userPojo = objectMapper.readValue(jsonData, Pojo_PostRequest.class); //convert json to pojo

        Assert.assertEquals(userPojo.getName(), "test");
        Assert.assertEquals(userPojo.getJob(), "QA");
    }
}
