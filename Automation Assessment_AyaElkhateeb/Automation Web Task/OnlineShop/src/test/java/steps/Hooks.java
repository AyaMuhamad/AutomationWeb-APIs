package steps;
import io.cucumber.java.AfterAll;
import io.cucumber.java.BeforeAll;
import io.github.bonigarcia.wdm.WebDriverManager;
import OnlineShop.com.pages.CommonPages.base;
import org.openqa.selenium.chrome.ChromeDriver;
import utils.ConfigReader;


import java.util.concurrent.TimeUnit;


public class Hooks extends base {


    @BeforeAll
    public static void start () {
        ConfigReader.loadProperties();

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        String baseUrl = ConfigReader.getProperty("baseUrl");
        System.out.println("Navigating to: " + baseUrl);
        driver.get(baseUrl);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);

    }

    @AfterAll
    public static void quit()
    {
        driver.quit();
    }

}

