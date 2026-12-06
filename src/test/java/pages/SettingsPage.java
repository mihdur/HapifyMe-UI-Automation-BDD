package pages;

import org.openqa.selenium.By;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;

import static org.junit.Assert.assertFalse;
import static com.codeborne.selenide.Selenide.executeJavaScript;

public class SettingsPage {

    private By firstNameInput = By.name("first_name");
    private By lastNameInput = By.name("last_name");
    private By saveButton = By.name("update_details");

    public void enterFirstName(String firstName) {
        $(firstNameInput).setValue(firstName);
    }

    public void enterLastName(String lastName) {
        $(lastNameInput).setValue(lastName);
    }

    public void clickSaveChanges() {
        $(saveButton).click();
    }

    public void verifyDetailsUpdatedMessage() {
        $("body").shouldHave(text("Details updated!"));
    }

//    public void fillSetting(String firstName, String lastName) {
//    }

    public void fillSetting(String firstName, String lastName) {
        enterFirstName(firstName);
        enterLastName(lastName);
    }

    public void verifyRequiredFieldValidation() {

        Boolean firstNameValid = executeJavaScript(
                "return arguments[0].checkValidity();",
                $(firstNameInput)
        );

        Boolean lastNameValid = executeJavaScript(
                "return arguments[0].checkValidity();",
                $(lastNameInput)
        );

        assertFalse(firstNameValid && lastNameValid);
    }
}