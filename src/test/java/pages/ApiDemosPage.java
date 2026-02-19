package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class ApiDemosPage extends BasePage {

    // Android locators
    private final By accessibilityOption;
    private final By preferenceOption;
    private final By preferenceDependenciesOption;
    private final By wifiCheckBox;
    public ApiDemosPage(AppiumDriver driver) {
        super(driver);
        accessibilityOption = byLocator(driver, AppiumBy.accessibilityId("Accessibility"), null);
        preferenceOption = byLocator(driver, AppiumBy.accessibilityId("Preference"), null);
        preferenceDependenciesOption = byLocator(driver, AppiumBy.accessibilityId("3. Preference dependencies"), null);
        wifiCheckBox = byLocator(driver, By.id("android:id/checkbox"), null);
    }

    public void clickOnAccessibility() {
        click(accessibilityOption);
    }

    public void clickOnPreference() {
        click(preferenceOption);
    }

    public void clickOnPreferenceDependencies() {
        click(preferenceDependenciesOption);
    }

    public void selectWifiCheckbox() {
        click(wifiCheckBox);
    }

    public boolean isWifiEnabled() {
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        String isChecked = getAttribute(wifiCheckBox, "checked");
        return "true".equalsIgnoreCase(isChecked);
    }
}
