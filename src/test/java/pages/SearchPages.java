package pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class SearchPages extends BasePage {

    private final By searchBar;
    private final By searchIcon;
    private final By firstContent;
    private final By searchBar2;
    private final By firstContentSelect;
    private final By bulletWaterMark;
    private final By seriesListed;
    private final By cancelIcon;
    private final By homeNavigationIcon;
    public SearchPages(AppiumDriver driver) {
        super(driver);
        searchBar = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Explore...\"]"), By.xpath("//XCUIElementTypeTextField[@value=\"Explory...\"]"));
        searchIcon = byLocator(driver, By.xpath("//android.widget.EditText/android.widget.Button"), By.xpath("//XCUIElementTypeButton[@name=\"Search\"]"));
        firstContent = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Last Searched\"]"), By.xpath("//XCUIElementTypeStaticText[@name='Last Searched']"));
        searchBar2 = byLocator(driver, By.xpath("//android.widget.EditText"), null);
        firstContentSelect = byLocator(driver, By.xpath("//android.view.View[@content-desc=\"Amma Hendathi Drama poster\"]"), By.xpath("(//XCUIElementTypeCollectionView//XCUIElementTypeCell)[1]"));
        bulletWaterMark = byLocator(driver, By.xpath("//android.widget.ImageView[@content-desc=\"Bullet watermark\"]"), null);
        seriesListed = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Khara Aaropi Kon?\"]"), null);
        cancelIcon = byLocator(driver, By.xpath("//android.view.View[@content-desc=\"Cancel\"]"), null);
        homeNavigationIcon = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Home\"]"), null);
    }

    public boolean isSearchBarDisplayed() { return isElementDisplayed(searchBar); }
    public void searchBarClick() { click(searchBar); }

    public void searchEpisode(String Content) {
        sendKeys(searchBar2, Content);
        click(searchIcon);
    }

    public boolean isFirstContentDisplayed(String content) { return isElementDisplayed(firstContent); }
    public void firstContentSelect() { click(firstContentSelect); }
    public boolean isWaterMarkDisplayed(String content) { return isElementDisplayed(bulletWaterMark); }
    public boolean isSeriesListed() { return isElementDisplayed(seriesListed); }
    public boolean isCancelIconDisplayed() { return isElementDisplayed(cancelIcon); }
    public void clickCancelIcon() { click(cancelIcon); }
    public boolean isHomeScreenDisplayed() { return isElementDisplayed(homeNavigationIcon); }

    public boolean isKeyboardVisible() {
        try {
            return ((AndroidDriver) driver).isKeyboardShown();
        } catch (Exception e) {
            return false;
        }
    }
}
