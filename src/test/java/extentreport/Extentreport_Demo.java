package extentreport;



import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;


//import org.junit.AfterClass;
//import org.junit.BeforeClass;
//import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Extentreport_Demo {
static ExtentReports extent;
static ExtentSparkReporter spark;

@BeforeClass
public void starttest() {
	extent=new ExtentReports();
	spark=new ExtentSparkReporter("target/spark.html");
}
@Test
public void extenttest() {
	spark.config().setTheme(Theme.STANDARD);
	spark.config().setDocumentTitle("AutomationReport");
	spark.config().setReportName("ReportDemo");
	extent.attachReporter(spark);
	
	ExtentTest test=extent.createTest("Login test").assignAuthor("Puji").assignCategory("Google");
			test.pass("Login Test Successful");
	test.info("url loaded");
	test.pass("login test completed successfully");
	
	ExtentTest test1=extent.createTest("HomePage test").assignAuthor("Puji").assignCategory("Chrome");
			test1.pass("HomePage Successful");
	test1.info("value entered");
	test1.pass("HomePage test fails");
	
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.google.co.in");
	if(driver.getTitle().equals("Google"))
	{
		test.log(Status.PASS,"Navigated to the specified URL");
	}
	else
	{
		test.log(Status.FAIL,"Test Failed");
	}
driver.quit();
}
@AfterClass
public void teardown() {
	extent.flush();
}
}
