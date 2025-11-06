package stepDefinitions;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginTest {
	
	WebDriver driver = null;
	
	@Given("I want to launch the browser")
	public void i_want_to_launch_the_browser() {
		ChromeOptions opt = new ChromeOptions();
		//to disable change password pop up 
		 Map<String, Object> prefs = new HashMap<String, Object>();
	        prefs.put("profile.password_manager_leak_detection", false);
	        opt.setExperimentalOption("prefs", prefs); 
	 driver = new ChromeDriver(opt);
	}
	@Given("I want to load the URL")
	public void i_want_to_load_the_url() {
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//login
		driver.get("http://49.249.28.218:8098/");
	}
	@When("Login page is displayed, enter valid un and pwd")
	public void login_page_is_displayed_enter_valid_un_and_pwd() {
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("rmgyantra");
		driver.findElement(By.xpath("//input[@id='inputPassword']")).sendKeys("rmgy@9999");
	}
	@When("click on login button")
	public void click_on_login_button() {
		
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	}
	@Then("Validate home page")
	public void validate_home_page() {
		
		System.out.println("validation done");


	}

}
