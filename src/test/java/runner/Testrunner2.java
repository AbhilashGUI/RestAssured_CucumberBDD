package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(

        //features = "src/test/resources/Booking.feature",
        //features = "src/test/resources/CreateandUpdatebooking.feature",
        //features="src/test/resources/Partialupdatebooking.feature",
        features="src/test/resources/Deletebooking.feature",

        //glue = {"Independentcases.CreateandGet", "hooks"},
        //glue = {"Independentcases.CreateandUpdate", "hooks"},
        //glue = {"Independentcases.CreateandPartialupdate", "hooks"},
        glue = {"Independentcases.CreateandDeletebooking", "hooks"},


        plugin = {
                "pretty",
                "html:target/cucumber-reports/cucumber.html",
                "json:target/cucumber-reports/cucumber.json",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        },

        monochrome = true

)

public class Testrunner2 extends AbstractTestNGCucumberTests{
}
