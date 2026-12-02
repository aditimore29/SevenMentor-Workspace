package Browser_Window_HandleMethods;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Set_Get_WindowSize {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver=new ChromeDriver();
		driver.get("https://in.bookmyshow.com/explore/home/kochi");
		System.out.println(driver.manage().window().getSize());
		
		Thread.sleep(1000);

		Dimension d=new Dimension(2000, 2000);
		driver.manage().window().setSize(d);
		driver.close();
	}

}
