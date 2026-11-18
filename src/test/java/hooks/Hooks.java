package hooks;

import basesetup.BaseURI;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

@Before
public void beforescenario()
{
System.out.println("Starting API Test Scenario");
    BaseURI.setup();

}

@After
public void afterscenario()
{
System.out.println("Completed API Test Scenario");
}
}
