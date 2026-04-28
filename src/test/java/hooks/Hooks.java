package hooks;

import context.TestContext;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.Scenario;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.remote.DesiredCapabilities;
import pages.*;
import utilities.ConfigLoader;
import utilities.CredsLoader;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class Hooks {
    private AppiumDriver driver;
    private String executionMode;
    private final TestContext context;
    private static String buildName;

    public Hooks(TestContext context) {
        this.context = context;
    }

    @BeforeAll
    public static void suiteSetUp() {
        Date dateNow = new Date();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyMMddhhmm");
        String datetime = dateFormat.format(dateNow);
        buildName = "mobile-sdk-tests-" + datetime;
    }

    @Before
    public void setUp(Scenario scenario) throws MalformedURLException {
        context.credsLoader = new CredsLoader();
        context.configLoader = new ConfigLoader();
        context.scenario = scenario;
        initializeDriver(context.scenario);
        context.driver = driver;

        // Initialize all pages
        context.loginPage = new LoginPage(context.driver);
        context.emailNavigatorPage = new EmailNavigatorPage(context.driver);
        context.welcomePage = new WelcomePage(context.driver);
        context.languagePreference = new LanguagePreference(context.driver);
        context.homeScreenPages = new HomeScreenPages(context.driver);
        context.walletPage = new WalletPage(context.driver);
        context.showScreen = new ShowScreenPages(context.driver);
        context.episodeAccessPages = new EpisodeAccessPages(context.driver);
        context.videoControlPages = new VideoControlPages(context.driver);
        context.watchlistPages = new WatchlistPages(context.driver);
        context.likeUnlikePages = new LikeUnlikePages(context.driver);
        context.otp = "";
        context.profileScreenPages = new ProfileScreenPages(context.driver);
        context.searchPages = new SearchPages(context.driver);
        context.paymentsAndCoinsPages = new PaymentsAndCoinsPages(context.driver);
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed() && driver != null) {
            try {
                File sourcePath = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                byte[] fileContent = FileUtils.readFileToByteArray(sourcePath);
                scenario.attach(fileContent, "image/png", "image");
            } catch (Exception e) {
                System.out.println("Could not capture screenshot: " + e.getMessage());
            }
        }
        try {
            if (driver != null &&
                    "browserstack".equalsIgnoreCase(System.getProperty("executionMode"))) {

                JavascriptExecutor jse = (JavascriptExecutor) driver;
                String status = scenario.isFailed() ? "failed" : "passed";

                jse.executeScript(
                        "browserstack_executor: {\"action\": \"setSessionStatus\", \"arguments\": {\"status\":\""
                                + status + "\", \"reason\": \"" + scenario.getName() + "\"}}"
                );
            }

        } catch (Exception e) {
            System.out.println("Skipping BrowserStack session status update: " + e.getMessage());
        } finally {
            if (driver != null) {
                driver.quit();
                driver = null;
            }
        }
    }

    public void initializeDriver(Scenario scenario) throws MalformedURLException {
        System.out.println("driver initialization started******************");
        executionMode = System.getProperty("executionMode", "local");
        String platformName = System.getProperty("platformName", "Android");

        if (executionMode.equalsIgnoreCase("local")) {
            initLocalDriver(platformName);
        } else if (executionMode.equalsIgnoreCase("BrowserStack")) {
            initBrowserStackDriver(platformName, scenario);
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
        System.out.println("driver initialization completed******************");
    }

    private void initLocalDriver(String platformName) throws MalformedURLException {
        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability("platformName", platformName);
        capabilities.setCapability("appium:deviceName", System.getProperty("deviceName", "Testdevice"));

        if (platformName.equalsIgnoreCase("Android")) {
            capabilities.setCapability("appium:automationName", "UiAutomator2");
            String appPath = System.getProperty("appPath");
            if (appPath != null && !appPath.trim().isEmpty() && new File(appPath).exists()) {
                capabilities.setCapability("appium:app", appPath);
            } else {
                System.out.println("WARNING: No valid appPath provided, skipping app capability");
            }
            capabilities.setCapability("appium:appPackage", "com.bulletshorts");
            capabilities.setCapability("appium:appActivity", "com.bullet.DefaultLauncher");
            driver = new AndroidDriver(new URL("http://localhost:4723"), capabilities);

        } else if (platformName.equalsIgnoreCase("iOS")) {
            capabilities.setCapability("appium:automationName", "XCUITest");
            capabilities.setCapability("appium:udid", System.getProperty("udid", "6AF6C6C9-B963-4CE2-ADE6-D2F8E4CFCFBA"));
            capabilities.setCapability("appium:noReset", true);
            capabilities.setCapability("appium:forceAppLaunch", true);
            String appPath = System.getProperty("appPath");
            if (appPath != null && !appPath.trim().isEmpty()) {
                capabilities.setCapability("appium:app", appPath);
            }
            driver = new IOSDriver(new URL("http://localhost:4723"), capabilities);
        }
    }

    private void initBrowserStackDriver(String platformName, Scenario scenario) throws MalformedURLException {
        DesiredCapabilities caps = new DesiredCapabilities();
        Map<String, Object> bstackOptions = new HashMap<>();

        bstackOptions.put("userName",
                System.getProperty("browserstackUser", System.getenv("BS_USERNAME")));
        bstackOptions.put("accessKey",
                System.getProperty("browserstackKey", System.getenv("BS_ACCESS_KEY")));
        bstackOptions.put("deviceName",
                System.getProperty("deviceName", System.getenv("DEVICE_NAME")));
        bstackOptions.put("osVersion",
                System.getProperty("platformVersion", System.getenv("PLATFORM_VERSION")));
        bstackOptions.put("projectName", "Regression");
        bstackOptions.put("buildName", buildName);
        bstackOptions.put("sessionName", scenario.getName());
        bstackOptions.put("consoleLogs", "info");
        bstackOptions.put("noBlankPolling", true);

        caps.setCapability("platformName", platformName);
        caps.setCapability("appium:app",
                System.getProperty("appPath", System.getenv("APP_PATH")));
        caps.setCapability("bstack:options", bstackOptions);

        URL bsUrl = new URL("https://hub-cloud.browserstack.com/wd/hub");

        // Create the correct driver type based on platform
        if (platformName.equalsIgnoreCase("iOS")) {
            caps.setCapability("appium:automationName", "XCUITest");
            driver = new IOSDriver(bsUrl, caps);
        } else {
            caps.setCapability("appium:automationName", "UiAutomator2");
            driver = new AndroidDriver(bsUrl, caps);
        }
    }

    private String getConfig(String key) {
        String value = System.getProperty(key);
        if (value == null || value.isBlank()) {
            value = System.getenv(key);
        }
        return value;
    }
}
