package runnerFile;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/main/resources/features", // adjust if your features are elsewhere
        glue = "setpDefinitions", // Java package name, not file path
        plugin = {"html:target/cucumber-report.html","com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"},
        tags = "@test1",
        monochrome = true
)
public class testRunner extends AbstractTestNGCucumberTests {
        public static void main(String[] args) {

        }
    }



