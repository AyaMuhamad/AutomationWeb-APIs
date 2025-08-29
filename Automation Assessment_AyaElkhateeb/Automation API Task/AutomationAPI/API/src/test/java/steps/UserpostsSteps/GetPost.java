package steps.UserpostsSteps;

import UserPostsAPI.PostsAPI;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import static org.junit.Assert.*;

public class GetPost {
    PostsAPI postsAPI = new PostsAPI();

    @Given("I get the post with ID {int}")
    public void iGetThePostWithIDPostId(int id) {
        postsAPI.getPostById(id);
    }

    @And("The response status code should be {int}")
    public void theResponseStatusCodeShouldBeStatusCode(int code) {
        assertEquals(code, postsAPI.response.getStatusCode());

    }

    @Then("The post title should be {string}")
    public void thePostTitleShouldBe(String arg0) {
        String actualTitle = postsAPI.response.jsonPath().getString("title");
        assertEquals(arg0, actualTitle);
    }



}