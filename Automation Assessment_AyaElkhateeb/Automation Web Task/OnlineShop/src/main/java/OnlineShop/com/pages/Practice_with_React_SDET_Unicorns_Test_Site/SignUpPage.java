package OnlineShop.com.pages.Practice_with_React_SDET_Unicorns_Test_Site;

import OnlineShop.com.pages.CommonPages.base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SignUpPage extends base {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    By UserName = By.id("username");
    By Email = By.id("email");
    By Password = By.id("password");
    By Gender = By.id("gender");
    By submitBtn = By.cssSelector("[type='submit']");

    public void FillDataOnTheRegistrationPage(){
        driver.findElement(UserName).sendKeys("Aya Mohamed");
        driver.findElement(Email).sendKeys(BaseEmail);
        driver.findElement(Password).sendKeys(BasePassword);

        WebElement genderElement = driver.findElement(Gender);
        Select genderSelect = new Select(genderElement);
        genderSelect.selectByIndex(1);

        WebElement Submit = wait.until(ExpectedConditions.elementToBeClickable(submitBtn));
        Submit.click();
    }




}
