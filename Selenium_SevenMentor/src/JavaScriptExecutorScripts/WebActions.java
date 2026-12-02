package JavaScriptExecutorScripts;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebActions {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.letskodeit.com/practice");
		WebElement radioButton = driver.findElement(By.id("benzradio"));
		Thread.sleep(1000);
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();",radioButton);
		Thread.sleep(1000);

		WebElement TextBox = driver.findElement(By.id("autosuggest"));
		js.executeScript("arguments[0].value='Java';", TextBox);
		Thread.sleep(1000);

		js.executeAsyncScript("window.scrollBy(0,7000);");
		

        WebElement ele4 = driver.findElement(By.xpath("//*[@id=\"page\"]/div[2]/div[2]/div/div/div/div/h1"));
        
        js.executeScript("arguments[0].scrollIntoView();",ele4);
    
        @Nullable
        Object title = js.executeScript("return document.title;");

        System.out.println(title);
        Thread.sleep(1000);
        js.executeScript("history.go(0)");
		
	}

}
