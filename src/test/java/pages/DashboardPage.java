package pages;

import org.openqa.selenium.By;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class DashboardPage {

    private By settingsButton = By.cssSelector("a[href='settings.php']");

    public void clickSettings() {
        $(settingsButton).click();
    }
}