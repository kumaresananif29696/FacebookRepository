package com.base;

import java.awt.Desktop.Action;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.SelectableChannel;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.MoveTargetOutOfBoundsException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SampleBase {

	public static WebDriver driver;
	public static Actions actions;

	public static void launchBrowser() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
	}

	public static void loadUrl(String url) {
		driver.get(url);
	}

	public static void maxScreen() {
		driver.manage().window().maximize();
	}

	public static void urlGet() {
		String Url = driver.getCurrentUrl();
		System.out.println(Url);
	}

	public static void titleGet() {
		String tt = driver.getTitle();
		System.out.println(tt);
	}

	public static void pageClose() {
		driver.close();
	}

	public static void fill(WebElement e, String S) {
		e.sendKeys(S);
	}

	public static void elementClick(WebElement e) {
		e.click();
	}

	public static void attriGet(WebElement e) {
		String attribute = e.getAttribute("placeholder");
		System.out.println(attribute);
	}

	public static void textGetMet(WebElement e) {

		String txt = e.getText();
		System.out.println(txt);
	}

	public static void slpthrd() throws InterruptedException {
		Thread.sleep(5000);
	}

	public void moveToElement(WebElement e) {
		actions.moveToElement(e).build().perform();
	}

	public void clickElement(WebElement e) {
		actions.moveToElement(e).click().build().perform();
	}

	public void dragAndDrop(WebElement source, WebElement target) {

		actions.dragAndDrop(source, target).build().perform();
	}

	public void waitForElementToBeClickable(WebElement element, int timeoutInSeconds) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));

		wait.until(ExpectedConditions.elementToBeClickable(element));

	}

	public static void dropDown(WebElement e, int i)
	
	{
		Select s = new Select(e);
		boolean b = s.isMultiple();
		System.out.println(b);
		
		s.selectByIndex(i);
		List<WebElement> allopt = s.getOptions();
		System.out.println(allopt.size());
		WebElement opt = allopt.get(i);
		System.out.println(opt.getText());
		}
	
	public static void screenShot(String file) throws IOException

	{
		TakesScreenshot t = (TakesScreenshot) driver;

		File Source = t.getScreenshotAs(OutputType.FILE);

		File des = new File("C:\\Users\\Administrator\\eclipse-workspace\\ExampleMaven11am\\Screenshot\\Login.png");

		FileUtils.copyFile(Source, des);

	}
	public static void excelRead(int rowNo,int cellNo) throws IOException 
	{
		String value;
		//to read excel path
				File f = new File("C:\\Users\\Administrator\\eclipse-workspace\\ExampleMaven11am\\Excel\\Datadrive.xlsx");
				
				// to read a file
				FileInputStream fis = new FileInputStream(f);
				
				// exact file format to read
				Workbook w = new XSSFWorkbook(fis);
				
				Sheet s = w.getSheetAt(1);
				//w.getSheet("Data");
//				Row r = s.getRow(2);
//				Cell c = r.getCell(1);
				
				for (int i = 0; i <s.getPhysicalNumberOfRows(); i++) {
				     Row r = s.getRow(rowNo);
				     
				     for (int j = 0; j <r.getPhysicalNumberOfCells(); j++) {
				    	 Cell c = r.getCell(cellNo);
				    	 //System.out.println(c);
				    	 
				    	 int cellType = c.getCellType();
				    	 if(cellType==1)
				    	 {
				    		 String value1 = c.getStringCellValue();
				    		 System.out.println(value1);
				    	 }
				    	 else if(DateUtil.isCellDateFormatted(c)) 
				    	 {
				    		 Date dd = c.getDateCellValue();
				    		 SimpleDateFormat s1 = new SimpleDateFormat("DD-MM-YYYY");
				    		 String value1 = s1.format(dd);
				    		 System.out.println(value1);
				    	 } 
				    	 else 
				    	 {
				    		double number = c.getNumericCellValue();
				    		long l = (long) number;
				    		String value1 = String.valueOf(l);
				    		System.out.println(value1);
			    		
				    		 
				    	 }
				     }
				}
	}
}


