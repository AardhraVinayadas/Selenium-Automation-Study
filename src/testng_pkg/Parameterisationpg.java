package testng_pkg;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameterisationpg {
	
	@Parameters("Name")
	@Test
	public void testMethod (String Name) {
		
		System.out.println("Fullname  is "+Name );
	}

}
