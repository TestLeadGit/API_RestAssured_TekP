package CHPTER_10;

import org.testng.annotations.Test;
import java.util.*;

public class Enode_And_Decode_Testing 
{
	//Sample program to do encoding & decoding
	@Test
	public void getEnode_Decode_Test()
	{
		String encodeData=new String(Base64.getEncoder().encode("ABC".getBytes()));
		System.out.println(encodeData);
		
		String decodeData=new String(Base64.getDecoder().decode(encodeData.getBytes()));
		System.out.println(decodeData);
	}

}

 class Enode_And_Decode_Testing_With_NinzaHRM 
{
	//Sample program to do encoding & decoding
	@Test
	public void Enode_And_Decode_Testing_With_NinzaHRM()
	{
		String encodeData=new String(Base64.getEncoder().encode("rmgyantr:rmgy@9999".getBytes()));
		System.out.println(encodeData);
		
		String decodeData=new String(Base64.getDecoder().decode(encodeData.getBytes()));
		System.out.println(decodeData);
	}

}
