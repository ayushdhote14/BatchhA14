package com.crm.listeners;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ScreenshotsListeners extends BaseClassDws implements ITestListener{
	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("onTestStart");
	}
	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("onTestSuccess");
	}
	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("onTestFaliure");
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		TakesScreenshot ts = (TakesScreenshot)driver;
		String date = LocalDateTime.now().toString().replaceAll(":", "-");
		File from = ts.getScreenshotAs(OutputType.FILE);
		File to = new File(".\\src\\test\\resources\\Screenshot"+date+".png");
		try {
			FileHandler.copy(from, to);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("onTestSkipped");
	}
	@Override
	public void onStart(ITestContext context) {
		System.out.println("onStart");
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("onFinish");
	}	
}
