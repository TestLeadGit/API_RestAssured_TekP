package Sample_Package;

import org.testng.annotations.Test;

import com.backendTesting.methodChaining;

public class methodChainingRunner_with_void 
{
	@Test
	public void sampleMethodChainingWithVoid()
	{
		methodChaining m=new methodChaining();
		m.a();
		m.b();
		m.c();
	}

}
