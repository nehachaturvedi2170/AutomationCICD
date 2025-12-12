package selenium_pom.TestComponent;

import example.*;
import org.apache.commons.io.FileUtils;
import org.example.OrderPage;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

public class UserDataTest extends BaseTest {
    String productName = "ZARA COAT 3";


    @Test(dataProvider = "getData", groups = "Purchase")
    public void UserData(HashMap<String, String> input) throws IOException, InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        ProductCatalogue productCat = lp.LoginApplication(input.get("email"), input.get("password"));
        List<WebElement> products = productCat.getProductList();
        productCat.addProductToCart(input.get("product"));
        MyCart cartPage = productCat.goToCartPage();
        Boolean match = cartPage.VerifyProductDisplay(input.get("product"));
        Assert.assertTrue(match);
        CheckoutPage checkoutPage = cartPage.goToCheckoutPage();
        checkoutPage.SelectCountry("ind");
        ConfirmationPage confirmationPage = checkoutPage.SubmitOrder();
        String confirmMessage = confirmationPage.getConfirmationMessage();
        Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));


    }

    @Test(dependsOnMethods = {"UserData"})
    public void OrderHistoryTest(HashMap<String, String> input){
        ProductCatalogue productCat = lp.LoginApplication(input.get("email"), input.get("password"));
        OrderPage orderPage = productCat.goToOrderPage();
        Assert.assertTrue(orderPage.VerifyOrderDisplay(input.get("product"))) ;

    }

    @DataProvider
    public Object[][] getData() throws IOException {
//        HashMap<String,String> map = new HashMap<String, String>();
//        map.put("email", "shirish@gmail.com");
//        map.put("password","Shirish@123" );
//        map.put("product", "ZARA COAT 3");
        List<HashMap<String, String>> data = getJsonDataToMap(System.getProperty("user.dir")+"//src//test//java//Data//PurchaseOrder.json");
        return new Object [][] {{data.get(0)},{data.get(1)}};
    }
}
