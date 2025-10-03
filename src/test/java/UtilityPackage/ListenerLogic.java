package UtilityPackage;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;

import Packagename.AmazonProject.BaseClass;

public class ListenerLogic implements ITestListener 


{
	
	
	
	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSuccess(result);
		
		String simpleClassNamePass = result.getTestClass().getRealClass().getSimpleName();
		
		try {
			ScreenShots ("C:\\Users\\chock\\eclipse-workspace\\AmazonProject\\src\\test\\java\\ScreenShotsofPass\\"+simpleClassNamePass+"_"+Dateforscreenshot.newTime+".png") ;
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailure(result);
		
		
		String simpleClassNamefail = result.getTestClass().getRealClass().getSimpleName();
		try {
			ScreenShots("C:\\Users\\chock\\eclipse-workspace\\AmazonProject\\src\\test\\java\\ScreenShotsofPass\\"+simpleClassNamefail+""+Dateforscreenshot.newTime+".png") ;
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	
	
     public static void ScreenShots (String dest)throws IOException
	
	{
		
		
		TakesScreenshot ts = (TakesScreenshot) BaseClass.driver ;
	
		
		File srcfile = ts.getScreenshotAs(OutputType.FILE) ;
		

		
		File DestFile = new File(dest) ;
		
		FileHandler.copy(srcfile, DestFile);
	}




	
	
	

	
	

	
	

	
}
