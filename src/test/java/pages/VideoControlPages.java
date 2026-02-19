package pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

public class VideoControlPages extends BasePage {

    private final By playbackPauseIcon;
    private final By playbackPlayIcon;
    private final By unmuteButton;
    private final By settingButton;
    private final By reportVideo;
    private final By reasonToReportVideo;
    private final By submitButton;
    private final By bulletWatermark;
    private final By UnderstoodButton;
    public VideoControlPages(AppiumDriver driver) {
        super(driver);
        playbackPauseIcon = byLocator(driver, By.xpath("//android.view.View[@content-desc=\"Pause\"]"), By.xpath("//XCUIElementTypeButton[@name=\"short_drama_player_uiview_uibutton_playbutton\"]"));
        playbackPlayIcon = byLocator(driver, By.xpath("//android.view.View[@content-desc=\"Play\"]"), By.xpath("//XCUIElementTypeButton[@name=\"short_drama_player_uiview_uibutton_playbutton\"]"));
        unmuteButton = byLocator(driver, By.xpath("//android.view.View[@content-desc=\"Mute/Unmute player\"]"), By.xpath("//XCUIElementTypeButton[@name=\"ic audio full\"]"));
        settingButton = byLocator(driver, By.xpath("//android.view.View[@content-desc=\"Player settings\"]"), By.xpath("//XCUIElementTypeCell/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeButton[5]"));
        reportVideo = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"REPORT VIDEO\"]"), By.xpath("//XCUIElementTypeTable[@name=\"short_drama_settings_view_controller_settings_tableView\"]/XCUIElementTypeCell"));
        reasonToReportVideo = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Sexual Content\"]"), By.xpath("//XCUIElementTypeTextView"));
        submitButton = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Submit\"]"), By.xpath("//XCUIElementTypeButton[@name=\"Submit\"]"));
        bulletWatermark = byLocator(driver, By.xpath("//android.widget.ImageView[@content-desc=\"Bullet watermark\"]"), By.xpath("//XCUIElementTypeImage[@name=\"watermark_logo\"]"));
        UnderstoodButton = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Understood\"]"), null);
    }

    public void playbackPauseIcon() {
        click(playbackPauseIcon);
    }

    public boolean isPlaybackIconDisplayed() {
        return isElementDisplayed(playbackPauseIcon);
    }

    public boolean isPlaybackPlayIcon() {
        return isElementDisplayed(playbackPlayIcon);
    }

    public void playbackPlayIcon() {
        click(playbackPlayIcon);
    }

    public boolean isPlaybackAudioMuted() {
        return isElementDisplayed(unmuteButton);
    }

    public void clickUnmuteIcon() {
        click(unmuteButton);
    }

    public boolean isSettingsButtonDisplayed() {
        return isElementDisplayed(settingButton);
    }

    public void settingButton(int maxWaitInSeconds) {
        click(settingButton);
    }

    public boolean isReportVideoDisplayed() {
        return isElementDisplayed(reportVideo);
    }

    public void reportVideo() {
        click(reportVideo);
    }

    public boolean isReportReasonsSeen() {
        return isElementDisplayed(reasonToReportVideo);
    }

    public void reportReasonClick() {
        click(reasonToReportVideo);
    }

    public void submitButtonClick() {
        click(submitButton);
    }

    public boolean isBulletWatermarkDisplayed() {
        return isElementDisplayed(bulletWatermark);
    }

    public static boolean isVideoPlayingInBackground(AndroidDriver driver, int waitSeconds) {
        try {
            WebElement videoArea = driver.findElement(By.xpath("//android.view.View[@content-desc='Close sheet']"));

            File frame1 = videoArea.getScreenshotAs(OutputType.FILE);
            BufferedImage img1 = ImageIO.read(frame1);

            Thread.sleep(waitSeconds * 1000L);

            File frame2 = videoArea.getScreenshotAs(OutputType.FILE);
            BufferedImage img2 = ImageIO.read(frame2);

            long diff = 0;
            for (int y = 0; y < img1.getHeight(); y++) {
                for (int x = 0; x < img1.getWidth(); x++) {
                    diff += Math.abs(img1.getRGB(x, y) - img2.getRGB(x, y));
                }
            }

            return diff > 1000000;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
