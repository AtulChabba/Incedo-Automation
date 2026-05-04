package hooks;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.gherkin.model.Feature;
import config.ConfigReader;
import io.cucumber.java.*;
import utils.DriverFactory;
import utils.ExtentManager;
import utils.Screenshot;
import java.util.Properties;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Hooks {

    private static final Logger log = LogManager.getLogger(Hooks.class);

    public static Properties prop;
    public static ExtentReports extent;

    // 🔥 NEW (important)
    public static ExtentTest feature;
    public static ExtentTest scenarioNode;

    @BeforeAll
    public static void setupReport() {
        extent = ExtentManager.getExtent();
        log.info("Initializing Extent Report...");
    }

    @Before
    public void setUp(io.cucumber.java.Scenario scenario) {

        log.info("===== Starting Scenario: " + scenario.getName() + " =====");

        prop = ConfigReader.initProperties();
        log.info("Config loaded");

        DriverFactory.initDriver();
        log.info("Browser launched");

        DriverFactory.getDriver().get(prop.getProperty("url"));
        log.info("Navigated to URL: " + prop.getProperty("url"));

        // 🔥 Feature + Scenario setup
        feature = extent.createTest(Feature.class, "Login Feature");
        scenarioNode = feature.createNode(com.aventstack.extentreports.gherkin.model.Scenario.class, scenario.getName());    }

    @After
    public void tearDown(io.cucumber.java.Scenario scenario) {

        if (scenario.isFailed()) {
            log.error("Scenario Failed: " + scenario.getName());

            String path = Screenshot.captureScreenshot(scenario.getName());
            scenarioNode.fail("Test Failed").addScreenCaptureFromPath(path);

        } else {
            log.info("Scenario Passed: " + scenario.getName());
            scenarioNode.pass("Test Passed");
        }

        DriverFactory.quitDriver();
        log.info("Browser closed");
    }

    @AfterAll
    public static void flushReport() {
        extent.flush();
        log.info("Flushing Extent Report...");
    }
}