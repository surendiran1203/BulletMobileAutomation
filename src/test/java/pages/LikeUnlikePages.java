package pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Map;

public class LikeUnlikePages extends BasePage {

    private final By likeButton;
    private final By shareButton;
    private final By shareButtonVerify;
    public LikeUnlikePages(AppiumDriver driver) {
        super(driver);
        likeButton = byLocator(driver, By.xpath("//android.view.View[@content-desc=\"Like\"]"), By.xpath("//XCUIElementTypeButton[@name=\"right_container_like_button\"]"));
        shareButton = byLocator(driver, By.xpath("//android.view.View[@content-desc=\"Content share\"]"), By.xpath("//XCUIElementTypeButton[@name=\"forward\"]"));
        shareButtonVerify = byLocator(driver, By.xpath("//android.view.View[@content-desc=\"Share To\"]"), By.xpath("//XCUIElementTypeCollectionView[@name=\"activityCollectionView\"]"));
    }

    public void tapIfElementNotVisibleClickElement(By locator) {
        try {
            WebElement element = driver.findElement(locator);
            if (element.isDisplayed()) {
                System.out.println("Element is visible. No need to tap.");
                click(locator);
            } else {
                System.out.println("Element not visible. Performing tap on screen...");
                tapOnScreen();
                click(locator);
                System.out.println("Clicked element");
            }
        } catch (NoSuchElementException e) {
            System.out.println("Element not found. Performing tap on screen...");
            tapOnScreen();
            click(locator);
        } catch (Exception e) {
            System.err.println("Error while checking element visibility: " + e.getMessage());
            tapOnScreen();
            click(locator);
        }
    }

    public void clickLikeButton() {
        tapIfElementNotVisibleClickElement(likeButton);
    }

    public boolean islikeButtonDisplayed() {
        return isElementDisplayed(likeButton);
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

    public void scrollDownAndClicksLikeButton(int times) {
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
        for (int i = 0; i < times; i++) {
            scrollDown();
            click(likeButton);
            shortWait.until(ExpectedConditions.elementToBeClickable(driver.findElement(likeButton)));
        }
    }

    public void shareButtonClick() {
        tapIfElementNotVisibleClickElement(shareButton);
    }

    public boolean shareButtonVerify() {
        return isElementDisplayed(shareButtonVerify);
    }
}
