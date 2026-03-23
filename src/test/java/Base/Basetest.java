package Base;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Basetest {

	public WebDriver driver;
	public WebDriverWait wait;

	private static final String BASE_URL = "https://www.saucedemo.com/";
	private static final String SCREENSHOT_DIR = "test-output/screenshots";
	private static final String REPORT_PATH = "test-output/ExtentReport.html";

	private static ExtentReports extent;
	private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

	@BeforeSuite
	public void setUpExtentReport() {
		ExtentSparkReporter spark = new ExtentSparkReporter(REPORT_PATH);
		extent = new ExtentReports();
		extent.attachReporter(spark);
	}

	@AfterSuite
	public void tearDownExtentReport() {
		if (extent != null) {
			extent.flush();
		}
	}

	@BeforeMethod
	public void init(Method method) {
		WebDriverManager.chromedriver().setup();

		ChromeOptions options = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("credentials_enable_service", false);
		prefs.put("profile.password_manager_enabled", false);
		prefs.put("profile.default_content_setting_values.notifications", 2);
		options.setExperimentalOption("prefs", prefs);
		options.addArguments("--incognito");

		driver = new ChromeDriver(options);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		driver.manage().window().maximize();
		driver.get(BASE_URL);

		// Create Extent test for this test method
		if (extent != null) {
			ExtentTest extentTest = extent.createTest(method.getName());
			test.set(extentTest);
		}
	}

	@AfterMethod
	public void tearDown(ITestResult result) throws IOException {
		String statusLabel;
		Status status;
		switch (result.getStatus()) {
		case ITestResult.SUCCESS:
			statusLabel = "PASS";
			status = Status.PASS;
			break;
		case ITestResult.FAILURE:
			statusLabel = "FAIL";
			status = Status.FAIL;
			break;
		case ITestResult.SKIP:
			statusLabel = "SKIP";
			status = Status.SKIP;
			break;
		default:
			statusLabel = "UNKNOWN";
			status = Status.WARNING;
		}

		String screenshotPath = takeScreenshot(driver, result.getName() + "_" + statusLabel);
		System.out.println("Screenshot saved at: " + screenshotPath);

		ExtentTest extentTest = test.get();
		if (extentTest != null) {
			switch (result.getStatus()) {
			case ITestResult.SUCCESS:
				extentTest.log(status, "Test passed");
				extentTest.addScreenCaptureFromPath(screenshotPath);
				break;
			case ITestResult.FAILURE:
				extentTest.log(status, "Test failed");
				if (result.getThrowable() != null) {
					extentTest.fail(result.getThrowable());
				}
				extentTest.addScreenCaptureFromPath(screenshotPath);
				break;
			case ITestResult.SKIP:
				extentTest.log(status, "Test skipped");
				extentTest.addScreenCaptureFromPath(screenshotPath);
				break;
			default:
				extentTest.log(status, "Test finished with status: " + statusLabel);
				extentTest.addScreenCaptureFromPath(screenshotPath);
			}
		}

		driver.quit();
	}

	protected ExtentTest getExtentTest() {
		return test.get();
	}

	protected void logAssertionSuccess(String message) {
		System.out.println(message);
		ExtentTest extentTest = getExtentTest();
		if (extentTest != null) {
			extentTest.info(message);
		}
	}

	private String takeScreenshot(WebDriver driver, String testName) throws IOException {
		File screenshotDir = new File(SCREENSHOT_DIR);
		if (!screenshotDir.exists()) {
			screenshotDir.mkdirs();
		}
		String fileName = testName + "_" + System.currentTimeMillis() + ".png";
		File destFile = new File(screenshotDir, fileName);
		File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(srcFile, destFile);
		return destFile.getAbsolutePath();
	}
}
