package stepdefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class logindemo {
WebDriver driver;
@Given("open the browser")
public void open_the_browser() {
	driver=new ChromeDriver();
	driver.manage().window().maximize();
}
@Given("google search page is opened")
public void google_search_page_is_opened() {
	driver.navigate().to("https://www.saucedemo.com/");
}
@When("^user enters (.*) and (.*)")
public void user_clicks_standard_user_and_secret_sauce(String username, String password) throws InterruptedException{
	driver.findElement(By.id("user-name")).sendKeys(username);
	Thread.sleep(3000);
	driver.findElement(By.id("password")).sendKeys(password);
	Thread.sleep(3000);
    // Write code here that turns the phrase above into concrete actions
    //throw new io.cucumber.java.PendingException();
}

@When("user clicks on login")
public void user_clicks_on_login() {
    // Write code here that turns the phrase above into concrete actions
   // throw new io.cucumber.java.PendingException();
}

@Then("user is navigated to homepage")
public void user_is_navigated_to_homepage() {
	driver.quit();
    // Write code here that turns the phrase above into concrete actions
    //throw new io.cucumber.java.PendingException();
}


}
