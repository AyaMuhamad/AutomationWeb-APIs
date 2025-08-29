package OnlineShop.com.pages.Practice_with_React_SDET_Unicorns_Test_Site;

import OnlineShop.com.pages.CommonPages.base;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;


import java.time.Duration;

public class MainPage extends base {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    By ProfileIcon = By.className("account-setting-active");
    By SignUpOption = By.linkText("Register");
    By LogOutOption = By.cssSelector("[style=\"cursor: pointer;\"]");
    By Login = By.linkText("Login");
    By assertionKeyword = By.cssSelector("div:nth-child(1) > h4");
    By KeyboardChoice = By.cssSelector("li:nth-child(4) > div > button > span");
    By ApplyBtn = By.cssSelector("button[class=\"btn btn-primary\"]");
    By KeyboardProduct= By.linkText("Logitech Wireless Keyboard and Mouse Combo - Black (MK270)");
    By CartBt= By.cssSelector("button[class=\"icon-cart\"]");
    By NoItemsFlag = By.cssSelector("p[class=\"text-center\"]");
    By AddToCartBtn = By.cssSelector(" div.pro-details-cart.btn-hover > button");
    By ProductTab= By.cssSelector("div.col-xl-8.col-lg-8.d-none.d-lg-block > div > nav > ul > li:nth-child(2) > a");
    By LaptopCheckbox = By.cssSelector(" li:nth-child(2) > div > button > span");
    By DellProduct= By.linkText("Dell Chromebook 11 3120 (11.6\", Intel Celeron N2840, 4GB RAM, 16GB SSD, Latest Chromebook OS) - Refurbished");
    By DellPrice= By.cssSelector("li:nth-child(1) > div.shopping-cart-title > span");
    By KeyboardPrice= By.cssSelector(" li:nth-child(2) > div.shopping-cart-title > span");
    By TotalPrice = By.cssSelector("span[class=\"shop-total\"]");


    public void ClickOnProfileIcon(){
        driver.findElement(ProfileIcon).click();

        WebElement registerLink = wait.until(ExpectedConditions.elementToBeClickable(SignUpOption));
        registerLink.click();
    }

    public void HomePageOpened(){
        driver.findElement(ProfileIcon).click();
        wait.until(ExpectedConditions.elementToBeClickable(LogOutOption));
        Assert.assertTrue(driver.findElement(LogOutOption).isDisplayed());
    }

    public void Login(){
        driver.findElement(LogOutOption).click();
        driver.findElement(Login).click();
    }

    public void LoginAssertion(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(assertionKeyword));
        Assert.assertTrue(driver.findElement(assertionKeyword).isDisplayed());
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

    }

    public void ChooseKeyboardCategory() throws InterruptedException {
        Thread.sleep(3000);
        driver.findElement(KeyboardChoice).click();
    }
    public void ClickOnApplyBtn(){
        WebElement Apply= wait.until(ExpectedConditions.elementToBeClickable(ApplyBtn));
        Apply.click();
    }
    public void ValidateThatKeyboardProductsAppears(){
       wait.until(ExpectedConditions.visibilityOfElementLocated(KeyboardProduct));
        Assert.assertTrue(driver.findElement(KeyboardProduct).isDisplayed());
    }

    public void ChooseThe_keyboardProduct(){
        driver.findElement(KeyboardProduct).click();
    }
    public void validateCartIsEmpty(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(CartBt));
        driver.findElement(CartBt).click();

        WebElement element = driver.findElement(NoItemsFlag);
        String actualText = element.getText();

        Assert.assertEquals(actualText , "No items added to cart");

    }
    public void AddToCartBtn(){
        wait.until(ExpectedConditions.elementToBeClickable(AddToCartBtn));
        driver.findElement(AddToCartBtn).click();
    }

    public void ClickOnProductTab(){
        driver.findElement(ProductTab).click();
    }
    public void LaptopCheckbox(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(LaptopCheckbox));
        driver.findElement(LaptopCheckbox).click();
    }
    public void ChooseLaptopDell(){
        driver.findElement(DellProduct).click();
    }

    public void validateCart(){
        driver.findElement(CartBt).click();
        Assert.assertTrue(driver.findElement(KeyboardProduct).isDisplayed());
        Assert.assertTrue(driver.findElement(KeyboardPrice).isDisplayed());
        Assert.assertTrue(driver.findElement(DellProduct).isDisplayed());
        Assert.assertTrue(driver.findElement(DellPrice).isDisplayed());
    }

    public void TotalAmount(){
        WebElement element = driver.findElement(TotalPrice);
        String actualText = element.getText();

        Assert.assertEquals(actualText, "$733.00");
    }

}
