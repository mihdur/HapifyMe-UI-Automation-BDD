package pages;

import org.openqa.selenium.By;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class PostPage {

    private By postInput = By.name("post_text");
    private By submitButton = By.name("post");

    public void enterPost(String message) {
        $(postInput).setValue(message);
    }

    public void submitPost() {
        $(submitButton).click();
    }

    public void verifyPostVisible(String message) {
        $("body").shouldHave(text(message));
    }
}