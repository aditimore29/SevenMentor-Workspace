package Selenium_Basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsSelectedMethod {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.letskodeit.com/practice");
        WebElement check=driver.findElement(By.xpath("//input[@id='benzradio']"));
        System.out.println(check.isSelected());
//        driver.findElement(By.xpath("//input[@id='benzradio']")).isSelected();
        check.click();
        System.out.println(check.isSelected());
        Thread.sleep(1000);
        
        driver.close();
    }

}