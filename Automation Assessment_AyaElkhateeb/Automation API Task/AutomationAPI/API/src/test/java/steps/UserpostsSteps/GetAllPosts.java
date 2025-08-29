package steps.UserpostsSteps;

import UserPostsAPI.PostsAPI;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

import static org.junit.Assert.assertEquals;

public class GetAllPosts {
    PostsAPI postObj = new PostsAPI();
    @Given("I set the base URL")
    public void iSetTheBaseURLTo() {

        postObj = new PostsAPI();
    }

    @And("I retrieve all posts")
    public void iRetrieveAllPosts() {
        postObj.getAllPosts();
    }

    @Then("I should get posts from a total of {int} unique users")
    public void iShouldGetPostsFromATotalOfUniqueUsers(int arg0) {
        int actualCount = postObj.countUniqueUsersFromPosts();
        assertEquals(arg0, actualCount);
    }
}
