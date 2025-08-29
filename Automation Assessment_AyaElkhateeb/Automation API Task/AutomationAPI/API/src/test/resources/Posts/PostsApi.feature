Feature: Posts Management

  @testcase1
  Scenario Outline: Create a New Post Under Specific User
    Given I set the posts API base URL
    When I add the Title "<title>" and the body "<body>" under the specific user <UserID> in the request body
    Then The Post should be added successfully

    Examples:
      | title       | body             | UserID |
      | New Post    | New post body    | 1      |

  @testcase2
  Scenario Outline: Get a specific post by ID
    Given I get the post with ID <postId>
    Then The post title should be "<title>"
    And The response status code should be <statusCode>

    Examples:
      | postId | title                               | statusCode |
      | 20      | doloribus ad provident suscipit at | 200        |


  @testcase3
  Scenario: Get all posts and verify number of unique users who created them
    Given I set the base URL
    And I retrieve all posts
    Then I should get posts from a total of 10 unique users
