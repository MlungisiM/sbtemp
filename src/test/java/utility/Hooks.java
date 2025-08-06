package utility;

import common.base;
import io.cucumber.java.After;

public class Hooks extends base{

    //private static final Logger log = LogManager.getLogger(Hooks.class);

    //@Before
//    public void beforeScenario(Scenario scenario) throws Exception {
//        log.info("Starting scenario: " + scenario.getName());
//        LaunchBrowser();  // assumes this exists in BaseClass
//        ExtentTestManager.startTest(scenario.getName());
//    }


    @After
    public static void afterScenarioCleanup() {
        try {
            base.closeBrowser();  // ✅ fixed: call parent class method
        } catch (Exception e) {
            e.getMessage();
        }
    }
}
