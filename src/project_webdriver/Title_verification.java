package project_webdriver;


import org.openqa.selenium.chrome.ChromeDriver;

public class Title_verification {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver ();
		driver.get("https://www.google.com/");
		String expTitle ="Google";
		String ActTitle = driver.getTitle();
		System.out.println(ActTitle);
		
		if (expTitle.equalsIgnoreCase(ActTitle)) {
			
			System.out.println("Pass");
		}
		else { 
			System.out.println("Fail");
		}
		
		driver.close();

	}

}
