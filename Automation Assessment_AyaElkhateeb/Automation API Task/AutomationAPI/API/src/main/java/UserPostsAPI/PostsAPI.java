package UserPostsAPI;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.json.simple.JSONObject;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PostsAPI {
    private String baseUrl = "https://jsonplaceholder.typicode.com";
    public Response response;

    public PostsAPI() {
        RestAssured.baseURI = baseUrl;
    }


    public void createPost(String title, String body, int userId) {
        JSONObject data = new JSONObject();
        data.put("title", title);
        data.put("body", body);
        data.put("userId", userId);

        response = RestAssured
                .given()
                .contentType(ContentType.JSON)
                .body(data.toJSONString())
                .when()
                .post("/posts")
                .then()
                .extract().response();
    }



    public void getPostById(int postId) {
        response = RestAssured
                .given()
                .contentType(ContentType.JSON)
                .when()
                .get("/posts/" + postId)
                .then()
                .extract().response();
    }


    public void getAllPosts() {
        response = RestAssured
                .given()
                .contentType(ContentType.JSON)
                .when()
                .get("/posts")
                .then()
                .extract()
                .response();
    }

    public int countUniqueUsersFromPosts() {
        List<Integer> userIds = response.jsonPath().getList("userId");
        Set<Integer> uniqueUserIds = new HashSet<>(userIds);
        return uniqueUserIds.size();
    }
}
