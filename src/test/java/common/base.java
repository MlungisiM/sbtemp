package common;

import java.awt.*;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.*;
import java.util.List;
import io.cucumber.java.Scenario;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.google.common.base.Function;
import utility.GlobalVariable;
import utility.ObjectMap;
import utility.UserDefinedException;
import static utility.GlobalVariable.AUT_MAX_WAIT;

public class base {


    protected static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    public static Actions actions;
    public String parentWindow = null;
    public static Logger log = LogManager.getLogger(base.class);
    public static Properties prop = null;


    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void setDriver(WebDriver webdriver) {
        driver.set(webdriver);
    }

    public static void removeDriver() {driver.remove();
    }


    public static WebDriverWait getWait() {
        return new WebDriverWait(driver.get(), Duration.ofSeconds(AUT_MAX_WAIT));
    }


    public static void LaunchBrowser() throws Exception {
        String browserName = prop.getProperty("browser").toLowerCase();
        boolean isHeadless = Boolean.parseBoolean(prop.getProperty("headless", "false"));

        // Set Hudson CSP properties
        System.clearProperty("hudson.model.DirectoryBrowserSupport.CSP");
        System.setProperty("hudson.model.DirectoryBrowserSupport.CSP",
                "sandbox allow-scripts; default-src 'self'; script-src * 'unsafe-eval'; img-src *; style-src * 'unsafe-inline'; font-src *");

        try {
            switch (browserName) {
                case "chrome":
                    WebDriverManager.chromedriver().setup();
                    ChromeOptions chromeOptions = new ChromeOptions();
                    // Create unique user data directory
                    String userDataDir = "/tmp/chrome_profile_" + UUID.randomUUID().toString();
                    chromeOptions.addArguments("--user-data-dir=" + userDataDir);
                    chromeOptions.addArguments("--disable-notifications");
                    chromeOptions.addArguments("--remote-allow-origins=*");
                    if (isHeadless) chromeOptions.addArguments("--headless=new");
                    driver.set(new ChromeDriver(chromeOptions));
                    log.info("Chrome driver started");
                    break;

                case "firefox":
                    WebDriverManager.firefoxdriver().setup();
                    FirefoxOptions firefoxOptions = new FirefoxOptions();
                    if (isHeadless) firefoxOptions.addArguments("--headless");
                    driver.set(new FirefoxDriver(firefoxOptions));
                    log.info("Firefox driver started");
                    break;

                case "edge":
                    WebDriverManager.edgedriver().setup();
                    EdgeOptions edgeOptions = new EdgeOptions();
                    if (isHeadless) edgeOptions.addArguments("--headless=new");
                    driver.set(new EdgeDriver(edgeOptions));
                    log.info("Edge driver started");
                    break;

                default:
                    throw new RuntimeException("Unsupported browser: " + browserName);
            }

            long startTime = System.currentTimeMillis();
            getDriver().get(prop.getProperty("acc62.url"));
            getDriver().manage().window().maximize();
            getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            actions = new Actions(driver.get());
            long totalTime = (System.currentTimeMillis() - startTime) / 1000;
            log.info("Total time to load URL: {} seconds", totalTime);

        } catch (Exception e) {
            log.error("Unable to start {} browser", browserName, e);
            throw e;
        }
    }


    //Tear down method - return driver into its initial state
    public static void closeBrowser() {
        try {
            if (getDriver() != null) {
                getDriver().quit();
                getDriver().manage().deleteAllCookies();
                removeDriver();
                log.info("Browser closed successfully");
            }
        } catch (Exception e) {
            e.printStackTrace();
            e.getMessage();
            log.error("unable to close browser");
        }
    }

    //Load web_config.properties file
    public base() {

        prop = new Properties();

        try {
            FileInputStream propFile = new FileInputStream(System.getProperty("user.dir") +
                    "/src/main/resources/webconfig.properties");
            prop.load(propFile);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Properties getProp() {
        return prop;
    }


    //generate the current date and time
    public static String generateDateTimeString() {
        Date dateNow = new Date();
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy_hh-mm-ss");
        return dateFormat.format(dateNow).toString();
    }

    //takes screenshot and saves the screenshot in the reports folder
    public void takeScreenshot(String screenshotName) {
        TakesScreenshot screenshot = (TakesScreenshot) driver.get();
        File file = screenshot.getScreenshotAs(OutputType.FILE);
        try {
            FileUtils.copyFile(file, new File("./reports/" + screenshotName + ".png"));
            System.out.println("Screenshot taken");
            log.info("Screenshot taken");
        } catch (Exception e) {
            e.printStackTrace();
            e.getMessage();
            System.out.println("Could not take the screenshot");
            log.info("Could not take the screenshot");
        }
    }

    //generate random supplier
    public String generateRandomSupplier() {
        String SALTCHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        StringBuilder salt = new StringBuilder();
        Random rnd = new Random();
        while (salt.length() < 8) { // length of the random string.
            int index = (int) (rnd.nextFloat() * SALTCHARS.length());
            salt.append(SALTCHARS.charAt(index));
        }
        return salt.toString();

    }

    //generate random letters and numbers which are less than 8 characters
    public String getSaltString() {
        String SALTCHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890";
        StringBuilder salt = new StringBuilder();
        Random rnd = new Random();
        while (salt.length() < 8) { // length of the random string.
            int index = (int) (rnd.nextFloat() * SALTCHARS.length());
            salt.append(SALTCHARS.charAt(index));
        }
        return salt.toString();

    }

    //generate random letters and numbers which are less than 17 characters, used to generate a VIN
    public String generateVin() {
        String SALTCHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890";
        StringBuilder salt = new StringBuilder();
        Random rnd = new Random();
        while (salt.length() < 17) { // length of the random string.
            int index = (int) (rnd.nextFloat() * SALTCHARS.length());
            salt.append(SALTCHARS.charAt(index));
        }
        return salt.toString();

    }

    //generate random username
    public String generateUsername() {
        String SALTCHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        StringBuilder salt = new StringBuilder();
        Random rnd = new Random();
        while (salt.length() < 8) { // length of the random string.
            int index = (int) (rnd.nextFloat() * SALTCHARS.length());
            salt.append(SALTCHARS.charAt(index));
        }
        return salt.toString();

    }

    public static String generateRandomEmail() {

        Random random = new Random();
        int randomNumber = random.nextInt(10000); // Generates a random number up to 9999

        String email = "testuser_" + generateDateTimeString() + "_" + randomNumber + "@standardbank.co.za";
        return email;
    }

    public static void clearAndInput(String elementName, String locator, String value) throws Exception {
        clear(elementName, locator);
        input(elementName, locator, value);
    }


    //generates a random phone number which starts with 27 (so it becomes a valid South African phone number)
    public CharSequence SA_random_phone_number() {

        Random rand = new Random();
        int num1 = 27;
        int num2 = rand.nextInt(743);
        int num3 = rand.nextInt(10000);

        DecimalFormat df3 = new DecimalFormat("000"); // 3 zeros
        DecimalFormat df4 = new DecimalFormat("0000"); // 4 zeros
        String phoneNumber = df3.format(num1) + "-" + df3.format(num2) + "-" + df4.format(num3);
        return phoneNumber;
    }

    //generate random registration numbers
    public String generateRegNumber() {
        String SALTCHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890";
        StringBuilder salt = new StringBuilder();
        Random rnd = new Random();
        while (salt.length() < 8) { // length of the random string.
            int index = (int) (rnd.nextFloat() * SALTCHARS.length());
            salt.append(SALTCHARS.charAt(index));
        }
        return salt.toString();

    }

    public static void navigateTo(String data) throws Exception {
        try {
            driver.get().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.get().navigate().to(data);
        } catch (Exception e) {
            throw new UserDefinedException("<<< Unable to Navigate to " + data + " >>> " + e.getMessage());
        }
    }

    public void switchToChildWindow() {
        parentWindow = driver.get().getWindowHandle();
        Set<String> handles = driver.get().getWindowHandles();
        for (String windowHandle : handles) {
            if (!windowHandle.equals(parentWindow)) {
                driver.get().switchTo().window(windowHandle);
            }
        }
    }

    public void switchToParentWindow() {
        WebDriverWait wait = new WebDriverWait(driver.get(), Duration.ofSeconds(5));
        wait.until(ExpectedConditions.numberOfWindowsToBe(1));
        driver.get().switchTo().window(parentWindow);
    }


    public static void waitForNewWindowAndSwitchToIt(WebDriver driver) throws InterruptedException {
        String cHandle = driver.getWindowHandle();
        String newWindowHandle = null;
        Set<String> allWindowHandles = driver.getWindowHandles();

        //Wait for 20 seconds for the new window and throw exception if not found
        for (int i = 0; i < 20; i++) {
            if (allWindowHandles.size() > 1) {
                for (String allHandlers : allWindowHandles) {
                    if (!allHandlers.equals(cHandle))
                        newWindowHandle = allHandlers;
                }
                driver.switchTo().window(newWindowHandle);
                break;
            } else {
                Thread.sleep(1000);
            }
        }
        if (cHandle == newWindowHandle) {
            throw new RuntimeException(
                    "Time out - No window found");
        }
    }


    public static void click(String UIName, String objTechName) throws Exception {
        try {
            WebDriverWait wait = new WebDriverWait(driver.get(), Duration.ofSeconds(AUT_MAX_WAIT));
            WebElement elementToClick = driver.get().findElement(ObjectMap.getLocator(objTechName));
            wait.until(ExpectedConditions.elementToBeClickable(elementToClick));
            elementToClick.click();
        } catch (Exception e) {
            throw new UserDefinedException("<<< Unable to Click button " + UIName + " >>> " + e.getMessage());
        }
    }

    public static void clear(String UIName, String objTechName) throws Exception {
        try {
            WebDriverWait wait = new WebDriverWait(driver.get(), Duration.ofSeconds(AUT_MAX_WAIT));
            WebElement elementToClick = driver.get().findElement(ObjectMap.getLocator(objTechName));
            wait.until(ExpectedConditions.elementToBeClickable(elementToClick));
            elementToClick.clear();
        } catch (Exception e) {
            throw new UserDefinedException("<<< Unable to Click button " + UIName + " >>> " + e.getMessage());
        }
    }

    public static void click(String UIName, WebElement objTechName) throws Exception {
        try {
            WebDriverWait wait = new WebDriverWait(driver.get(), Duration.ofSeconds(AUT_MAX_WAIT));
            wait.until(ExpectedConditions.elementToBeClickable(objTechName));
            objTechName.click();
        } catch (Exception e) {
            throw new UserDefinedException("<<< Unable to Click button " + UIName + " >>> " + e.getMessage());
        }
    }

    public static void RadioSelect(String UIName, String objTechName) throws Exception {
        try {
            WebDriverWait wait = new WebDriverWait(driver.get(), Duration.ofSeconds(AUT_MAX_WAIT));
            WebElement elementToClick = driver.get().findElement(ObjectMap.getLocator(objTechName));
            wait.until(ExpectedConditions.elementToBeClickable(elementToClick));
            elementToClick.click();
        } catch (Exception e) {
            throw new UserDefinedException("<<< Unable to Click button " + UIName + " >>> " + e.getMessage());
        }
    }

    public static void moveToElement(String UIName, String objTechName) throws Exception {
        try {
            WebDriverWait wait = new WebDriverWait(driver.get(), Duration.ofSeconds(AUT_MAX_WAIT));
            WebElement elementToClick = driver.get().findElement(ObjectMap.getLocator(objTechName));
            Actions builder = new Actions(driver.get());
            wait.until(ExpectedConditions.elementToBeClickable(elementToClick));
            Action mouseOver = builder.moveToElement(elementToClick).build();
            mouseOver.perform();
        } catch (Exception e) {
            throw new UserDefinedException("<<< Unable to Click button " + UIName + " >>> " + e.getMessage());
        }
    }

    public static void checkAlert_Accept() {
        try {
            WebDriverWait wait = new WebDriverWait(driver.get(), Duration.ofSeconds(10));
            wait.until(ExpectedConditions.alertIsPresent());
            Alert alert = driver.get().switchTo().alert();
            alert.accept();
            log.info("Alert is accepted");

        } catch (Exception e) {
            e.printStackTrace();
            e.getMessage();
            log.error("Alert could not be accepted");
        }
    }

    public static void checkAlert_Decline() {
        try {
            WebDriverWait wait = new WebDriverWait(driver.get(), Duration.ofSeconds(10));
            wait.until(ExpectedConditions.alertIsPresent());
            Alert alert = driver.get().switchTo().alert();
            alert.dismiss();
            log.info("Alert is declined");

        } catch (Exception e) {
            e.printStackTrace();
            e.getMessage();
            log.error("Alert could not be declined");
        }
    }

    public static void input(String UIName, String objTechName, String data) throws Exception {
        try {
            WebDriverWait wait = new WebDriverWait(driver.get(), Duration.ofSeconds(AUT_MAX_WAIT));
            WebElement element = driver.get().findElement(ObjectMap.getLocator(objTechName));
            wait.until(ExpectedConditions.visibilityOf(element));
            element.clear();
            element.sendKeys(data);
        } catch (Exception e) {
            throw new UserDefinedException("<<< Unable to Enter '" + data + "' in Field '" + UIName + "' >>> " + e.getMessage());
        }
    }

    public static void select(String UIName, String objTechName, String data) throws Exception {
        try {
            final Select selectBox = new Select(driver.get().findElement(ObjectMap.getLocator(objTechName)));
            selectBox.selectByVisibleText(data);
        } catch (Exception e) {
            throw new UserDefinedException("<<< Unable to Select '" + data + "' in Field '" + UIName + "' >>> " + e.getMessage());
        }
        }

    public static void WaitForPageLoad(int MaxWaitTime) throws Exception {

        if (MaxWaitTime <= 0) {
            MaxWaitTime = AUT_MAX_WAIT;
        }
        Thread.sleep(3000);

        Wait<WebDriver> wait = new FluentWait<WebDriver>(driver.get())
                .withTimeout(Duration.ofSeconds(MaxWaitTime))
                .pollingEvery(Duration.ofSeconds(1))
                .ignoring(Exception.class);

        boolean JqueryExecuted = Boolean.TRUE.equals(wait.until(new Function<WebDriver, Boolean>() {
            public Boolean apply(WebDriver d) {
                return ((JavascriptExecutor) d).executeScript("return jQuery.active").toString().equals("0");
            }
        }));

        boolean JavaScriptExecuted = Boolean.TRUE.equals(wait.until(new Function<WebDriver, Boolean>() {
            public Boolean apply(WebDriver d) {
                return ((JavascriptExecutor) d).executeScript("return document.readyState").toString().equals("complete");
            }
        }));

        if (JqueryExecuted == false || JavaScriptExecuted == false) {
            throw new UserDefinedException("WebPage is taking time to process. Max Wait time for element display " + MaxWaitTime);
        }
    }
    public static void captureEvidence(Scenario result) throws Exception{
        try{
            byte[] screenshotBytes = ((TakesScreenshot) driver.get()).getScreenshotAs(OutputType.BYTES);
            Thread.sleep(2000);
            result.attach(screenshotBytes, "image/png", "screenshot taken");

        }catch(Exception e){
            throw new UserDefinedException("Unable to capture screenshot -- "+e.getMessage());
        }
    }


    public static void uploaddocument(String filename) throws AWTException, IOException{
        WebElement flname=driver.get().findElement(By.name("file"));
        flname.sendKeys((filename).replace("\"", ""));
    }

    public void waitFor(String object, String data) throws Exception{
        try{
            GlobalVariable.bExitTestIteration = true;
            GlobalVariable.bTakeScreenShot = false;
            //****** Check if local variable is used **********
            if (data.length()>2){
                if (data.substring(0, 2).equals("%%")){
                    data = getDictinaryValues(data.substring(2));
                }
            }
            //*************************************************
            if(data.trim().length()>0){
                Thread.sleep(Integer.parseInt(data)*1000);
            }else{
                Thread.sleep(6000);
            }

        }catch(Exception e){
        }
    }

    public static String getDictinaryValues(String Key){

        GlobalVariable.bExitTestIteration = true;
        if (GlobalVariable.GlobalVariableList.containsKey(Key)){
            return GlobalVariable.GlobalVariableList.get(Key).toString();
        }else{
            return "";
        }
    }

    public static void input(String string,
                             String objDealerNameGlobalsearchOrganisationtable) {
        System.out.println("Enter DealerName");



    }
    public static void ClickTable(List<WebElement> table,String tableName,String SearchString)throws Exception{
        int rowVal;
        Thread.sleep(5000);
        rowVal= getTableRowNumber("Check For"+table+"Table",table,SearchString);
        WebElement objItem=table.get(rowVal);
        click(tableName+SearchString,objItem);

    }

    private static int getTableRowNumber(String UIName, List<WebElement> objTableName,String SearchString)throws Exception{
        int rowVal=-1;
        boolean found= false;

        try{
            for (int i=0; i<objTableName.size();i++){
                System.out.print(objTableName.size());
                List<WebElement> objTableValue = objTableName.get(i).findElements(By.tagName("td"));
                for(int td=0;td < objTableValue.size();td++){
                    String data=objTableValue.get(td).getText();
                    if (data.contains(SearchString)) {
                        rowVal=i;
                        found=true;
                        break;
                    }
                }
                if (found==true)
                {
                    break;
                }
            }
        }
        catch(Exception e) {
            throw new UserDefinedException("<<< Unable to Click button " + UIName + " >>> " + e.getMessage());
        }
        return rowVal;
    }
}


