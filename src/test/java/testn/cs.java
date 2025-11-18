package testn;


import org.testng.annotations.*;
public class cs {

	static long sti;
	@BeforeClass 
	public static void browser() {
		System.out.println("browser launch");
	}
	
	@AfterClass
	public static void browserquit() {
		System.out.println("browser quit");
	}
	@BeforeMethod
	public void bfTime() {
    	sti=System.currentTimeMillis();
    }
	   @AfterMethod
	    public void afTime() {
	    	long en=System.currentTimeMillis();
	    	System.out.println("current time "+(sti-en));
	    }
	
	@Test
	public void sa() {
		System.out.println("metod 1 ");
	}
	@Test
	public void sara() {
		System.out.println("metod 1 ");
	}
}
