package stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

import pages.DashboardPage;
import pages.SettingsPage;

import java.util.Map;

public class SettingsSteps {

    DashboardPage dashboardPage = new DashboardPage();
    SettingsPage settingsPage = new SettingsPage();

    @When("utilizatorul da click pe Setting din pagina")
    public void userClicksSettings() {
        dashboardPage.clickSettings();
    }

    @And("utilizatorul adauga {string} în campul First Name")
    public void addFirstName(String firstName) {
        settingsPage.enterFirstName(firstName);
    }

    @And("utilizatorul adauga {string} în campul Last Name")
    public void addLastName(String lastName) {
        settingsPage.enterLastName(lastName);
    }

    @And("salveaza modificarile")
    public void saveChanges() {
        settingsPage.clickSaveChanges();
    }

    @Then("ar trebui să vadă mesajul de confirmare")
    public void verifyConfirmationMessage() {
        settingsPage.verifyDetailsUpdatedMessage();
    }

    @When("utilizatorul completează datele profilului")
    public void utilizatorulCompleteazaDateleProfilului(DataTable table) {

        Map<String, String> data = table.asMap(String.class, String.class);

        settingsPage.fillSetting(
                data.get("firstName"),
                data.get("lastName")
        );
    }
    @Then("câmpul obligatoriu este invalid")
    public void verifyInvalidField() {
        settingsPage.verifyRequiredFieldValidation();
    }

}