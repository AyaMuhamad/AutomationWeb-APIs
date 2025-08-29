package steps;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"src/test/resources/Posts/PostsApi.feature"},
        glue = {"steps"},tags = " ",
        plugin = {"pretty", "html:target/cucumber-reports.html"}
)
public class runner extends AbstractTestNGCucumberTests {
}

