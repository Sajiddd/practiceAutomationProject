package package1;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Demo2 {

	/* Invocation Count: is used to run the test method multiple times
	 * each iteration of method will say test as pass or fail.
	 */
	
//	@Test
//	public void testA()
//	{
//		/* for loop will run the code for 10 times but shows status as pass
//		 * only once.
//		 */
//		for(int i=0;i<10;i++)
//		{
//			Reporter.log("iteration "+i,true);
//		}
//	}
	
	@Test(invocationCount = 5)
	public void testA()
	{
		/* invocationCount will run the test method multiple times 
		 * for each iteration it says pass or fail.
		 */
			Reporter.log("test A",true);
	}
}
