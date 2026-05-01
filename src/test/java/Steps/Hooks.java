package Steps;

import io.cucumber.java.Scenario;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

    public static WebDriver driver;

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
    }

    @After
    public void tearDown(Scenario scenario) {
        if (driver != null) {
            try {
                if (scenario.isFailed()) {
                    scenario.log("Test failed - capturing screenshot");
                    byte[] screenshot = ((TakesScreenshot) driver)
                            .getScreenshotAs(OutputType.BYTES);
                    scenario.attach(screenshot, "image/png", scenario.getName().replaceAll(" ", "_"));
                }
            } catch (Exception e) {
                System.out.println("Screenshot capture failed: " + e.getMessage());
            } finally {
                driver.quit(); // safer than driver.close()
            }
        }
    }
}
