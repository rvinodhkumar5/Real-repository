package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Demo1 {
	@Test
	public void swiggy() {
		Reporter.log("hello swiggy", true);
	}
	@Test
	public void zomato() {
		Reporter.log("hello zomato", true);
	}
	@Test
	public void bigbasket() {
		Reporter.log("hello bigbasket", true);
	}
	@Test
	public void dominos() {
		Reporter.log("hello dominos", true);
	}
	@Test
	public void pizzahut() {
		Reporter.log("hello pizzahut", true);
	}

}
