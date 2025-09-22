package stepdefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;


public class Launchsteps {
	public static WebDriver driver;
	
	  @Given("user launches the browser")
	    public void user_launches_the_browser() throws InterruptedException {
		  //WebDriverManager.chromedriver().setup();
		  driver = new ChromeDriver();
//	        driver.get("https://webdriveruniversity.com/Contact-Us/contactus.html");
//	        driver.manage().window().maximize();
//	        driver.findElement(By.name("first_name")).sendKeys("test");
	        //launchBrowser();
		  driver.get("https://www.amazon.in/");
		  Thread.sleep(2000);    
		  driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("ind");
	        
	        //id & tagname - https://webdriveruniversity.com/Login-Portal/index.html [text,button]
	        //linktext & partial link text Master Generative AI for Software Testing
	    }

	    @Then("user should land on WebDriver University homepage")
	    public void user_should_land_on_homepage() {
	        System.out.println("Title: " + driver.getTitle());
	    }

}
