package CHPTER_10;

import org.testng.annotations.Test;

public class AESencrypTest 
{
	@Test
	public void Encrypt_Decrypt_Test() throws Throwable
	{
		String privateKey="Ac03tEam@j!tu_#1";
//		String data="saroj";//for encrypting normal text
		String data="{\"name\":\"saroj\",\"id\":\"234\"}";//for encrypting json body
		
		//encrypying
		EncryptAndDecryptUtility ed=new EncryptAndDecryptUtility();
		System.out.println(ed.encrypt(data, privateKey));
		
		//decrypting
		System.out.println(ed.decrypt("Iz+qA5+tazcKZe5GsRZKODpzEoeXZyEKY8O75TO+nCA=", privateKey));
	}

}
