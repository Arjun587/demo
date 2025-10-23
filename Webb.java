package web;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Webb {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver=new FirefoxDriver();
driver.manage().window().maximize();
//driver.manage().window().minimize();
//driver.close();
driver.get("https://www.netflix.com/in/login");
driver.navigate().to("https://www.netflix.com/in/login");
//driver.quit();
driver.navigate().back();
driver.navigate().forward();
String url=driver.getCurrentUrl();
System.out.println(url);
driver.getTitle();
String Title=driver.getTitle();
System.out.println(Title);
	}

}
