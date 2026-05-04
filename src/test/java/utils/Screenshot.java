package utils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import java.io.File;
import java.nio.file.Files;

    public class Screenshot {

        public static String captureScreenshot(String name) {

            try {
                File src = ((TakesScreenshot) DriverFactory.getDriver())
                        .getScreenshotAs(OutputType.FILE);

                String path = "target/screenshots/" + name + ".png";

                Files.copy(src.toPath(), new File(path).toPath());

                return path;

            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
    }
