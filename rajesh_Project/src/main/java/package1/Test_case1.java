package package1;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
public class Test_case1 {
    ChromeDriver ob;
	@BeforeTest
	public void bt()
	{
		WebDriverManager.chromedriver().setup();
        ob = new ChromeDriver();
	    ob.get("https://www.service.nsw.gov.au/transaction/check-motor-vehicle-stamp-duty");
	}
	
	@AfterTest
	public void at()
	{
		ob.quit();
	}
	
	@Test(description="validating webelements")
	public void t1() throws InterruptedException, IOException
	{
		    ob.get("https://www.service.nsw.gov.au/transaction/check-motor-vehicle-stamp-duty");
			// maximising
			ob.manage().window().maximize();
			// using explicit wait
			WebDriverWait w= new WebDriverWait(ob,10);
			//clicking on check online button
			ob.findElementByXPath("//*[@id=\"block-content\"]/article/div[2]/div/div/div[1]/a").click();
			//scrolling down for full view of buttons
			ob.executeScript("window.scrollBy(0,300)");
			// checking visibility of yes button and clicking on yes button
			 WebElement ele = ob.findElementByXPath("//*[@id=\"passenger\"]/label[1]");
			 w.until(ExpectedConditions.visibilityOf(ele));
			 ele.click();
			 // inspecting purchase price text box and sending amount in it
			 ob.findElementById("purchasePrice").sendKeys("3000");
			 // clicking on calculate button
			 ob.findElementByCssSelector("#calcForm > div.button > button.btn.btn-primary").click();
			 // switching to modal popup
			 ob.switchTo().activeElement();
			 Thread.sleep(2000);
			 // inspecting modal dialog box and its elements
			 WebElement modalContainer = ob.findElement(By.className("modal-dialog"));
			 //accessing the body 
			 WebElement modalContentBody = modalContainer.findElement(By.xpath(".//div[@class='modal-body']"));
			 String expected_text ="Motor vehicle registration\n"
			     		+ "Details entered:\n"
			     		+ "Is this registration for a passenger vehicle? Yes\n"
			     		+ "Purchase price or value $3,000.00\n"
			     		+ "Result:\n"
			     		+ "Duty payable $90.00\n"
			     		+ "Note: All amounts are in Australian dollars.\n"
			     		+ "If you need help using this calculator, contact us.";
			  // using hard asserts to check the modal dialog box contents 
			  Assert.assertEquals(modalContentBody.getText().trim(), expected_text.trim());
			  Thread.sleep(2000);
			  // clicking on close button
			   WebElement footer = modalContainer.findElement(By.xpath(".//div[@class='modal-footer']"));
			   WebElement closebutton = footer.findElement(By.xpath(".//button[contains(text(),'Close')]"));
			  closebutton.click();
	}
}
