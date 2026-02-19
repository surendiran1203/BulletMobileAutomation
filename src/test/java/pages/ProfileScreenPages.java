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
        nameWithId = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"UID:\"]"), null);
        profilePhoto = byLocator(driver, By.xpath("//android.widget.ImageView[@content-desc=\"User profile picture\"]"), null);
        editIcon = byLocator(driver, By.xpath("//android.view.View[@content-desc=\"Edit profile\"]"), null);
        walletInfo = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Your wallet\"]"), null);
        earnRewardTab = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Earn Rewards\"]"), null);
        myWatchlist = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"My Watchlist\"]"), null);
        appSettings = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"App Settings\"]"), null);
        languagePreferences = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Language Preferences\"]"), null);
        helpCentre = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Help Centre\"]"), null);
        logout = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Log out\"]"), null);
        termsAndConditions = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Terms & Conditions\"]"), null);
        deactivateAccount = byLocator(driver, By.xpath("//Q0.s0/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View/android.view.View/android.view.View/android.view.View[4]/android.view.View"), null);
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
