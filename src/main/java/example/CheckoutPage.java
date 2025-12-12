package example;

import AbstractComponent.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage extends AbstractComponent {
    WebDriver driver;
    public CheckoutPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    @FindBy (css = ".action__submit")
    WebElement submit;
    @FindBy (xpath = "//*[@placeholder='Select Country']")
    WebElement country;

    @FindBy (xpath = "//*[contains(text(), ' India')]")
    WebElement selectCountry;

    By ListOfCountry = By.cssSelector(".ta-results");

    public void SelectCountry(String countryName){
        Actions actions = new Actions(driver);
        actions.sendKeys(country,countryName).build().perform();
        waitForElementToAppear(ListOfCountry);
        selectCountry.click();

    }
    public ConfirmationPage SubmitOrder(){
        JavascriptExecutor js = (JavascriptExecutor) driver;
         js.executeScript("window.scrollBy(0, 500)");
        js.executeScript("arguments[0].scrollIntoView();", submit);
        submit.click();
        return new ConfirmationPage(driver);
    }

}
