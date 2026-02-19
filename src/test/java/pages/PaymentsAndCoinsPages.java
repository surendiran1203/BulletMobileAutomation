package pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Collections;

public class PaymentsAndCoinsPages extends BasePage {

    private final By completeTasksAndEarnCoins;
    private final By coinsPresent;
    private final By coinsTransaction;
    private final By coinsPresent1;
    private final By coinsPresent2;
    private final By coinsPresent3;
    private final By coinsPresent4;
    private final By coinsPresent5;
    private final By coinsPresent6;
    private final By coinsPresent7;
    private final By coinsPresent8;
    private final By coinsPresent9;
    private final By coinsPresent10;
    private final By coinVerification;
    public PaymentsAndCoinsPages(AppiumDriver driver) {
        super(driver);
        completeTasksAndEarnCoins = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Complete tasks and earn coins\"]"), By.xpath("//XCUIElementTypeStaticText[@name=\"Complete tasks and earn coins\"]"));
        coinsPresent = byLocator(driver, By.xpath("(//android.view.View[@content-desc=\"Bullet coin image\"])[1]"), null);
        coinsTransaction = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Your coin transactions\"]"), By.xpath("//XCUIElementTypeStaticText[@name=\"Your coin transactions\"]"));
        coinsPresent1 = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"150\"]"), null);
        coinsPresent2 = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"300\"]"), null);
        coinsPresent3 = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"389\"]"), null);
        coinsPresent4 = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"600 + 60\"]"), null);
        coinsPresent5 = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"750 + 113\"]"), null);
        coinsPresent6 = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"1060 + 265\"]"), null);
        coinsPresent7 = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"1515 + 530\"]"), null);
        coinsPresent8 = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"2999 + 1500\"]"), null);
        coinsPresent9 = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"5999 + 3600\"]"), null);
        coinsPresent10 = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"8888 + 6666\"]"), null);
        coinVerification = byLocator(driver, By.xpath("//android.widget.TextView[contains(@text,'Coins')]"), null);
    }

    public boolean isCompleteTasksAndEarnCoinsDisplayed() {
        return isElementDisplayed(completeTasksAndEarnCoins);
    }

    public boolean isCoinsPresentDisplayed() {
        return isElementDisplayed(coinsPresent);
    }

    public boolean isCoinTransactionDisplayed() {
        return isElementDisplayed(coinsTransaction);
    }

    public boolean isCoins1Displayed() { return isElementDisplayed(coinsPresent1); }
    public boolean isCoins2Displayed() { return isElementDisplayed(coinsPresent2); }
    public boolean isCoins3Displayed() { return isElementDisplayed(coinsPresent3); }
    public boolean isCoins4Displayed() { return isElementDisplayed(coinsPresent4); }
    public void click600Coins() { click(coinsPresent4); }
    public boolean isCoins5Displayed() { return isElementDisplayed(coinsPresent5); }
    public void click750Coins() { click(coinsPresent5); }
    public boolean isCoin6Displayed() { return isElementDisplayed(coinsPresent6); }
    public void click1060Coins() { click(coinsPresent6); }
    public boolean isCoin7Displayed() { return isElementDisplayed(coinsPresent7); }
    public void click1515Coins() { click(coinsPresent7); }
    public boolean isCoin8Displayed() { return isElementDisplayed(coinsPresent8); }
    public void click2999Coins() { click(coinsPresent8); }
    public boolean isCoin9Displayed() { return isElementDisplayed(coinsPresent9); }
    public void click5999Coins() { click(coinsPresent9); }

    public boolean isCoin10Displayed() {
        scrollDown(driver);
        return isElementDisplayed(coinsPresent10);
    }

    public void click8888Coins() {
        scrollDown(driver);
        click(coinsPresent10);
    }

    public void scrollDown(AppiumDriver driver) {
        Dimension size = driver.manage().window().getSize();
        int startX = size.width / 2;
        int startY = (int) (size.height * 0.8);
        int endY = (int) (size.height * 0.3);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), startX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Collections.singletonList(swipe));
    }

    public boolean isCorrectPackageDisplayed() {
        return isElementDisplayed(coinVerification);
    }

    public void click300Coins() { click(coinsPresent2); }
    public void click389Coins() { click(coinsPresent3); }
}
