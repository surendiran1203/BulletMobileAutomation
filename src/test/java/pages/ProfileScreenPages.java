package pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class ProfileScreenPages extends BasePage {

    private final By nameWithId;
    private final By profilePhoto;
    private final By editIcon;
    private final By walletInfo;
    private final By earnRewardTab;
    private final By myWatchlist;
    private final By appSettings;
    private final By languagePreferences;
    private final By helpCentre;
    private final By logout;
    private final By termsAndConditions;
    private final By deactivateAccount;
    private final By deactivatePopup;
    public ProfileScreenPages(AppiumDriver driver) {
        super(driver);
        nameWithId = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"UID:\"]"), By.xpath("//XCUIElementTypeStaticText[contains(@name, 'UID:')]"));
        profilePhoto = byLocator(driver, By.xpath("//android.widget.ImageView[@content-desc=\"User profile picture\"]"), By.xpath("//XCUIElementTypeImage[@name=\"profileIcon\"]"));
        editIcon = byLocator(driver, By.xpath("//android.view.View[@content-desc=\"Edit profile\"]"), By.xpath("//XCUIElementTypeButton[@name=\"pencilIcon\"]"));
        walletInfo = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Your wallet\"]"), By.xpath("//XCUIElementTypeStaticText[@name=\"Your wallet\"]"));
        earnRewardTab = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Earn Rewards\"]"), By.xpath("//XCUIElementTypeStaticText[@name=\"Earn rewards\"]"));
        myWatchlist = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"My Watchlist\"]"), By.xpath("//XCUIElementTypeStaticText[@name=\"My watchlist\"]"));
        appSettings = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"App Settings\"]"), By.xpath("//XCUIElementTypeStaticText[@name=\"App settings\"]"));
        languagePreferences = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Language Preferences\"]"), null);
        helpCentre = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Help Centre\"]"), By.xpath("//XCUIElementTypeStaticText[@name=\"Help centre\"]"));
        logout = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Log out\"]"), By.xpath("//XCUIElementTypeStaticText[@name=\"Log out\"]"));
        termsAndConditions = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Terms & Conditions\"]"), By.xpath("//XCUIElementTypeButton[@name=\"Terms & Conditions\"]"));
        deactivateAccount = byLocator(driver, By.xpath("//Q0.s0/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View/android.view.View/android.view.View/android.view.View[4]/android.view.View"), By.xpath("//XCUIElementTypeStaticText[@name=\"Delete account\"]"));
        deactivatePopup = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Are you sure you want to deactivate your account? By doing so, you'll lose access to your account.\"]"), null);
    }

    public boolean isNameandIDDisplayed() { return isElementDisplayed(nameWithId); }
    public boolean isProfilePhotoDisplayed() { return isElementDisplayed(profilePhoto); }
    public boolean isEditIconDisplayed() { return isElementDisplayed(editIcon); }
    public boolean isWalletInfoDisplayed() { return isElementDisplayed(walletInfo); }
    public boolean isEarnRewardTabDisplayed() { return isElementDisplayed(earnRewardTab); }
    public boolean isMyWatchlistDisplayed() { return isElementDisplayed(myWatchlist); }
    public boolean isAppSettingsDisplayed() { return isElementDisplayed(appSettings); }
    public boolean isLanguagePreferencesDisplayed() { return isElementDisplayed(languagePreferences); }
    public boolean isHelpCentreDisplayed() { return isElementDisplayed(helpCentre); }
    public boolean isLogoutDisplayed() { return isElementDisplayed(logout); }
    public boolean isTermsAndConditionsDisplayed() { return isElementDisplayed(termsAndConditions); }

    public void clickEditIcon() { click(editIcon); }
    public void appSettingClick() { click(appSettings); }

    public boolean isDeactivateAccountDisplayed() { return isElementDisplayed(deactivateAccount); }
    public void deactivateAccountClick() { click(deactivateAccount); }
    public boolean isDeactivatePopupDisplayed() { return isElementDisplayed(deactivatePopup); }
}
