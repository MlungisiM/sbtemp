package reports;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import net.masterthought.cucumber.Configuration;

public class GenerateReport {	
	public static void GenerateMasterthoughtReport(){
        try{
            File reportOutputDirectory = new File("target/Masterthought");
            List<String> jsonFiles = new ArrayList<String>();
            jsonFiles.add("target/cucumber.json");	

            String jenkinsBasePath = "";
            String buildNumber = "1";
            String projectName = "cucumber-jvm";
            boolean skippedFails = true;
            boolean pendingFails = false;
            boolean undefinedFails = true;
            boolean missingFails = true;
            boolean runWithJenkins = false;
            boolean parallelTesting = false;

//            Configuration configuration = new Configuration(reportOutputDirectory, projectName);
//            configuration.setStatusFlags(skippedFails, pendingFails, undefinedFails, missingFails);
//            configuration.setParallelTesting(parallelTesting);
//            configuration.setJenkinsBasePath(jenkinsBasePath);
//            configuration.setRunWithJenkins(runWithJenkins);
//            configuration.setBuildNumber(buildNumber);
                       
        }catch(Exception e){
            e.printStackTrace();
        }
    }		

}
