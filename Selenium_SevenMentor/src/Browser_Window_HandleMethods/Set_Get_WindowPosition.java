package Browser_Window_HandleMethods;


import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Set_Get_WindowPosition {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://in.bookmyshow.com/explore/home/kochi");
		 System.out.println(driver.manage().window().getPosition());
		 
		 Point p=new Point(200, 200);
		 Thread.sleep(1000);
		 driver.manage().window().setPosition(p);
		 driver.close();
	}

}
