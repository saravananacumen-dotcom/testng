package testn;


import org.testng.annotations.*;
public class enab {
	static long sti;
	
@BeforeClass
public static void browser() {
	System.out.println("browser launced");
}

@AfterClass
public static void browserquit() {
	System.out.println("browser close");
}


@BeforeMethod
public static void time() {
	sti=System.currentTimeMillis();
	System.out.println("browser launced");
}

@Test(priority=1, enabled=false)
public void sara() {
	System.out.println("method 1");
}
@Test(priority=2,invocationCount=2)
public void saravana() {
	System.out.println("method 1");
}
}
