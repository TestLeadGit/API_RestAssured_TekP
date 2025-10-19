package com.sample.serializatin$deserialization;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class NFSGame implements Serializable
{
	int level;
	String Name;
	int life;
	long score;
	
	
	public NFSGame(int level, String name, int life, long score) {
		super();
		this.level = level;
		Name = name;
		this.life = life;
		this.score = score;
	}
	
	
}


public class run1_serialization {

	public static void main(String[] args) throws Throwable 
	{
		NFSGame game=new NFSGame(14,"Saroj", 5, 75000);//here we create object with values for variables
		FileOutputStream fos=new FileOutputStream("./game.txt");//here we make java representational object of physical file which will store the data of variables
		ObjectOutputStream obj_out=new ObjectOutputStream(fos);//here we create object of the given class for storing object
		obj_out.writeObject(game);//here we converting to binary data

	}

}
