package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

import java.io.File;

@CucumberOptions(
        features = "@target/failed.txt",
        glue = {"stepdefinitions", "hooks"},
        plugin = {
                "pretty",
                "rerun:target/failed.txt"
        }
//        tags = "@smoke or @regression"
)

public class TestRunner extends AbstractTestNGCucumberTests {

        public static String getFeaturePath() {

                File file = new File("target/failed.txt");

                if (file.exists()) {
                        return "@target/failed.txt";  // rerun failed
                }

                return "src/test/resources/features"; // normal run
        }
}