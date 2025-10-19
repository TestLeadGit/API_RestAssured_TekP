package com.backendTesting;

public class methodChaining_with_sameClassObject_returning 
{
	//here modifier is non-static so in runner class need to create object to access
	public  methodChaining_with_sameClassObject_returning a()
	{
		System.out.println("execute mtd a");
		return new methodChaining_with_sameClassObject_returning();
	}
	
	public  methodChaining_with_sameClassObject_returning b()
	{
		System.out.println("execute mtd b");
		return new methodChaining_with_sameClassObject_returning();
	}
	
	public  methodChaining_with_sameClassObject_returning c()
	{
		System.out.println("execute mtd c");
		return new methodChaining_with_sameClassObject_returning();
	}

	

}
