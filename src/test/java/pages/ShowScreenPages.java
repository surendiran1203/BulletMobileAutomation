package pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.InteractsWithApps;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Map;

public class ShowScreenPages extends BasePage {

    private final By ExploreClick;
    private final By WatchlistClick;
    private final By ageRestrictionText;
    private final By languageLabels;
    private final By episodeView;
    private final By CloseAddButton;
    private final By startViewText;
    private final By watchListButton;
    private final By likeButton;
    private final By shareButton;
    private final By FirstTrailerCell;
    private final By CurrentTrailerCell;
    private final By UnderstoodButton;
    private final By muteUnmuteButtonClick;
    private final By startNavigation;
    private final By episodeNumber01;
    private final By episodesClick;
    private final By episodePopup;
    private final By isEpisodesDisplayed;
    private final By isBackButtonDisplayed;
    private final By HomeNavClick;
    public ShowScreenPages(AppiumDriver driver) {
        super(driver);
        ExploreClick = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Explore\"]"), By.xpath("//XCUIElementTypeButton[@name=\"Explore\"]"));
        WatchlistClick = byLocator(driver, By.xpath("//android.view.View[@content-desc=\"Add To Watchlist\"]"), null);
        ageRestrictionText = byLocator(driver, By.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]"), By.xpath("**/XCUIElementTypeStaticText[`name CONTAINS 'RATED'`]"));
        languageLabels = byLocator(driver, By.xpath("//android.widget.TextView"), null);
        episodeView = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Episodes\"]"), By.xpath("//XCUIElementTypeButton[@name=\"Episodes\"]"));
        CloseAddButton = byLocator(driver, By.xpath("//android.widget.ImageView[@content-desc=\"Close\"]"), null);
        startViewText = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"START\"]"), By.xpath("//XCUIElementTypeButton[@name=\"play\"]"));
        watchListButton = byLocator(driver, By.xpath("//android.view.View[@content-desc=\"Add to watchlist\"]"), By.xpath("//XCUIElementTypeButton[@name=\"ic add to playlist\"]"));
        likeButton = byLocator(driver, By.xpath("//android.view.View[@content-desc=\"Like\"]"), By.xpath("//XCUIElementTypeButton[@name=\"right_container_like_button\"]"));
        shareButton = byLocator(driver, By.xpath("//android.view.View[@content-desc=\"Content share\"]"), By.xpath("//XCUIElementTypeButton[@name=\"forward\"]"));
        FirstTrailerCell = byLocator(driver, By.xpath("//android.widget.FrameLayout[@resource-id=\"com.bulletshorts:id/exo_subtitles\"]/android.view.View"), By.xpath("//XCUIElementTypeCell/XCUIElementTypeOther/XCUIElementTypeOther"));
        CurrentTrailerCell = byLocator(driver, By.xpath("//android.widget.FrameLayout[@resource-id=\"com.bulletshorts:id/exo_subtitles\"]/android.view.View"), By.xpath("//XCUIElementTypeCell/XCUIElementTypeOther/XCUIElementTypeOther"));
        UnderstoodButton = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Understood\"]"), null);
        muteUnmuteButtonClick = byLocator(driver, By.xpath("//android.view.View[@content-desc=\"Mute/Unmute player\"]"), By.xpath("//XCUIElementTypeButton[@name=\"ic audio full\"]"));
        startNavigation = byLocator(driver, By.xpath("//android.view.View[@content-desc=\"Pause\"]"), By.xpath("//XCUIElementTypeButton[@name=\"short_drama_player_uiview_uibutton_playbutton\"]"));
        episodeNumber01 = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"E1\"]"), null);
        episodesClick = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Episodes\"]"), By.xpath("//XCUIElementTypeButton[@name=\"Episodes\"]"));
        episodePopup = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Episodes\"]"), By.xpath("//XCUIElementTypeWindow/XCUIElementTypeOther[2]/XCUIElementTypeOther/XCUIElementTypeOther[2]"));
        isEpisodesDisplayed = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"1 – 10\"]"), null);
        isBackButtonDisplayed = byLocator(driver, By.xpath("//Q0.s0/android.view.View/android.view.View/android.view.View/android.view.View[2]"), By.xpath("//XCUIElementTypeButton[@name=\"ic nav back\"]"));
        HomeNavClick = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Home\"]"), By.xpath("//XCUIElementTypeButton[@name=\"Home\"]"));
    }

    public void exploreIconSelect() {
        click(ExploreClick);
    }

    public void addToWatchlistClick() {
        click(WatchlistClick);
    }

    public boolean isExpisodeAndStartButtonDisplayed() {
        return isElementPresent(episodeView) && isElementPresent(startViewText);
    }

    public void CloseAddIfPresent() {
        clickIfPresent(CloseAddButton);
    }

    public boolean isWatchlistButtonDisplayed() {
        return isElementDisplayed(watchListButton);
    }

    public boolean isLikeButtonDisplayed() {
        return isElementDisplayed(likeButton);
    }

    public boolean isShareButtonDisplayed() {
        return isElementDisplayed(shareButton);
    }

    public boolean waitForTrailerAutoScroll(int maxWaitInSeconds) {
        WebElement firstTrailer = driver.findElement(FirstTrailerCell);
        String firstId = ((RemoteWebElement) firstTrailer).getId();
        System.out.println("Initial Trailer elementId: " + firstId);

        WebDriverWait scrollWait = new WebDriverWait(driver, Duration.ofSeconds(maxWaitInSeconds));
        clickIfPresent(UnderstoodButton);

        try {
            boolean scrolled = scrollWait.until(d -> {
                WebElement currentTrailer = driver.findElement(CurrentTrailerCell);
                String currentId = ((RemoteWebElement) currentTrailer).getId();
                return !currentId.equals(firstId);
            });

            WebElement newTrailer = driver.findElement(CurrentTrailerCell);
            String newId = ((RemoteWebElement) newTrailer).getId();
            System.out.println("Trailer auto-scrolled to new elementId: " + newId);
            return scrolled;

        } catch (TimeoutException e) {
            System.out.println("No auto-scroll detected within " + maxWaitInSeconds + "s");
            return false;
        }
    }

    public void startButtonClick() {
        click(startViewText);
    }

    public boolean muteUnmuteClick() {
        return isElementPresent(muteUnmuteButtonClick);
    }

    public void muteButtonClick() {
        click(muteUnmuteButtonClick);
    }

    public void increaseVolume(int times) throws InterruptedException {
        for (int i = 0; i < times; i++) {
            try {
                Runtime.getRuntime().exec("adb shell input keyevent 24");
            } catch (Exception e) {
                throw new RuntimeException("Failed to press volume up: " + e.getMessage());
            }
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
        }
    }

    public void decreaseVolume(int times) throws InterruptedException {
        for (int i = 0; i < times; i++) {
            try {
                Runtime.getRuntime().exec("adb shell input keyevent 25");
            } catch (Exception e) {
                throw new RuntimeException("Failed to press volume down: " + e.getMessage());
            }
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
        }
    }

    public boolean isStartPageNavigationDisplayed() {
        return isElementDisplayed(startNavigation);
    }

    public boolean isEpisodeOnePlayingFromStaticText() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(10));

            List<WebElement> staticTexts = shortWait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
                    By.xpath("//android.widget.TextView")
            ));

            for (WebElement textElement : staticTexts) {
                String textValue = textElement.getText();
                if (textValue != null && (textValue.contains("S1") || textValue.contains("E1"))) {
                    System.out.println("Found matching static text: " + textValue);
                    return true;
                }
            }

            System.out.println("No static text found containing 'S1' or 'E1'.");
            return false;
        } catch (Exception e) {
            System.out.println("Exception while verifying episode text: " + e.getMessage());
            return false;
        }
    }

    public void understandClick() {
        clickIfPresent(UnderstoodButton);
    }

    public void clickOnEpisode() {
        click(episodesClick);
    }

    public boolean episodePopupVisible() {
        return isElementDisplayed(episodePopup);
    }

    public boolean episodesAreVisible() {
        return isElementDisplayed(isEpisodesDisplayed);
    }

    public void clickFirstEpisode() {
        click(isEpisodesDisplayed);
    }

    public void runAppInBackgroundFor5Secs() {
        ((InteractsWithApps) driver).runAppInBackground(Duration.ofSeconds(5));
    }

    public boolean isAppCameToForeground() {
        return isElementPresent(episodeView) && isElementPresent(startViewText);
    }

    public void ScrollDownNTimes(int times) {
        for (int i = 0; i < times; i++) {
            scrollDown();
        }
    }

    public void ScrollUpNTimes(int times) {
        for (int i = 0; i < times; i++) {
            scrollUp();
        }
    }

    public void scrollDown() {
        if (!(driver instanceof AndroidDriver)) {
            throw new UnsupportedOperationException("scrollDown() is only supported on Android");
        }

        Dimension size = driver.manage().window().getSize();
        int safeTop = (int) (size.height * 0.15);
        int safeHeight = (int) (size.height * 0.7);

        driver.executeScript("mobile: swipeGesture", Map.of(
                "left", 0,
                "top", safeTop,
                "width", size.width,
                "height", safeHeight,
                "direction", "up",
                "percent", 0.45
        ));
        try {
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void scrollUp() {
        if (!(driver instanceof AndroidDriver)) {
            throw new UnsupportedOperationException("scrollUp() is only supported on Android");
        }

        Dimension size = driver.manage().window().getSize();
        int safeTop = (int) (size.height * 0.15);
        int safeHeight = (int) (size.height * 0.7);

        driver.executeScript("mobile: swipeGesture", Map.of(
                "left", 0,
                "top", safeTop,
                "width", size.width,
                "height", safeHeight,
                "direction", "down",
                "percent", 0.45
        ));
        try {
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean isBackButtonPresent() {
        return isElementPresent(isBackButtonDisplayed);
    }

    public void homeNavigation() {
        click(HomeNavClick);
    }
}
