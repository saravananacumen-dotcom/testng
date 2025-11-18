package testn;

import org.testng.annotations.*;

public class prority {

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
	
	@Test(priority=2)
	public void sa() {
		System.out.println("metod 1 ");
	}
	@Test(priority=1)
	public void sara() {
		System.out.println("metod 2 ");
	}

	@Test(priority=2)
	public void sarava() {
		System.out.println("metod 3 ");
	}
	@Test(priority=5)
	public void saravana() {
		System.out.println("metod 5 ");
	}
	@Test(priority=4)
	public void saravanan() {
		System.out.println("metod 4");
	}
}
