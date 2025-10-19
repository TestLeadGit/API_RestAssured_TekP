package Sample_Package;

import org.testng.annotations.Test;

import com.backendTesting.methodChaining_with_sameClassObject_returning;

public class methodChaining_with_sameClassObject_returning_Runner 
{
	@Test
	public void CheckMethodChainingWithSameClassObject()
	{
		methodChaining_with_sameClassObject_returning m=new methodChaining_with_sameClassObject_returning();
		m.a().b().c();
	}
	
	/*
	 * NOTE:When Methods in other package becomes static and we do static import
	 * like below no need to create object and also class name while calling methods
	 * directly we can access
	 */
	//     a().b().c();

}
