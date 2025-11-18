package testn;

import org.testng.annotations.*;
public class grp {

//	include
	@Test(priority=2,groups="smoke")
	public void sara() {
		System.out.println("group 1");
	}
	@Test(priority=1,groups="smoke")
	public void saravana() {
		System.out.println("group 2");
	}
	@Test(priority=3,groups="smoke")
	public void saravanan() {
		System.out.println("group 3 ");
	}
	
//	exclude
	@Test(priority=3,groups="uv")
	public void suba() {
		System.out.println("group 3 ");
	}
	@Test(priority=3,groups="uv")
	public void subasaravanan() {
		System.out.println("group 3 ");
	}
}
