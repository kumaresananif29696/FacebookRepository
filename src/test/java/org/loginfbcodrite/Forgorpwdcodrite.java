package org.loginfbcodrite;

import org.fbloginpagepojo.LoginPojo;
import org.openqa.selenium.WebElement;

import com.base.SampleBase;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Forgorpwdcodrite extends SampleBase{
	
	@Given("Open browser and max screen")
	public void launch_browser_and_max_screen() {
		launchBrowser();
		maxScreen();
	}

	@When("Boom URL")
	public void launch_URL() {
		loadUrl("https://www.facebook.com/");
	}

	@When("click the forgetten passwor link")
	public void click_the_forgetten_passwor_link() {
		LoginPojo l= new LoginPojo();
		WebElement fp = l.getFP();
		elementClick(fp);
	}

	@When("Pass the valid username")
	public void pass_the_valid_username() {
		LoginPojo f = new LoginPojo();
		WebElement fPusername = f.getFPusername();
		fill(fPusername, "Kumaresananif29696");
	}

	@When("click search")
	public void click_search() {

		LoginPojo f = new LoginPojo();
		WebElement search = f.getFPsearch();
		elementClick(search);
	}

	@Then("close browser")
	public void close_browser() {
		//pageClose();
	}


}
