package stepDefinitions;

import common.base;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.testng.ITestListener;
import org.testng.annotations.Listeners;
import utility.testlistener;

@Listeners(testlistener.class)
public class BaseStepDefs extends base{

		public static Scenario CurrentScenario;
	
	    @Before()
	    public void before(Scenario scenario) {
	    	CurrentScenario = scenario;
	    	System.out.println("This is before Scenario: " + scenario.getName().toString());
	    }

//	    @After
//	    public void after(Scenario scenario) throws Exception {
//	    	    if (scenario.isFailed()) {
//	    	    	base.captureEvidence(CurrentScenario);
//	    	    	System.out.println("This is after Scenario: Captured all screenshots" );
//	    	    }
	        
	    }
