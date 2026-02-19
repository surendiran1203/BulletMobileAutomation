package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class WalletPage extends BasePage {

    private final By WalletButton;
    private final By BulletLogo;
    private final By SearchIcon;
    private final By ProfileIcon;
    private final By CurrectBalance;
    private final By WalletID;
    private final By CopyIDButton;
    private final By FreeCoinsTab;
    private final By BuyCoinsTab;
    private final By CoinHistoryTab;
    private final By walletText;
    private final By coinsSelect;
    private final By paymentGateway;
    private final By CoinHistoryIsDisplayed;
    private final By coinHistory;
    private final By CollectFreeCoinButton;
    private final By thanksCheckIn;
    private final By CheckinOkayButton;
    private final By CoinWatchAddCancel;
    private final By completeProfileTask;
    private final By TurnOnNotificationTask;
    private final By completeProfileClick;
    private final By editProfileText;
    private final By fullNameTextField;
    private final By fullName;
    private final By ageSelect;
    private final By genderSelect;
    private final By saveButtonClick;
    private final By coinsPopupEditProfile;
    private final By turnOnNotificationClick;
    private final By notificationPopup;
    private final By notificationOkayButton;
    private final By profileCancel;
    public WalletPage(AppiumDriver driver) {
        super(driver);
        WalletButton = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Wallet\"]"), null);
        BulletLogo = byLocator(driver, By.xpath("//android.widget.ImageView[@content-desc=\"App logo\"]"), null);
        SearchIcon = byLocator(driver, By.xpath("//android.view.View[@content-desc=\"Search\"]"), null);
        ProfileIcon = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Profile\"]"), null);
        CurrectBalance = byLocator(driver, By.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View/android.view.View/android.view.View/android.view.View[1]"), null);
        WalletID = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"UID:\"]"), null);
        CopyIDButton = byLocator(driver, By.xpath("//android.view.View[@content-desc=\"Copy to clipboard\"]"), null);
        FreeCoinsTab = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Free coins\"]"), null);
        BuyCoinsTab = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Buy coins\"]"), null);
        CoinHistoryTab = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Coins history\"]"), null);
        walletText = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Your wallet\"]"), null);
        coinsSelect = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"₹25\"]"), null);
        paymentGateway = byLocator(driver, By.xpath("//android.widget.ImageView[@content-desc=\"Google Play\"]"), null);
        CoinHistoryIsDisplayed = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Your coin transactions\"]"), null);
        coinHistory = byLocator(driver, By.xpath("//Q0.s0/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View/android.view.View/android.view.View[6]/android.view.View/android.view.View"), null);
        CollectFreeCoinButton = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Collect free coins\"]"), null);
        thanksCheckIn = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Thanks for Check in\"]"), null);
        CheckinOkayButton = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Okay\"]"), null);
        CoinWatchAddCancel = byLocator(driver, By.xpath("//android.widget.ImageView[@content-desc=\"Close\"]"), null);
        completeProfileTask = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Complete Your Profile\"]"), null);
        TurnOnNotificationTask = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Turn on Notifications\"]"), null);
        completeProfileClick = byLocator(driver, By.xpath("(//android.widget.TextView[@text=\"Go\"])[7]"), null);
        editProfileText = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"EDIT PROFILE\"]"), null);
        fullNameTextField = byLocator(driver, By.xpath("//android.widget.EditText[@text=\"Guest\"]"), null);
        fullName = byLocator(driver, By.xpath("//Q0.s0/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View/android.view.View/android.view.View[2]/android.widget.EditText"), null);
        ageSelect = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"18-24 years\"]"), null);
        genderSelect = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Male\"]"), null);
        saveButtonClick = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Save\"]"), null);
        coinsPopupEditProfile = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Enjoy Binging\"]"), null);
        turnOnNotificationClick = byLocator(driver, By.xpath("(//android.widget.TextView[@text=\"Go\"])[5]"), null);
        notificationPopup = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Thanks for Following Bullet\"]"), null);
        notificationOkayButton = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Okay\"]"), null);
        profileCancel = byLocator(driver, By.xpath("//android.view.View[@content-desc=\"Cancel\"]"), null);
    }

    public void ClickWalletButton() { click(WalletButton); }
    public boolean BulletLogoIsDisplayed() { return isElementPresent(BulletLogo); }
    public boolean SearchIconIsDisplayed() { return isElementPresent(SearchIcon); }
    public boolean ProfileIconIsDisplayed() { return isElementPresent(ProfileIcon); }
    public boolean currectBalanceIsDisplayed() { return isElementPresent(CurrectBalance); }
    public boolean WalletIDWithCopyButtonIsDisplayed() { return isElementPresent(WalletID) && isElementPresent(CopyIDButton); }
    public boolean FreeCoinsTabIsDisplayed() { return isElementPresent(FreeCoinsTab); }
    public boolean CoinHistoryTabIsDisplayed() { return isElementPresent(CoinHistoryTab); }
    public boolean BuyCoinsTabIsDisplayed() { return isElementPresent(BuyCoinsTab); }
    public boolean YourWalletIsDisplayed() { return isElementPresent(walletText); }

    public void buyCoinsClick() { click(BuyCoinsTab); }
    public void coinsSelect() { click(coinsSelect); }
    public boolean PaymentNavigationIsDisplayed() { return isElementPresent(paymentGateway); }

    public void coinsHistoryClick() { click(CoinHistoryTab); }
    public boolean CoinHistoryIsDisplayed() { return isElementPresent(CoinHistoryIsDisplayed); }

    public boolean coinsUsage() { return isElementPresent(coinHistory); }

    public void coinsCount() {
        System.out.println(getText(coinHistory));
    }

    public void freeCoinsTab() { click(FreeCoinsTab); }
    public boolean collectFreeCoinsButtonIsDisplayed() { return isElementPresent(CollectFreeCoinButton); }
    public void collectFreeCoinsButtonClick() { click(CollectFreeCoinButton); }
    public boolean checkInPopUpIsDisplayed() { return isElementPresent(thanksCheckIn); }
    public void coinCheckInOkayButtonClick() { click(CheckinOkayButton); }
    public void CoinsCheckInCancelClick() { click(CoinWatchAddCancel); }
    public boolean completeProfileTaskIsDisplayed() { return isElementPresent(completeProfileTask); }

    public void swipeScreen() {
        WebElement element = driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))" +
                                ".scrollIntoView(new UiSelector().text(\"Turn on Notifications\"));"
                )
        );
        element.click();
    }

    public boolean NotificationTurnOnTaskIsDisplayed() { return isElementPresent(TurnOnNotificationTask); }
    public void completeYourProfileClick() { click(completeProfileClick); }
    public boolean editProfilePageCheck() { return isElementPresent(editProfileText); }

    public void fullNameEntry() {
        driver.findElement(fullNameTextField).clear();
    }

    public void enterName(String nameField) {
        driver.findElement(fullName).sendKeys(nameField);
    }

    public void ageGroupSelection() { click(ageSelect); }

    public void genderSelectAndSave() {
        click(genderSelect);
        click(saveButtonClick);
    }

    public void editProfileCoinPopupScreen() { click(coinsPopupEditProfile); }
    public void turnNotificationOnClick() { click(turnOnNotificationClick); }
    public boolean notificationPopupCheck() { return isElementPresent(notificationPopup); }
    public void notificationClickOkay() { click(notificationOkayButton); }

    public void coinHistoryprint() {
        System.out.println(getText(coinHistory));
    }

    public void profileCancelClick() { click(profileCancel); }
}
