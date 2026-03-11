package package1;

import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Demo4 
{
	//sending the data to the test() method.
	@DataProvider
	public String[][] getData()
	{
		/*sending the data using two dimensional array
		 */
		String[][] names=new String[2][2];
		names[0][0]="Arjun";
		names[0][1]="1";
		names[1][0]="bhanu";
		names[1][1]="2";
		
		return names;
	}
	
	/* assume that we have to send email message to different users.
	 * with different names.
	 * Note: number of rows in data will decide the how many times
	 * the test method will run. 
	 * number of columns will decide how many arguments test method should receive.
	 */
	
	@Test(dataProvider = "getData")//receiving the data from getData() using data dataProvider
	public void testA(String userName,String id)
	{
		Reporter.log("send email to: "+userName+" "+id,true);
		Reporter.log("click on send ",true);
		
	}
}
