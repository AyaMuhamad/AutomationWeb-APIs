package steps.Practice_with_React_SDET_Unicorns_Test_Site;

import OnlineShop.com.pages.Practice_with_React_SDET_Unicorns_Test_Site.MainPage;
import OnlineShop.com.pages.Practice_with_React_SDET_Unicorns_Test_Site.SignUpPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SignUpSteps {
    MainPage MainPageObj = new MainPage();
    SignUpPage SignUpObj = new SignUpPage();
    @Given("That the user click on the register icon")
    public void thatTheUserClickOnTheRegisterIcon() {
        MainPageObj.ClickOnProfileIcon();
    }

    @When("The user fill all required data on the registration page")
    public void theUserFillAllRequiredDataOnTheRegistrationPage() {
        SignUpObj.FillDataOnTheRegistrationPage();
    }

    @Then("The user account will be created successfully")
    public void theUserAccountWillBeCreatedSuccessfully() {
        MainPageObj.HomePageOpened();

    }
}
