package pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class LanguagePreference extends BasePage {

    private final By HindiLanguageSelect;
    private final By KannadaSelect;
    private final By TamilSelect;
    private final By TeluguSelect;
    private final By MalayalamSelect;
    private final By MarathiSelect;
    private final By BengaliSelect;
    private final By GetStarted;
    private final By closeAddBanner;
    public LanguagePreference(AppiumDriver driver) {
        super(driver);
        HindiLanguageSelect = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Hindi\"]"), null);
        KannadaSelect = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Kannada\"]"), null);
        TamilSelect = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Tamil\"]"), null);
        TeluguSelect = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Telugu\"]"), null);
        MalayalamSelect = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Malayalam\"]"), null);
        MarathiSelect = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Marathi\"]"), null);
        BengaliSelect = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Bengali\"]"), null);
        GetStarted = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Tap to add preferences\"]"), null);
        closeAddBanner = byLocator(driver, By.xpath("//android.widget.ImageView[@content-desc=\"Close\"]"), null);
    }

    public void languageSelectforNewUsers() {
        // Try to close the add banner if present (fixed: was casting WebElement to By)
//        clickIfPresent(closeAddBanner);

        click(HindiLanguageSelect);
        click(KannadaSelect);
        click(TamilSelect);
    }

    public void getStartedClick() {
        click(GetStarted);
    }

    public void CloseAddIfPresent() {
        clickIfPresent(closeAddBanner);
    }
}
