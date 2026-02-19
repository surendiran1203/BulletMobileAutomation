package pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;

public class WatchlistPages extends BasePage {

    private final By myListClickLocator;
    private final By watchlistClickLocator;
    private final By editWatchlistClick;
    private final By deleteFromWatchlist;
    private final By afterDeleteSave;
    public WatchlistPages(AppiumDriver driver) {
        super(driver);
        myListClickLocator = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"My List\"]"), null);
        watchlistClickLocator = byLocator(driver, By.xpath("//android.view.View[@content-desc=\"Add to watchlist\"]"), By.xpath("//XCUIElementTypeButton[@name='ic add to playlist']"));
        editWatchlistClick = byLocator(driver, By.xpath("//android.view.View[@content-desc=\"Edit my watchlist\"]"), By.xpath("//XCUIElementTypeCollectionView/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeButton"));
        deleteFromWatchlist = byLocator(driver, By.xpath("//android.widget.ImageView[@content-desc=\"Remove from watchlist\"]"), By.xpath("//XCUIElementTypeCollectionView/XCUIElementTypeCell[1]/XCUIElementTypeOther/XCUIElementTypeButton"));
        afterDeleteSave = byLocator(driver, By.xpath("//android.widget.TextView[@text=\"Save\"]"), By.xpath("//XCUIElementTypeButton[@name=\"Yes\"]"));
    }

    public void myListClick() {
        click(myListClickLocator);
    }

    public int getWatchlistCount() {
        try {
            WebElement watchlistElement = driver.findElement(By.xpath(
                    "//android.widget.TextView[contains(@text,'titles have been added to')]")
            );

            String text = watchlistElement.getAttribute("text");
            String numberPart = text.replaceAll("(\\d+).*", "$1");
            return Integer.parseInt(numberPart);

        } catch (NoSuchElementException e) {
            return 0;
        }
    }

    public void watchlistClick() {
        click(watchlistClickLocator);
    }

    public void clickEditWatchlist() {
        click(editWatchlistClick);
    }

    public void clickDeleteShowWatchlist() {
        click(deleteFromWatchlist);
    }

    public void afterDeleteSaveWatchlist() {
        click(afterDeleteSave);
    }
}
