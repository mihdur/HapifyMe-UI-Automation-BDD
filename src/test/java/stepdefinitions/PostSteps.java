package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.PostPage;

public class PostSteps {

    PostPage postPage = new PostPage();

    private String message;

    @When("utilizatorul introduce mesajul {string}")
    public void enterMessage(String message) {
        this.message = message;
        postPage.enterPost(message);
    }

    @And("utilizatorul publică postarea")
    public void publishPost() {
        postPage.submitPost();
    }

    @Then("postarea este afișată în feed")
    public void verifyPost() {
        postPage.verifyPostVisible(message);
    }
}