package pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LoginPage extends BasePage {

    private final By arrowTick;
    private final By mobileNum;
    private final By nextArrow;
    private final By otpAllowButton;
    private final By HindiSelect;
    private final By KannadaSelect;
    private final By TamilSelect;
    private final By TeluguSelect;
    private final By MalayalamSelect;
    private final By MarathiSelect;
    private final By BengaliSelect;
    private final By EnglishSelect;
    private final By addPreferenceButton;
    private final By emailIcon;
    private final By OtpField;
    private final By googleIcon;
    private final By googleAccountSelect;
    private final By resendButton;
    private final By otpTextValidation;
    private final By emailTextField;
    private final By orText;
    private final By termsConditions;
    private final By termsOfUse;
    private final By signInBonusBanner;
    private final By backArrowClick;
    private final By otpField;
    public LoginPage(AppiumDriver driver) {
        super(driver);
        arrowTick = byLocator(driver, By.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View/android.view.View[3]/android.view.View"), null);
        mobileNum = byLocator(driver, By.xpath("//android.widget.EditText"), By.xpath("//XCUIElementTypeTextField[@value=\"Enter phone number\"]"));
        nextArrow = byLocator(driver, By.xpath("//android.view.View[@content-desc=\"Submit phone number\"]"), By.xpath("//XCUIElementTypeApplication[@name='Bullet']/XCUIElementTypeWindow[1]/XCUIElementTypeOther[2]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeButton"));
        otpAllowButton = byLocator(driver, By.xpath("//android.widget.Button[@resource-id=\"com.google.android.gms:id/positive_button\"]"), null);
        HindiSelect = byLocator(driver, By.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View/android.view.View[3]/android.view.View[1]/android.view.View"), null);
        KannadaSelect = byLocator(driver, By.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View/android.view.View[3]/android.view.View[2]/android.view.View"), null);
        TamilSelect = byLocator(driver, By.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View/android.view.View[3]/android.view.View[3]/android.view.View"), null);
        TeluguSelect = byLocator(driver, By.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View/android.view.View[3]/android.view.View[4]/android.view.View"), null);
        MalayalamSelect = byLocator(driver, By.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View/android.view.View[3]/android.view.View[5]/android.view.View"), null);
        MarathiSelect = byLocator(driver, By.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View/android.view.View[3]/android.view.View[6]/android.view.View"), null);
        BengaliSelect = byLocator(driver, By.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View/android.view.View[3]/android.view.View[7]/android.view.View"), null);
        EnglishSelect = byLocator(driver, By.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View/android.view.View[3]/android.view.View[8]/android.view.View"), null);
        addPreferenceButton = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Tap to add preferences\"]"), null);
        emailIcon = byLocator(driver, By.xpath("//android.view.View[@content-desc=\"Switch to Email\"]"), By.xpath("//XCUIElementTypeWindow/XCUIElementTypeOther[2]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[3]/XCUIElementTypeButton[1]"));
        OtpField = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Enter OTP\"]"), By.xpath("(//XCUIElementTypeTextField[contains(@value,'Enter OTP')])[1]"));
        googleIcon = byLocator(driver, By.xpath("//android.view.View[@content-desc=\"Signin with google\"]"), By.xpath("//XCUIElementTypeApplication[@name=\"Bullet\"]/XCUIElementTypeWindow[1]/XCUIElementTypeOther[2]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[3]/XCUIElementTypeButton[2]"));
        googleAccountSelect = byLocator(driver, By.xpath("(//android.widget.LinearLayout[@resource-id=\"com.google.android.gms:id/container\"])[1]/android.widget.LinearLayout"), By.xpath("//XCUIElementTypeLink[contains(@name, 'gmail.com')]"));
        resendButton = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"RESEND\"]"), By.xpath("//XCUIElementTypeButton[@name=\"Resend\"]"));
        otpTextValidation = byLocator(driver, By.xpath("//android.widget.Toast[@text=\"Either OTP is not valid or has expired\"]"), null);
        emailTextField = byLocator(driver, By.xpath("//android.widget.EditText"), null);
        orText = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"or\"]"), null);
        termsConditions = byLocator(driver, By.xpath("//android.widget.TextView[contains(@text,'Terms of Use & Privacy Policy')]"), null);
        termsOfUse = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Terms of Use\"]"), null);
        signInBonusBanner = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"30 when you sign up!\"]"), null);
        backArrowClick = byLocator(driver, By.xpath("//android.view.View[@content-desc=\"Back\"]"), null);
        otpField = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Enter OTP\"]"), null);
    }

    public void clickarrowTick() throws InterruptedException {
        click(arrowTick);
        click(arrowTick);
    }

    public void enterMobileNum(String mobileNumber) {
        enterTextOnElement(mobileNum, mobileNumber);
    }

    public void enterTextInMail(String mail) {
        enterTextOnElement(emailTextField, mail);
    }

    public boolean isMobileNumberDisplayed() {
        return isElementPresent(mobileNum);
    }

    public void clickNextArrow() {
        click(nextArrow);
    }

    public void clickOTP() {
        click(otpAllowButton);
    }

    public void selectLanguagePreference() {
        click(HindiSelect);
        click(KannadaSelect);
        click(TamilSelect);
        click(TeluguSelect);
        click(MalayalamSelect);
        click(MarathiSelect);
        click(BengaliSelect);
        click(EnglishSelect);
    }

    public void languageAddButton() {
        click(addPreferenceButton);
    }

    public boolean isLanguageAddButtonDisplayed() {
        return isElementPresent(addPreferenceButton);
    }

    public void emailIconClick() {
        click(emailIcon);
    }

    public boolean OTPFieldVisible() {
        return isElementPresent(OtpField);
    }

    public void OTPCLick() {
        click(otpField);
    }

    public void otpEntry() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(otpField));
            wait.until(ExpectedConditions.elementToBeClickable(otpField));
            driver.findElement(otpField).click();


            AndroidDriver androidDriver = (AndroidDriver) this.driver;
            androidDriver.pressKey(new KeyEvent(AndroidKey.DIGIT_9));
            androidDriver.pressKey(new KeyEvent(AndroidKey.DIGIT_8));
            androidDriver.pressKey(new KeyEvent(AndroidKey.DIGIT_7));
            androidDriver.pressKey(new KeyEvent(AndroidKey.DIGIT_3));
        } catch (Exception e) {
            throw new RuntimeException("Failed to enter OTP: " + e.getMessage(), e);
        }
    }

    public boolean isOTPfieldisDisplayed() {
        return isElementPresent(OtpField);
    }

    public void googleIconClick() {
        click(googleIcon);
    }

    public void googleAccountSelection() {
        click(googleAccountSelect);
    }

    public boolean isGoogleAccountSelectisDisplayed() {
        return isElementPresent(googleAccountSelect);
    }

    public void resendButtonClick() throws InterruptedException {
        Thread.sleep(65000);
        click(resendButton);
    }

    public void wrongOtpEntry() {
        waitForVisibility(otpField);
        click(otpField);

        AndroidDriver androidDriver = (AndroidDriver) this.driver;
        androidDriver.pressKey(new KeyEvent(AndroidKey.DIGIT_0));
        androidDriver.pressKey(new KeyEvent(AndroidKey.DIGIT_5));
        androidDriver.pressKey(new KeyEvent(AndroidKey.DIGIT_6));
        androidDriver.pressKey(new KeyEvent(AndroidKey.DIGIT_1));

        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement toast = shortWait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//android.widget.Toast[@text='Either OTP is not valid or has expired']")
                )
        );
        String message = toast.getText();
        System.out.println("Error message is : " + message);
    }

    public void mobileNumberValidation() {
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement toast = shortWait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//android.widget.Toast[@text='Please provide valid mobile number']")
                )
        );
        String message = toast.getText();
        System.out.println("Error message is : " + message);
        driver.quit();
    }

    public void otpResentSuccessfullyMessageReader() {
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement toast = shortWait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//android.widget.Toast[@text='OTP resent successfully']")
                )
        );
        String message = toast.getText();
        System.out.println("Error message is : " + message);
        driver.quit();
    }

    public void emailTextField(String EmailField) {
        click(emailTextField);

        AndroidDriver androidDriver = (AndroidDriver) this.driver;
        androidDriver.pressKey(new KeyEvent(AndroidKey.S));
        androidDriver.pressKey(new KeyEvent(AndroidKey.U));
        androidDriver.pressKey(new KeyEvent(AndroidKey.R));
        androidDriver.pressKey(new KeyEvent(AndroidKey.E));
        androidDriver.pressKey(new KeyEvent(AndroidKey.N));
        androidDriver.pressKey(new KeyEvent(AndroidKey.D));
        androidDriver.pressKey(new KeyEvent(AndroidKey.I));
        androidDriver.pressKey(new KeyEvent(AndroidKey.R));
        androidDriver.pressKey(new KeyEvent(AndroidKey.A));
        androidDriver.pressKey(new KeyEvent(AndroidKey.N));
        androidDriver.pressKey(new KeyEvent(AndroidKey.PERIOD));
        androidDriver.pressKey(new KeyEvent(AndroidKey.N));
        androidDriver.pressKey(new KeyEvent(AndroidKey.AT));
        androidDriver.pressKey(new KeyEvent(AndroidKey.M));
        androidDriver.pressKey(new KeyEvent(AndroidKey.O));
        androidDriver.pressKey(new KeyEvent(AndroidKey.O));
        androidDriver.pressKey(new KeyEvent(AndroidKey.L));
        androidDriver.pressKey(new KeyEvent(AndroidKey.Y));
        androidDriver.pressKey(new KeyEvent(AndroidKey.A));
        androidDriver.pressKey(new KeyEvent(AndroidKey.PERIOD));
        androidDriver.pressKey(new KeyEvent(AndroidKey.C));
        androidDriver.pressKey(new KeyEvent(AndroidKey.O));
        androidDriver.pressKey(new KeyEvent(AndroidKey.M));
    }

    public String getOtpFromGmailAndroid() {
        try {
            Thread.sleep(10000);
            ((AndroidDriver) driver).activateApp("com.google.android.gm");

            WebElement firstEmail = driver.findElement(By.xpath("(//android.widget.FrameLayout[@resource-id=\"com.google.android.gm:id/content_without_bottom_nav_bar\"])"));
            firstEmail.click();
            Thread.sleep(5000);

            List<WebElement> emailTexts = driver.findElements(By.xpath("//android.widget.TextView"));
            String otp = null;
            for (WebElement txt : emailTexts) {
                String text = txt.getText();
                if (text != null && text.matches(".*\\b\\d{4,6}\\b.*")) {
                    Matcher matcher = Pattern.compile("\\b\\d{4,6}\\b").matcher(text);
                    if (matcher.find()) {
                        otp = matcher.group();
                        break;
                    }
                }
            }

            if (otp == null) throw new RuntimeException("OTP not found in Gmail");
            return otp;

        } catch (Exception e) {
            throw new RuntimeException("Failed to retrieve OTP from Gmail (Android): " + e.getMessage(), e);
        }
    }

    public void enterOtpInBulletAndroid(String otp) {
        try {
            ((AndroidDriver) driver).activateApp("com.bulletshorts");
            WebElement otpFieldEle = driver.findElement(By.xpath("//android.widget.EditText"));
            otpFieldEle.sendKeys(otp);
            System.out.println("OTP entered successfully: " + otp);
        } catch (Exception e) {
            throw new RuntimeException("Failed to enter OTP in Bullet app (Android): " + e.getMessage(), e);
        }
    }

    public boolean isArrowKeyDisplayed() {
        return isElementPresent(orText);
    }

    public boolean isTermsDisplayed() {
        return isElementPresent(termsConditions);
    }

    public void clickTermsConditions() {
        click(termsConditions);
    }

    public boolean isTermsOfUseDisplayed() {
        return isElementPresent(termsOfUse);
    }

    public boolean isSigninBonusBannerDisplayed() {
        return isElementPresent(signInBonusBanner);
    }

    public void backButtonClick() {
        click(backArrowClick);
    }
}
