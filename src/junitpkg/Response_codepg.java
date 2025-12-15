package junitpkg;





import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;

import org.junit.Test;

public class Response_codepg {
	
	
	String link = "https://www.facebook.com/";
	
	
	@Test
	public void responseCode () throws Exception {
		
		URI ob  =  new URI (link);
		HttpURLConnection con = (HttpURLConnection)ob.toURL().openConnection(); //type casting
		int Rcode= con.getResponseCode();
		
		
		if (Rcode == 200) {
			System.out.println(link+"-----> is successful");
		}
		else if (Rcode ==404) {
			
			System.out.println("Broken link");
		}
		else {
			System.out.println("Others link");
		}
		
//		type casting 
//		float f =0.5f;
//		double d = (double)f;

	}

}
