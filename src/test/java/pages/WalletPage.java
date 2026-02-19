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
        WalletButton = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Wallet\"]"), By.xpath("//XCUIElementTypeButton[@name=\"Wallet\"]"));
        BulletLogo = byLocator(driver, By.xpath("//android.widget.ImageView[@content-desc=\"App logo\"]"), By.xpath("//XCUIElementTypeButton[@name=\"ic bullet logo full\"]"));
        SearchIcon = byLocator(driver, By.xpath("//android.view.View[@content-desc=\"Search\"]"), By.xpath("//XCUIElementTypeButton[@name=\"ic nav search\"]"));
        ProfileIcon = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Profile\"]"), By.xpath("//XCUIElementTypeImage[@name=\"nav_profile\"]"));
        CurrectBalance = byLocator(driver, By.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View/android.view.View/android.view.View/android.view.View[1]"), By.xpath("//XCUIElementTypeWindow/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[1]/XCUIElementTypeOther[2]"));
        WalletID = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"UID:\"]"), By.xpath("//XCUIElementTypeStaticText[contains(@name, 'UID:')]"));
        CopyIDButton = byLocator(driver, By.xpath("//android.view.View[@content-desc=\"Copy to clipboard\"]"), By.xpath("//XCUIElementTypeButton[@name=\"copyIcon\"]"));
        FreeCoinsTab = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Free coins\"]"), By.xpath("//XCUIElementTypeStaticText[@name=\"Free coins\"]"));
        BuyCoinsTab = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Buy coins\"]"), By.xpath("//XCUIElementTypeStaticText[@name=\"Buy coins\"]"));
        CoinHistoryTab = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Coins history\"]"), By.xpath("//XCUIElementTypeStaticText[@name=\"Coin history\"]"));
        walletText = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Your wallet\"]"), By.xpath("//XCUIElementTypeStaticText[@name=\"Your wallet\"]"));
        coinsSelect = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"₹25\"]"), By.xpath("//XCUIElementTypeImage[@name='ic_bg_buy_coin']"));
        paymentGateway = byLocator(driver, By.xpath("//android.widget.ImageView[@content-desc=\"Google Play\"]"), null);
        CoinHistoryIsDisplayed = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Your coin transactions\"]"), By.xpath("//XCUIElementTypeStaticText[@name='Your coin transactions']"));
        coinHistory = byLocator(driver, By.xpath("//Q0.s0/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View/android.view.View/android.view.View[6]/android.view.View/android.view.View"), By.xpath("//XCUIElementTypeStaticText[@name=\"Coin history\"]"));
        CollectFreeCoinButton = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Collect free coins\"]"), By.xpath("//XCUIElementTypeButton[@name=\"Collect free coins\"]"));
        thanksCheckIn = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Thanks for Check in\"]"), By.xpath("//XCUIElementTypeStaticText[@name=\"Thanks for Check in\"]"));
        CheckinOkayButton = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Okay\"]"), By.xpath("//XCUIElementTypeButton[@name=\"Okay\"]"));
        CoinWatchAddCancel = byLocator(driver, By.xpath("//android.widget.ImageView[@content-desc=\"Close\"]"), By.xpath("//XCUIElementTypeButton[@name=\"ic cross\"]"));
        completeProfileTask = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Complete Your Profile\"]"), By.xpath("//XCUIElementTypeStaticText[@name=\"Complete Your Profile\"]"));
        TurnOnNotificationTask = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Turn on Notifications\"]"), By.xpath("//XCUIElementTypeStaticText[@name=\"Turn on Notifications\"]"));
        completeProfileClick = byLocator(driver, By.xpath("(//android.widget.TextView[@text=\"Go\"])[7]"), By.xpath("//XCUIElementTypeButton[@name=\"profile_complete\"]"));
        editProfileText = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"EDIT PROFILE\"]"), By.xpath("//XCUIElementTypeStaticText[@name=\"EDIT PROFILE\"]"));
        fullNameTextField = byLocator(driver, By.xpath("//android.widget.EditText[@text=\"Guest\"]"), null);
        fullName = byLocator(driver, By.xpath("//Q0.s0/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View/android.view.View/android.view.View[2]/android.widget.EditText"), null);
        ageSelect = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"18-24 years\"]"), By.xpath("//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeCollectionView[1]/XCUIElementTypeCell[1]/XCUIElementTypeOther"));
        genderSelect = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Male\"]"), By.xpath("//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeCollectionView[2]/XCUIElementTypeCell[1]/XCUIElementTypeOther"));
        saveButtonClick = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Save\"]"), By.xpath("//XCUIElementTypeButton[@name=\"Save\"]"));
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
