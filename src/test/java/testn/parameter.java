package testn;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.*;
public class parameter {
	
	@DataProvider(name="mob")
	public Object[][] para() {
		return new Object[][] {{"vivo"}};
		
	}
	static WebDriver dr;
	
	@Test(priority=1,groups="smoke")
	@Parameters("URL")
	public static void browser(@Optional("https://www.flipkart.com/") String urs) {
		WebDriverManager.edgedriver().setup();
		dr= new EdgeDriver();
		
	
		dr.navigate().to(urs);
				}
	
	@Test(priority=2,dataProvider="mob",groups="smoke")
	public void sa(String name) {
		dr.findElement(By.xpath("//input[@type=\"text\"]")).sendKeys(name,Keys.ENTER);
	}

}
