package selenium_pom.TestComponent;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.time.Duration;

public class ErrorValidationTest extends BaseTest {

    @Test(groups = "Purchase")
    public void UserData() throws IOException, InterruptedException {
        String productName = "ZARA COAT 3";
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        lp.LoginApplication("shirish@gmail.com", "Shirish@3");
       Assert.assertEquals(lp.getErrorMessage(), "Incorrect email or password.");


    }
}
