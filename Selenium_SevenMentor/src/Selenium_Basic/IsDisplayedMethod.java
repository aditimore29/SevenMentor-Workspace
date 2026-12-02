package Selenium_Basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class IsDisplayedMethod {

    public static void main(String[] args) throws InterruptedException {
       WebDriver driver=new ChromeDriver();
       driver.manage().window().maximize();
       driver.get("https://www.letskodeit.com/practice");
       WebElement isDisplay= driver.findElement(By.xpath("//input[@id='displayed-text']"));
       driver.findElement(By.xpath("//input[@id=\"hide-textbox\"]")).click();
       System.out.println(isDisplay.isDisplayed());
        driver.findElement(By.xpath("//input[@id=\"show-textbox\"]")).click();
        System.out.println(isDisplay.isDisplayed());
        driver.close();
    }

}
