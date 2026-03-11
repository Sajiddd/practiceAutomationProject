package package1;

import org.testng.Reporter;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Demo1 
{
//	//Receiving the arguments in test method, sent from testNG suite.xml
//	@Parameters("city")
//	@Test
//	public void testA(String city)
//	{
//		Reporter.log("argument received from testNG.xml is "+city,true);
//	}
	
	//Receiving multiple arguments in test method, sent from testNG suite.xml
		@Parameters({"city","studentName"})
		@Test
		public void testA(String city, String studentName)
		{
			Reporter.log("argument received from testNG.xml is "+city,true);
			Reporter.log("argument received from testNG.xml is "+studentName,true);
		}
}
