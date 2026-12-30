package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(

        //features = "src/test/resources/CRUD.feature",
        features = "src/test/resources/Invalid Test.feature",

        glue = {
                "stepdefinitions",
                "hooks"
        },

        plugin = {
                "pretty",
                "html:target/cucumber-reports/cucumber.html",
                "json:target/cucumber-reports/cucumber.json",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        },

        monochrome = true

)
public class TestRunner extends AbstractTestNGCucumberTests {


}
