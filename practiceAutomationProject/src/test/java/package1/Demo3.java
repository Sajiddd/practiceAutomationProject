package package1;

import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Demo3 
{
	/* Data provider Annotation:
	 *  Data provider is improved version of invocationCount,
	 * it is used run the test method multiple times with different data.
	 * 
	 * 
	 * using @DataProvider annotation develop a method called getData()
	 * this method now acts as a DataProvider.
	 * 
	 * receive the data in test method 
	 * by specifying the dataProvider="getData" method name.
	 * 
	 *
	 */
	
	//sending the data to the test() method.
	@DataProvider
	public String[] getData()
	{
		/* we can send the data from getData() to test() method
		 * in three ways
		 * 1. using one dimensional array
		 * 2. using two dimensional array
		 * 3. using iteratorString[]
		 * 
		 */
		String[] names=new String[3];
		names[0]="sajid";
		names[1]="ali";
		names[2]="nadaf";
		
		return names;
	}
	
	/* assume that we have to send email message to different users.
	 * with different names.
	 */
	
	@Test(dataProvider = "getData")//receiving the data from getData() using data dataProvider
	public void testA(String userName)
	{
		Reporter.log("send email to: "+userName,true);
		Reporter.log("click on send ",true);
		
	}
}
