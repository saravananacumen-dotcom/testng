package testn;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.*;

public class browerlaunch {
static WebDriver r;
    @Test(groups="smoke")
    public  void browser() {
        WebDriverManager.edgedriver().setup();
    	WebDriver r=new EdgeDriver();
    	
    	String ur="https://demo.guru99.com/test/guru99home/";
		r.navigate().to(ur);
		r.manage().window();
    }
}
