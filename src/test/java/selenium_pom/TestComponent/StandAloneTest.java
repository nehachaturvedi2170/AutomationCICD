package selenium_pom.TestComponent;

import example.LandingPage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;

public class StandAloneTest {
    public static void main(String[] args) {
        //String productName = "ZARA COAT 3";
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");

        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.get("https://rahulshettyacademy.com/client/");
        LandingPage lp = new LandingPage(driver);
        driver.findElement(By.id("userEmail")).sendKeys("shirish@gmail.com");
        driver.findElement(By.id("userPassword")).sendKeys("Shirish@123");
        driver.findElement(By.id("login")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(7));

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));

        List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
        WebElement prod = products.stream().filter(product -> product.findElement
                (By.cssSelector("b")).getText().equals("ZARA COAT 3")).findFirst().orElse(null);
        assert prod != null;
        prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();


        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
        wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
        driver.findElement(By.cssSelector("button[routerlink='/dashboard/cart']")).click();


        List<WebElement> cartProduct = driver.findElements(By.cssSelector(".cartSection h3"));
        Boolean match = cartProduct.stream().anyMatch(cartProducts -> cartProducts.getText().equalsIgnoreCase("ZARA COAT 3"));
        Assert.assertTrue(match);

        driver.findElement(By.cssSelector(".totalRow button")).click();
        Actions actions = new Actions(driver);
        actions.sendKeys(driver.findElement(By.xpath("//*[@placeholder='Select Country']")), "ind").build().perform();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
        driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement element = driver.findElement(By.cssSelector(".action__submit"));
        js.executeScript("window.scrollBy(0, 500)");
        js.executeScript("arguments[0].scrollIntoView();", element);
        element.click();


        String confirmMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
        Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));


    }
}
