package Sample_Package;

import org.testng.annotations.Test;

import com.backendTesting.A;
import static com.backendTesting.A.*;



public class Runner_A 
{
	@Test
	public void SampleTest()
	{
		//NORMAL WAY(LOOK LINE 5 IMPORT STATEMENT)
		
		A.a();//==>here through normal way we are accessing static methods using className.methodName() Where import statement is "import com.backendTesting.A;" 
		A.b();
		A.c();
		
		//STATIC IMPORT WAY(LOOK LINE 6 IMPORT STATEMENT)
	    a();//==>here through static import way we are accessing static methods using methodName() only Where import statement is "import static com.backendTesting.A.*;" 
		b();
		c();
	}

}
