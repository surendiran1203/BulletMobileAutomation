package pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public class EpisodeAccessPages extends BasePage {

    private final By unlockVideoPopup;
    private final By refillWalletButton;
    private final By watchAdButton;
    private final By lockedEpisodeClick;
    private final By refillCoinScreenPopup;
    private final By firstPaymentSelect;
    private final By paymentGateway;
    private final By buyCoinsButton;
    private final By bulletIcon;
    private final By selectPaymentContrast;
    private final By testCardAlwaysApproveLocator;
    private final By isEpisodeUnlocked;
    private final By testCardAlwaysDeclineLocator;
    private final By paymentDeclineErrorLocator;
    private final By gotItButtonClick;
    private final By pauseButton;
    private final By adMuteorUnmute;
    private final By playButton;
    public EpisodeAccessPages(AppiumDriver driver) {
        super(driver);
        unlockVideoPopup = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Low Balance\"]"), null);
        refillWalletButton = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Refill wallet and unlock\"]"), null);
        watchAdButton = byLocator(driver, By.xpath("//android.widget.TextView[contains(@text, 'WATCH AD TO UNLOCK EPISODES')]"), null);
        lockedEpisodeClick = byLocator(driver, By.xpath("//android.widget.FrameLayout//android.view.View[@content-desc=\"Locked\"]"), null);
        refillCoinScreenPopup = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"REFILL WALLET & WATCH\"]"), null);
        firstPaymentSelect = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"150\"]"), null);
        paymentGateway = byLocator(driver, By.xpath("(//android.widget.LinearLayout[@resource-id=\"com.android.vending:id/0_resource_name_obfuscated\"])[4]/android.widget.LinearLayout[1]"), null);
        buyCoinsButton = byLocator(driver, By.xpath("//android.view.ViewGroup[@resource-id=\"com.android.vending:id/button_group\"]"), null);
        bulletIcon = byLocator(driver, By.xpath("//android.widget.ImageView[@content-desc=\"Bullet watermark\"]"), By.xpath("//XCUIElementTypeButton[@name=\\\"ic bullet logo full\\\"]"));
        selectPaymentContrast = byLocator(driver, By.xpath("(//android.widget.LinearLayout[@resource-id=\"com.android.vending:id/0_resource_name_obfuscated\"])[10]/android.widget.ImageView"), null);
        testCardAlwaysApproveLocator = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Test card, always approves\"]"), By.xpath("(//XCUIElementTypeStaticText[@name=\\\"Episode Unlocked\\\"])"));
        isEpisodeUnlocked = byLocator(driver, By.xpath("(//android.widget.TextView[@text=\"Episode Unlocked\"])[1]"), null);
        testCardAlwaysDeclineLocator = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Test card, always declines\"]"), null);
        paymentDeclineErrorLocator = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Error\"]"), null);
        gotItButtonClick = byLocator(driver, By.xpath("//android.view.ViewGroup[@resource-id=\"com.android.vending:id/button_group\"]"), null);
        pauseButton = byLocator(driver, By.xpath("//android.view.View[@content-desc=\"Play\"]"), By.xpath("//XCUIElementTypeButton[@name=\\\"short_drama_player_uiview_uibutton_playbutton\\\"]"));
        adMuteorUnmute = byLocator(driver, By.xpath("//android.view.View[@content-desc=\"Mute/Unmute Ad\"]"), By.xpath("//XCUIElementTypeButton[@name=\"Close Advertisement\"]"));
        playButton = byLocator(driver, By.xpath("//android.view.View[@content-desc=\"Pause\"]"), By.xpath("//XCUIElementTypeButton[@name=\"short_drama_player_uiview_uibutton_playbutton\"]"));
    }

    public boolean isUnlockVideoPopupDisplayed() {
        return isElementDisplayed(unlockVideoPopup);
    }

    public boolean isRefillWalletUnlockButtonDisplayed() {
        return isElementDisplayed(refillWalletButton);
    }

    public boolean isWatchAddButtonDisplayed() {
        return isElementDisplayed(watchAdButton);
    }

    public void lockedEpisode() {
        String tab1XPath = "//android.widget.TextView[@text=\"1 – 10\"]";
        String tab2XPath = "//android.widget.TextView[@text=\"11 – 20\"]";
        String lockXPath = "//android.widget.FrameLayout//android.view.View[@content-desc=\"Locked\"]";

        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));

        driver.findElement(By.xpath(tab1XPath)).click();

        List<WebElement> locksTab1 = driver.findElements(By.xpath(lockXPath));
        if (!locksTab1.isEmpty()) {
            shortWait.until(ExpectedConditions.elementToBeClickable(By.xpath(lockXPath))).click();
            System.out.println("Clicked lock in Tab 1");
        } else {
            driver.findElement(By.xpath(tab2XPath)).click();
            System.out.println("Switched to Tab 2");

            List<WebElement> locksTab2 = driver.findElements(By.xpath(lockXPath));
            if (!locksTab2.isEmpty()) {
                shortWait.until(ExpectedConditions.elementToBeClickable(By.xpath(lockXPath))).click();
                System.out.println("Clicked lock in Tab 2");
            } else {
                System.out.println("No lock found in either tab");
            }
        }
    }

    public void clickRefillWallet() {
        click(refillWalletButton);
    }

    public boolean isRefillCoinScreenDisplayed() {
        return isElementDisplayed(refillCoinScreenPopup);
    }

    public void clickOnCoins() {
        click(firstPaymentSelect);
    }

    public boolean isPaymentGatewayDisplayed() {
        return isElementDisplayed(paymentGateway);
    }

    public void buyCoinsButton() {
        click(buyCoinsButton);
    }

    public void clickOnBulletIcon() {
        click(bulletIcon);
    }

    public void paymentTestCardSelect() {
        click(selectPaymentContrast);
    }

    public void testCardAlwaysApprove() {
        click(testCardAlwaysApproveLocator);
    }

    public void coinsTransactionShouldBeDeductedForEpisodeUnlocked() {
        boolean episodeUnlocked = isElementDisplayed(isEpisodeUnlocked);
        if (episodeUnlocked) {
            System.out.println("Coin is deducted for unlocked episode with purchased package");
        } else {
            System.out.println("Coin is NOT deducted - either episode locked or package not purchased");
        }
    }

    public void testCardAlwaysDecline() {
        click(testCardAlwaysDeclineLocator);
    }

    public boolean paymentDeclineError() {
        return isElementDisplayed(paymentDeclineErrorLocator);
    }

    public void paymentFailedErrorGotItButtonClick() {
        click(gotItButtonClick);
    }

    public void tapOutsidePopup() throws InterruptedException {
        Dimension size = driver.manage().window().getSize();
        int x = size.width / 2;
        int y = (int) (size.height * 0.10);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence tap = new Sequence(finger, 1);
        tap.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), x, y));
        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Arrays.asList(tap));
        System.out.println("Tapped outside popup to close it.");
        Thread.sleep(5000);
    }

    public void selectTestCard(String status) {
        if (status.equalsIgnoreCase("Success")) {
            By successButton = By.xpath("//android.widget.TextView[@text='Test card, always approves']");
            try {
                driver.findElement(successButton).click();
            } catch (StaleElementReferenceException e) {
                driver.findElement(successButton).click();
            }
        } else if (status.equalsIgnoreCase("Decline")) {
            By declineButton = By.xpath("//android.widget.TextView[@text='Test card, always declines']");
            try {
                driver.findElement(declineButton).click();
            } catch (StaleElementReferenceException e) {
                driver.findElement(declineButton).click();
            }
        }
    }

    public boolean isPauseButtonVisible() throws InterruptedException {
        tapOutsidePopup();
        return isElementDisplayed(pauseButton);
    }

    public void clickOnWatchAdButton() {
        click(watchAdButton);
    }

    public boolean isAdDisplayed() {
        return isElementDisplayed(adMuteorUnmute);
    }

    public boolean isPlayButtonVisible() throws InterruptedException {
        tapIfElementNotVisibleClickElement(playButton);
        return false;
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
}
