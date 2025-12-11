package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Enabled {
	@Test(enabled = false)
	public void hello() {
		Reporter.log("hello",true);
	}
	@Test
	public void helloGoodMorning() {
		Reporter.log("helloGoodMorning",true);
	}
	@Test
	public void helloGoodAfternoon() {
		Reporter.log("helloGoodAfternoon",true);
	}
	@Test(enabled = false)
	public void helloGoodEvening() {
		Reporter.log("helloGoodEvening",true);
	}
	@Test
	public void helloGoodNight() {
		Reporter.log("helloGoodNight",true);
	}
	

}
