package package1;

import java.util.ArrayList;
import java.util.Iterator;

import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Demo6 
{
	//sending the data to the test() method.
	@DataProvider
	public Iterator<String[]> getData()
	{
		/*sending the data iterator of String[]
		 */
//		String[] names=new String[3];
//		names[0]="wajid";//id 
//		names[1]="sajid";//name
//		names[2]="majid";//city
		
		//adding this array to the array list
		ArrayList<String[]> aNames=new ArrayList<String[]>();
		String[] names= {"1","sajid","gokak"};
		aNames.add(names);
		
		Iterator<String[]> iNames = aNames.iterator();
		
		return iNames;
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
