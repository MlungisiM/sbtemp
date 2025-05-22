package utility;

import java.util.HashMap;
import java.util.Map;


public class GlobalVariable { 
	
	public static final String AUT_BROWSER = "Chrome";
	public static final String AUT_URL = "https://cs-tc3-acc059.apak.com/WFS/login.faces";		
	public static final int AUT_MAX_WAIT = 60;	//max wait time for object load

	public static boolean bExitTestIteration=true;
	public static boolean bTakeScreenShot = true;
	
	public static Map<String,String> GlobalVariableList = new HashMap<String,String>();
	
}
