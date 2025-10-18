package org.fbloginpagepojo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.SampleBase;

public class LoginPojo extends SampleBase {
	
	public LoginPojo() {
		PageFactory.initElements(driver, this);		
		}

	@FindAll({@FindBy(id="email"),
		@FindBy(name="email"),
		@FindBy(xpath="//input[@placeholder='Email address or phone number']"),
		@FindBy(xpath="//input[@aria-label='Email address or phone number']")	
	})
	private WebElement Username;
	
	@FindAll({@FindBy(id="pass"),
		@FindBy(name="pass"),
		@FindBy(xpath="//input[@placeholder='Password']")
	})
	private WebElement Password;
	
	@FindAll({@FindBy(name="login"),
		@FindBy(xpath="//button[@type='submit']")	
	})
	private WebElement Buttonlogin;
	
	@FindAll({
		@FindBy(xpath="//a[contains(text(), 'Forgotten password?')]")
	})
	private WebElement FP;
	
	@FindAll({@FindBy(id="identify_email")
	})
	
	private WebElement FPusername;
	
	@FindAll({@FindBy(xpath="//button[@value='1']"),
		@FindBy(xpath="//button[@type='submit']"),
	})
	
	private WebElement FPsearch;
	
	@FindAll({@FindBy(xpath="//a[text()='Cancel']"),
		
	})
	private WebElement FPCancel;

	public WebElement getFPusername() {
		return FPusername;
	}
	public void setFPusername(WebElement fPusername) {
		FPusername = fPusername;
	}

	public WebElement getFPsearch() {
		return FPsearch;
	}

	public void setFPsearch(WebElement fPsearch) {
		FPsearch = fPsearch;
	}

	public WebElement getFPCancel() {
		return FPCancel;
	}

	public void setFPCancel(WebElement fPCancel) {
		FPCancel = fPCancel;
	}

	

	public WebElement getUsername() {
		return Username;
	}

	public void setUsername(WebElement username) {
		Username = username;
	}

	public WebElement getPassword() {
		return Password;
	}

	public void setPassword(WebElement password) {
		Password = password;
	}

	public WebElement getButtonlogin() {
		return Buttonlogin;
	}

	public void setButtonlogin(WebElement buttonlogin) {
		Buttonlogin = buttonlogin;
	}

	public WebElement getFP() {
		return FP;
	}

	public void setFP(WebElement fP) {
		FP = fP;
	}
	
}
