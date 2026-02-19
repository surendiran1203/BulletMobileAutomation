package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class UiKitCatalogPage extends BasePage {

    // iOS locators
    private final By alertViewsMenu;
    private final By okCancelOption;
    private final By textEntry;
    private final By cancelTextEntry;
    private final By okTextEntry;
    private final By searchMenu;
    private final By defaultSearch;
    private final By customSearch;
    private final By scopeOneDefault;
    private final By customSearchPage;
    public UiKitCatalogPage(AppiumDriver driver) {
        super(driver);
        alertViewsMenu = byLocator(driver, AppiumBy.accessibilityId("Alert views"), null);
        okCancelOption = byLocator(driver, AppiumBy.accessibilityId("Okay / Cancel"), null);
        textEntry = byLocator(driver, AppiumBy.accessibilityId("Text Entry"), null);
        cancelTextEntry = byLocator(driver, AppiumBy.accessibilityId("Cancel"), null);
        okTextEntry = byLocator(driver, AppiumBy.accessibilityId("OK"), null);
        searchMenu = byLocator(driver, AppiumBy.accessibilityId("Search"), null);
        defaultSearch = byLocator(driver, AppiumBy.accessibilityId("Default"), null);
        customSearch = byLocator(driver, AppiumBy.accessibilityId("Custom"), null);
        scopeOneDefault = byLocator(driver, AppiumBy.accessibilityId("Scope One"), null);
        customSearchPage = byLocator(driver, By.xpath("//XCUIElementTypeStaticText[@name=\"Custom Search Bar\"]"), null);
    }

    public void clickOnAlertViews() {
        driver.findElement(AppiumBy.name("Alert Views")).click();
    }

    public void clickOnTextEntry() {
        click(textEntry);
    }

    public boolean isPopUpDisplayed() {
        return isElementPresent(cancelTextEntry);
    }

    public void cancelTextEntry() {
        click(cancelTextEntry);
    }

    public void okTextEntry() {
        click(okTextEntry);
    }

    public void clickOnSearchOption() {
        click(searchMenu);
    }

    public void clickOnDefaultSearch() {
        click(defaultSearch);
    }

    public boolean isDefaultPageDisplayed() {
        return isElementPresent(scopeOneDefault);
    }

    public void clickOnSearchToGoBack() {
        click(searchMenu);
    }

    public void clickOnCustomSearch() {
        click(customSearch);
    }

    public boolean isCustomPageDisplayed() {
        return isElementPresent(customSearchPage);
    }
}
