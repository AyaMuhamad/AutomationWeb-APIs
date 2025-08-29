package steps.Practice_with_React_SDET_Unicorns_Test_Site;

import OnlineShop.com.pages.Practice_with_React_SDET_Unicorns_Test_Site.LoginPage;
import OnlineShop.com.pages.Practice_with_React_SDET_Unicorns_Test_Site.MainPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class PurchaseProductsSteps {
    LoginPage LoginPageObj = new LoginPage();
    MainPage MainPageObj = new MainPage();

    @Given("That the user click on the Login Option")
    public void thatTheUserClickOnTheLoginOption() {
        MainPageObj.Login();
    }

    @When("The user fill Email and Password Correctly")
    public void theUserFillEmailAndPasswordCorrectly() {
        LoginPageObj.Login_Page();
    }

    @Then("The user will navigate to the home page successfully")
    public void theUserWillNavigateToTheHomePageSuccessfully() {
        MainPageObj.LoginAssertion();
    }

    @And("The user Click on Keyboards in categories in home page")
    public void theUserClickOnKeyboardsInCategoriesInHomePage() throws InterruptedException {

        MainPageObj.ChooseKeyboardCategory();
    }

    @And("Click On Apply")
    public void clickOnApply() {
        MainPageObj.ClickOnApplyBtn();
    }

    @Then("The Keyboard Products are appear")
    public void theKeyboardProductsAreAppear() {
        MainPageObj.ValidateThatKeyboardProductsAppears();
    }

    @And("Click on product Logitech Wireless Keyboard")
    public void clickOnProductLogitechWirelessKeyboard() {
        MainPageObj.ChooseThe_keyboardProduct();
    }

    @Then("Validate that product cart is empty")
    public void validateThatProductCartIsEmpty() {
        MainPageObj.validateCartIsEmpty();
    }

    @And("Click on Add to Cart")
    public void clickOnAddToCart() {
        MainPageObj.AddToCartBtn();
    }

    @And("Click on Products tab in header")
    public void clickOnProductsTabInHeader() {
        MainPageObj.ClickOnProductTab();
    }

    @And("Click on Laptop in categories in home page")
    public void clickOnLaptopInCategoriesInHomePage() {
        MainPageObj.LaptopCheckbox();
    }

    @And("choose product name Dell Chromebook")
    public void chooseProductNameDellChromebook() {
        MainPageObj.ChooseLaptopDell();
    }


    @Then("Validate that two products which include \\(title and Price) are successfully added in cart")
    public void validateThatTwoProductsWhichIncludeTitleAndPriceAreSuccessfullyAddedInCart() {
        MainPageObj.validateCart();
    }

    @Then("Validate that total amount is calculated correctly")
    public void validateThatTotalAmountIsCalculatedCorrectly() {
        MainPageObj.TotalAmount();
    }



}