package junitpkg;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

import org.junit.Test;

public class Responsecode_pgm {

	String url="https://www.google.com/";
	@Test
	public void linktext() throws Exception {
		URI ob=new URI(url);
		URL link=ob.toURL();
		HttpURLConnection con=(HttpURLConnection)link.openConnection();
		
		int respcode=con.getResponseCode();
		System.out.println("Response code "+respcode);
		
	}
		
}
