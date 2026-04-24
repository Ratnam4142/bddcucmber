package StepDefinition;

import CucumberBaseClass.CucumberBaseclass;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import locators.Locators;

public class loginfunc extends CucumberBaseclass{
	
	@Given("launch the browser and open the application")
	public void launch_the_browser_and_open_the_application() {
	  installation();
	}

	@When("user enter the username {string}")
	public void user_enter_the_username(String string) throws Exception {
	   Locators.username(string);
	}

	@And("user enter the password {string}")
	public void user_enter_the_password(String string) throws Exception {
	   Locators.password(string);
	}

	@Then("user click on the login button")
	public void user_click_on_the_login_button() throws Exception {
	    Locators.loginButton();
	}

}
