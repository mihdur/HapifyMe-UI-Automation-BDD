package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.SearchPage;

public class SearchSteps {

    SearchPage searchPage = new SearchPage();

    @When("utilizatorul caută {string} în bara de navigare")
    public void searchUser(String query) {
        searchPage.searchUser(query);
    }

    @Then("ar trebui să vadă o listă de rezultate care conține {string}")
    public void verifyResults(String expectedName) {
        searchPage.verifyResults(expectedName);
    }

    @And("utilizatorul acceseaza profilul")
    public void openProfile() {
        searchPage.openProfile();
    }
}