package OnlineShop.com.pages.CommonPages;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.support.ui.FluentWait;

import java.util.UUID;


public class base {

    public static WebDriver driver;
    public static FluentWait<WebDriver> wait = new FluentWait<>(driver);
    public static String randomString = UUID.randomUUID().toString().replaceAll("-", "").substring(0, 7);
    public static String BaseEmail =randomString+"@gmail.com";
    public static String BasePassword = "Aya123456789";


}

