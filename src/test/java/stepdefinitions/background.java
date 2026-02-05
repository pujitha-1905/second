package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class background {
	@Given("user is on saucedemoLogin page {string}")
	public void user_is_on_saucedemo_login_page(String string) {
	    // Write code here that turns the phrase above into concrete actions
	    //throw new io.cucumber.java.PendingException();
	}

	@Then("user should be able to login sucessfully and new page opened")
	public void user_should_be_able_to_login_sucessfully_and_new_page_opened() {
	    // Write code here that turns the phrase above into concrete actions
	   // throw new io.cucumber.java.PendingException();
	}

	@Then("user should not be able to login")
	public void user_should_not_be_able_to_login() {
	    // Write code here that turns the phrase above into concrete actions
	  //  throw new io.cucumber.java.PendingException();
	}

}
