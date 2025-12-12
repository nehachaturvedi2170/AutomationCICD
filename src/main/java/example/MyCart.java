package example;

import AbstractComponent.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class MyCart extends AbstractComponent {
    WebDriver driver;
    public MyCart(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }


    @FindBy(css = ".totalRow button")
    WebElement checkoutEle;


    private By items = By.cssSelector(".cartSection h3");


    public boolean VerifyProductDisplay(String productName) {
        List<WebElement> cartProducts = driver.findElements(items);
        Boolean match = cartProducts.stream().anyMatch(Product -> Product.getText().equalsIgnoreCase(productName));
        return match;
    }

    public CheckoutPage goToCheckoutPage() {
        checkoutEle.click();
        return new CheckoutPage(driver);
    }
}

