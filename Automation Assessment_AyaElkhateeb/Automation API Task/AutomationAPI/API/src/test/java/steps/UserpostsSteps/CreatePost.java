package steps.UserpostsSteps;

import UserPostsAPI.PostsAPI;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;
import org.junit.Assert;

public class CreatePost {

    private PostsAPI postsAPI;
    private Response response;

    @Given("I set the posts API base URL")
    public void iSetThePostsAPIBaseURL() {
        postsAPI = new PostsAPI();
    }

    @When("I add the Title {string} and the body {string} under the specific user {int} in the request body")
    public void iAddTheTitleAndTheBodyUnderTheSpecificUserInTheRequestBody(String title, String body, int userId) {
        postsAPI.createPost(title, body, userId);
        response = postsAPI.response;
    }

    @Then("The Post should be added successfully")
    public void thePostShouldBeAddedSuccessfully() {
        Assert.assertEquals(201, response.getStatusCode());
        Assert.assertNotNull(response.jsonPath().getString("title"));
    }
}
