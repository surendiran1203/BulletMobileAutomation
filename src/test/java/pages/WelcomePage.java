package pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class WelcomePage extends BasePage {

    private final By WelcomearrowTick;
    public WelcomePage(AppiumDriver driver) {
        super(driver);
        WelcomearrowTick = byLocator(driver, By.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View/android.view.View[3]/android.view.View"), null);
    }

    public void clickWelcomeArrow() {
        click(WelcomearrowTick);
        click(WelcomearrowTick);
    }
}
