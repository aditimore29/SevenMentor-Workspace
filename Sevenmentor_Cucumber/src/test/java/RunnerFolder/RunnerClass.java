package RunnerFolder;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features = {"Feature"},
        glue = {"NeoStoxStepDefination"},
        dryRun = true,
        monochrome = true,
        tags = "@123",
        plugin = {"pretty","html:target/CucumberReport/NeoStoxCucumberReport.html"}
		
		)
public class RunnerClass {

}
