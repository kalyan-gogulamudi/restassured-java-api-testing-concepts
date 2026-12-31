import com.github.javafaker.Faker;
import org.testng.annotations.Test;

public class FakerGenerateDummyData {


    @Test
    void testGenerateDummyData(){

        Faker faker=new Faker();

        String fstname= faker.name().firstName();
        String fullname= faker.name().fullName();
        String lstname= faker.name().lastName();

        String usrname= faker.name().username();
        String pwd= faker.internet().password();

        String email= faker.internet().emailAddress();

        System.out.println("Full Name :"+fullname);
        System.out.println("First Name :"+fstname);
        System.out.println("Last Name :"+lstname);
        System.out.println("user name :"+usrname);
        System.out.println("user password :"+pwd);
        System.out.println("email :"+email);
    }
}
