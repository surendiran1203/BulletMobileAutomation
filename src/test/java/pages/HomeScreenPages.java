package pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.Arrays;

public class HomeScreenPages extends BasePage {

    private final By HomeNavClick;
    private final By SFDBannerDisplay;
    private final By SFDBannerClick;
    private final By relatedEpisodeVerify;
    private final By exploreClickLocator;
    private final By episodesListButton;
    private final By myListClick;
    private final By walletIconClick;
    private final By bulletImageDisplay;
    private final By searchIconHomePage;
    private final By searchTextView;
    private final By searchCancelButton;
    private final By profileIconHomePage;
    private final By profileTextView;
    private final By SFDBannerVerify;
    private final By backIconClickLocator;
    private final By closeSheet;
    private final By CloseAddButton;
    private final By subscriptionCancel;
    private final By blackAddClose;

    public HomeScreenPages(AppiumDriver driver) {
        super(driver);
        HomeNavClick = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Home\"]"), By.xpath("//XCUIElementTypeButton[@name=\"Home\"]"));
        SFDBannerDisplay = byLocator(driver, By.xpath("//android.widget.ImageView[@content-desc=\"App logo\"]"), By.xpath("//XCUIElementTypeApplication[@name=\"Bullet\"]" + "/XCUIElementTypeWindow[1]/XCUIElementTypeOther/XCUIElementTypeOther" + "/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther" + "/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther" + "/XCUIElementTypeOther/XCUIElementTypeCollectionView"));
        SFDBannerClick = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"WATCH NOW\"]"), By.xpath("//XCUIElementTypeWindow/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeCollectionView/XCUIElementTypeCell/XCUIElementTypeOther/XCUIElementTypeOther[3]/XCUIElementTypeOther/XCUIElementTypeCollectionView/XCUIElementTypeCell[1]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeImage[2]"));
        relatedEpisodeVerify = byLocator(driver, By.xpath("//android.view.View[@content-desc=\"Back\"]"), By.xpath("//XCUIElementTypeImage"));
        exploreClickLocator = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Explore\"]"), By.xpath("//XCUIElementTypeButton[@name=\"Explore\"]"));
        episodesListButton = byLocator(driver, By.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[8]"), null);
        myListClick = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"My List\"]"), By.xpath("//XCUIElementTypeButton[@name=\"My List\"]"));
        walletIconClick = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Wallet\"]"), By.xpath("//XCUIElementTypeButton[@name=\"Wallet\"]"));
        bulletImageDisplay = byLocator(driver, By.xpath("//android.widget.ImageView[@content-desc=\"App logo\"]"), By.xpath("//XCUIElementTypeImage[@name='logoutIcon']"));
        searchIconHomePage = byLocator(driver, By.xpath("//android.view.View[@content-desc=\"Search\"]"), By.xpath("//XCUIElementTypeButton[@name=\"ic nav search\"]"));
        searchTextView = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"SEARCH\"]"), By.xpath(" //XCUIElementTypeTextField[@value=\"Explory...\"]"));
        searchCancelButton = byLocator(driver, By.xpath("//android.view.View[@content-desc=\"Cancel\"]"), By.xpath("//XCUIElementTypeButton[@name=\"ic cross circle\"]"));
        profileIconHomePage = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Profile\"]"), By.xpath("//XCUIElementTypeImage[@name=\"profileIcon\"]"));
        profileTextView = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"PROFILE\"]"), By.xpath("//XCUIElementTypeApplication[@name=\"Bullet\"]/XCUIElementTypeWindow[1]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[1]"));
        SFDBannerVerify = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Episodes\"]"), By.xpath("//XCUIElementTypeButton[@name=\"Episodes\"]"));
        backIconClickLocator = byLocator(driver, By.xpath("//android.view.View[@content-desc=\"Back\"]"), By.xpath("//XCUIElementTypeButton[@name=\\\"ic nav back\\\"]"));
        closeSheet = byLocator(driver, By.xpath("//android.view.View[@content-desc=\"Close sheet\"]"), By.xpath("//XCUIElementTypeApplication[@name=\"Bullet\"]/XCUIElementTypeWindow[1]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[1]/XCUIElementTypeOther[2]/XCUIElementTypeCollectionView/XCUIElementTypeCell/XCUIElementTypeOther/XCUIElementTypeOther[3]/XCUIElementTypeOther/XCUIElementTypeCollectionView/XCUIElementTypeCell[3]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeImage[2]"));
        CloseAddButton = byLocator(driver, By.xpath("//android.widget.ImageView[@content-desc=\"Close\"]"), By.xpath("//XCUIElementTypeApplication[@name=\"Bullet\"]/XCUIElementTypeWindow[1]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeButton"));
        subscriptionCancel = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Explore Unlimited Shows\"]"), null);
        blackAddClose = byLocator(driver, By.xpath("//android.widget.ImageView[@content-desc=\"Close\"]"), null);
    }

    public void homeNavigatorClick() {
        Assert.assertTrue(driver.findElement(HomeNavClick).isDisplayed());
        click(HomeNavClick);
    }

    public boolean isHomeNavButtonVisible() { return isElementPresent(HomeNavClick); }
    public void CloseAddIfPresent() { clickIfPresent(CloseAddButton); }

    public void CloseSubscriptionRecommendation() {
        clickIfPresent(blackAddClose);
        clickIfPresent(subscriptionCancel);
    }

    public void screenSwipe() {
        Dimension size = driver.manage().window().getSize();
        int startX = size.width / 2;
        int startY = (int) (size.height * 0.8);
        int endY = (int) (size.height * 0.2);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.RIGHT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(1000), PointerInput.Origin.viewport(), endY, startX));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Arrays.asList(swipe));
    }

    public void bannerSwipe() {
        WebElement banner = driver.findElement(By.xpath("//Q0.s0/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View/android.view.View/android.view.View/android.view.View[1]"));
        int startX = banner.getRect().getX() + (int) (banner.getSize().width * 0.8);
        int endX = banner.getRect().getX() + (int) (banner.getSize().width * 0.2);
        int y = banner.getRect().getY() + banner.getSize().height / 2;

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, y));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(2000), PointerInput.Origin.viewport(), endX, y));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Arrays.asList(swipe));
    }

    public boolean isSFDBannerDisplay() { return isElementPresent(SFDBannerDisplay); }
    public boolean isSFDBannerClick() { return isElementPresent(SFDBannerClick); }
    public void SFDBannerClick() { click(SFDBannerClick); }
    public boolean isrelatedSeriesDisplayed() { return isElementPresent(relatedEpisodeVerify); }

    public void swipeHorizontal(int startXPercent, int endXPercent, int yPercent) {
        int screenWidth = driver.manage().window().getSize().width;
        int screenHeight = driver.manage().window().getSize().height;
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), screenWidth * startXPercent, screenHeight * yPercent));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), screenWidth * endXPercent, screenHeight * yPercent));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Arrays.asList(swipe));
    }

    public void scrollRailFrontAndBack() {
        for (int i = 0; i < 3; i++) { swipeHorizontal(1, 3, 1); }
        for (int i = 0; i < 3; i++) { swipeHorizontal(1, 3, 1); }
    }

    public void exploreClick() { click(exploreClickLocator); }
    public boolean isExploreScreenDisplayed() { return isElementPresent(episodesListButton); }
    public void myListClick() { click(myListClick); }
    public void walletIconClick() { click(walletIconClick); }
    public boolean isWalletIconClickDisplayed() { return isElementPresent(bulletImageDisplay); }
    public void searchButtonClick() { click(searchIconHomePage); }
    public boolean isSeachIconClickDisplayed() { return isElementPresent(searchTextView); }
    public void searchCancelButtonClick() { click(searchCancelButton); }
    public void profileIconClick() { click(profileIconHomePage); }
    public boolean IsProfileIconClickDisplayed() { return isElementPresent(profileTextView); }
    public boolean isShowDisplayedAfterClickOnSDFBanner() { return isElementPresent(SFDBannerVerify); }
    public void backIconClick() { click(backIconClickLocator); }
    public void closeSheet() { click(closeSheet); }
}
