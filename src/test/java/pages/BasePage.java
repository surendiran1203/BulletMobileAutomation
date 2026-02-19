package pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.*;

public class BasePage {
    protected AppiumDriver driver;
    protected WebDriverWait wait;

    public BasePage(AppiumDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(35));
    }

    // ── Platform detection ──────────────────────────────────────────────
    protected boolean isIOS() {
        try {
            String platform = String.valueOf(driver.getCapabilities().getCapability("platformName"));
            return platform.equalsIgnoreCase("iOS");
        } catch (Exception e) {
            return false;
        }
    }

    protected boolean isAndroid() {
        return !isIOS();
    }

    /**
     * Returns the correct By locator based on the current platform.
     * Static so it can be called in constructors after super(driver).
     * If one platform locator is null, the other is used as fallback.
     */
    protected static By byLocator(AppiumDriver driver, By android, By ios) {
        String platform = String.valueOf(driver.getCapabilities().getCapability("platformName"));
        if (platform.equalsIgnoreCase("iOS")) {
            return ios != null ? ios : android;
        }
        return android != null ? android : ios;
    }

    // ── Element interaction helpers ─────────────────────────────────────

    public WebElement findElement(By locator) {
        return driver.findElement(locator);
    }

    public List<WebElement> findElements(By locator) {
        return driver.findElements(locator);
    }

    public void waitForVisibility(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public void waitForStaleness(WebElement element) {
        wait.until(ExpectedConditions.stalenessOf(element));
    }

    public void waitForVisibility(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public boolean elementExistOrNot(By locator) {
        try {
            return driver.findElements(locator).size() > 0;
        } catch (Exception err) {
            return false;
        }
    }

    public void clear(By locator) {
        WebElement ele = driver.findElement(locator);
        waitForVisibility(ele);
        ele.clear();
    }

    public void clear(WebElement element) {
        waitForVisibility(element);
        element.clear();
    }

    public void sendKeys(By locator, String txt) {
        waitForVisibility(locator);
        WebElement ele = driver.findElement(locator);
        ele.clear();
        ele.sendKeys(txt);
    }

    public void sendKeys(WebElement element, String txt) {
        waitForVisibility(element);
        clear(element);
        element.sendKeys(txt);
    }

    public void click(By locator) {
        waitForVisibility(locator);
        driver.findElement(locator).click();
    }

    public void click(WebElement element) {
        waitForVisibility(element);
        element.click();
    }

    public String getText(By locator) {
        waitForVisibility(locator);
        return driver.findElement(locator).getText();
    }

    public String getText(WebElement element) {
        waitForVisibility(element);
        return element.getText();
    }

    public String getAttribute(By locator, String attribute) {
        waitForVisibility(locator);
        return driver.findElement(locator).getAttribute(attribute);
    }

    public String getAttribute(WebElement element, String attribute) {
        waitForVisibility(element);
        return element.getAttribute(attribute);
    }

    // ── Swipe helpers (W3C Actions – works on local & remote) ───────────

    public void swipeScreenUp() {
        Dimension dims = driver.manage().window().getSize();
        int centerX = dims.width / 2;
        int startY = dims.height / 2;
        int endY = startY - 100;

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), centerX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(200), PointerInput.Origin.viewport(), centerX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Collections.singletonList(swipe));
    }

    public void swipeScreen(Direction dir) {
        final int PRESS_TIME = 200;
        final int ANIMATION_TIME = 200;
        int edgeBorder = 10;
        Dimension dims = driver.manage().window().getSize();
        int startX = dims.width / 2;
        int startY = dims.height / 2;
        int endX, endY;

        switch (dir) {
            case DOWN:
                endX = startX;
                endY = dims.height - edgeBorder;
                break;
            case UP:
                endX = startX;
                endY = edgeBorder;
                break;
            case LEFT:
                endX = edgeBorder;
                endY = startY;
                break;
            case RIGHT:
                endX = dims.width - edgeBorder;
                endY = startY;
                break;
            default:
                throw new IllegalArgumentException("swipeScreen(): dir: '" + dir + "' NOT supported");
        }

        try {
            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence swipe = new Sequence(finger, 1);
            swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
            swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            swipe.addAction(finger.createPointerMove(Duration.ofMillis(PRESS_TIME), PointerInput.Origin.viewport(), endX, endY));
            swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            driver.perform(Collections.singletonList(swipe));
        } catch (Exception e) {
            System.err.println("swipeScreen(): FAILED\n" + e.getMessage());
            return;
        }

        try {
            Thread.sleep(ANIMATION_TIME);
        } catch (InterruptedException ignored) {
        }
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    public void clickOnDeviceBackButton() {
        driver.navigate().back();
    }

    public void verifyElementWithText(By locator) {
        Assert.assertTrue(driver.findElement(locator).isDisplayed());
    }

    public boolean isElementDisplayed(By locator) {
        try {
            waitForVisibility(locator);
        } catch (TimeoutException | NoSuchElementException exception) {
            return false;
        }
        return true;
    }

    public boolean isElementDisplayed(WebElement element) {
        try {
            waitForVisibility(element);
        } catch (TimeoutException | NoSuchElementException exception) {
            return false;
        }
        return true;
    }

    public void switchToContext(String contextName) {
        // driver.context(contextName);
    }

    public String generateDate(String dateFormat, int dateDiff) {
        Date dt = new Date();
        Calendar c = Calendar.getInstance();
        c.setTime(dt);
        c.add(Calendar.DATE, dateDiff);
        dt = c.getTime();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(dateFormat);
        return simpleDateFormat.format(dt);
    }

    public String generateTimeInUtc(String timeFormat, int timeDiff) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(timeFormat);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.MINUTE, timeDiff);
        return simpleDateFormat.format(cal.getTime());
    }

    public boolean isElementPresentWithText(String elementText) {
        if (isAndroid()) {
            return isElementDisplayed(By.xpath("//*[contains(@text,'" + elementText + "')]"));
        } else {
            return isElementDisplayed(By.xpath("//*[contains(@label,'" + elementText + "')]"));
        }
    }

    public void enterTextOnElement(By locator, String value) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.click();
        element.clear();
        element.sendKeys(value);
    }

    public void enterTextOnElement(WebElement element, String value) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.sendKeys(value);
    }

    public boolean isElementPresent(By locator) {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(20));
            return shortWait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isElementPresent(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // ── Shared tap-on-screen helper ─────────────────────────────────────

    protected void tapOnScreen() {
        try {
            Dimension size = driver.manage().window().getSize();
            int x = size.width / 2;
            int y = (int) (size.height * 0.45);

            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger1");
            Sequence tap = new Sequence(finger, 1);
            tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y));
            tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            tap.addAction(new Pause(finger, Duration.ofMillis(100)));
            tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            driver.perform(Collections.singletonList(tap));
            System.out.println("Tapped on screen at (" + x + "," + y + ") to reveal controls.");
        } catch (Exception e) {
            System.err.println("Failed to tap on screen: " + e.getMessage());
        }
    }

    protected void clickIfPresent(By locator) {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(2));
            WebElement el = shortWait.until(ExpectedConditions.elementToBeClickable(locator));
            el.click();
            System.out.println("clickIfPresent: clicked");
        } catch (Exception e) {
            System.out.println("clickIfPresent: not found, skipping");
        }
    }
}
