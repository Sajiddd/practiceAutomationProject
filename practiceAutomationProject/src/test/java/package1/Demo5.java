package package1;

import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Demo5 
{
	//sending the data to the test() method.
	@DataProvider
	public String[][] getData()
	{
		/*sending the data using two dimensional array
		 */
		String[][] names=new String[3][3];
		names[0][0]="1";//id 
		
		
		names[0][1]="sajid";//name
		names[0][2]="gokak";//city
		
		names[1][0]="2";//id 
		names[1][1]="wajid";//name
		names[1][2]="bangalore";//city
		
		names[2][0]="3";//id 
		names[2][1]="majid";//name
		names[2][2]="belgaum";//city
		
		return names;
	}
	
	/* assume that we have to send email message to different users.
	 * with different names.
	 * Note: number of rows in data will decide the how many times
	 * the test method will run. 
	 * number of columns will decide how many arguments test method should receive.
	 */
	
	@Test(dataProvider = "getData")//receiving the data from getData() using data dataProvider
	public void testA(String id,String name,String city)
	{
		Reporter.log("send email to: "+id+" "+name+" "+city,true);
		Reporter.log("click on send ",true);
		
	}
}
