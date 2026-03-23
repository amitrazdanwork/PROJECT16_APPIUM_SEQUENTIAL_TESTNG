package com.qa.base;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.qa.utils.ConfigUtil;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class BaseTest {

	private AppiumServiceBuilder serviceBuilder;
	private AppiumDriverLocalService service;
	private UiAutomator2Options uioptions;
	public static AndroidDriver driver;
	public static ExtentSparkReporter reporter;
	public static ExtentReports reports;
	String reportName;
	ConfigUtil config;

	@BeforeSuite(alwaysRun = true)
	public void SuiteSetup() {

		System.out.println("Before Suite execution started");
		
		reports = new ExtentReports();

		reportName = new SimpleDateFormat("dd-MM-yyy_hh.mm.ss").format(new Date());

		reporter = new ExtentSparkReporter(
				"C:\\Users\\razda\\eclipse-workspace\\Appium_Practice_New\\AppiumProject1\\Reports\\" + reportName
						+ ".html");

		reports.attachReporter(reporter);

		reports.setSystemInfo("OS", System.getProperty("os.name"));
		reports.setSystemInfo("JAVA VERSION", System.getProperty("java.version"));

	}

	// Code to start the Appium Server programatically. Code to open the AUT
	@BeforeClass(alwaysRun = true)
	public void ClassSetup() throws MalformedURLException {
		System.out.println("Before Class execution started");

		config = new ConfigUtil();

		serviceBuilder = new AppiumServiceBuilder();

		service = serviceBuilder
				.withAppiumJS(new File("C:\\Windows\\System32\\node_modules\\appium\\build\\lib\\main.js"))
				.withIPAddress("127.0.0.1").usingPort(4723).build();
		service.start();

		uioptions = new UiAutomator2Options();
		uioptions.setApp(new File(
				"C:\\Users\\razda\\eclipse-workspace\\Appium_Practice_New\\AppiumProject1\\src\\main\\resources\\ApkFiles\\General-Store.apk")
				.getAbsolutePath());
		uioptions.setDeviceName("Device1");
		uioptions.setUdid("emulator-5554");
		uioptions.setPlatformName("android");
		uioptions.setChromedriverExecutable("C:\\Users\\chromedriver.exe");

		driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"), uioptions);

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		
		
	}

	@AfterClass
	public void ClassTeardown() throws InterruptedException {
		System.out.println("After Class execution started");

		Thread.sleep(Duration.ofSeconds(10));

		driver.quit();
		service.stop();

	}

	@AfterSuite
	public void AfterSetup() throws IOException {

		System.out.println("After Suite execution started");

		
		reports.flush();

		Desktop.getDesktop()
				.browse(new File("C:\\Users\\razda\\eclipse-workspace\\Appium_Practice_New\\AppiumProject1\\Reports\\"
						+ reportName + ".html").toURI());
	}

}
