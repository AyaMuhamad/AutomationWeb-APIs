package OnlineShop.com.pages.Practice_with_React_SDET_Unicorns_Test_Site;

import OnlineShop.com.pages.CommonPages.base;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;

import javax.swing.*;

public class LoginPage extends base {
    By Email = By.id("email");
    By Password = By.id("password");

    public void Login_Page()  {
        driver.findElement(Email).sendKeys(BaseEmail);
        driver.findElement(Password).sendKeys(BasePassword);

        Actions actions = new Actions(driver);
        actions.sendKeys(Keys.ENTER).perform();


    }

}