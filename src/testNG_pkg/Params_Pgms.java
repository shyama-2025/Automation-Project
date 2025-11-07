package testNG_pkg;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Params_Pgms
{
    @Parameters("s")
	@Test
	public void display(String s)
	{
		System.out.println("Value of s is : "+s);
	}

}
