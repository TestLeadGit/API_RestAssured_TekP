package com.sample.serializatin$deserialization;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.ObjectInputStream;

public class run2_deserialization 
{
	public static void main(String[]args) throws Throwable
	{
		FileInputStream fis=new FileInputStream("./game.txt");//get the text file where we have binary data
		ObjectInputStream obj_input=new ObjectInputStream(fis);//use this class & pass object of fis so it will use deserilization method readObject();
		NFSGame game = (NFSGame)obj_input.readObject();//it will  convert from binary to java object
		System.out.println(game.life);
		System.out.println(game.level);
		System.out.println(game.score);
		System.out.println(game.Name);
	}

}
