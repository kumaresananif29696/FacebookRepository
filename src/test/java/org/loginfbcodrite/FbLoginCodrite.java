package org.loginfbcodrite;

import org.fbloginpagepojo.LoginPojo;
import org.openqa.selenium.WebElement;

import com.base.SampleBase;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class FbLoginCodrite extends SampleBase{
	
	@Given("Launch browser and max screen")
	public void launch_browser_and_max_screen() {
	    
		launchBrowser();
		maxScreen();
	}

	@When("Launch URL")
	public void launch_URL() {
	    loadUrl("https://www.facebook.com/");
	}

	@When("Enter Username")
	public void enter_Username() {
	    LoginPojo l= new LoginPojo();
	    WebElement User = l.getUsername();
	    fill(User, "Kumaresananif29696");
	}

	@When("Enter Password")
	public void enter_Password() {
		LoginPojo l= new LoginPojo();
	    WebElement pass = l.getPassword();
	    fill(pass, "1234");
	}

	@When("Login Click")
	public void login_Click() {
		LoginPojo l= new LoginPojo();
		WebElement button = l.getButtonlogin();
		elementClick(button);
	}

	@Then("Close Browser")
	public void close_Browser() {
		//pageClose();
	}

}
