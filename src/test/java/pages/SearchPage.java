package pages;

import org.openqa.selenium.By;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class SearchPage {

    private By searchInput = By.cssSelector("input[name='q']");

    public void searchUser(String query) {
        $(searchInput).setValue(query);
    }

    public void verifyResults(String expectedName) {
        $(".search_results").shouldBe(visible);
        $(".search_results").shouldHave(text(expectedName));
    }

    public void openProfile() {
        $(".search_results a").click();
    }
}