package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
public class AccountRegistrationPage extends BasePage{

	public AccountRegistrationPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	//Locators
	@FindBy(xpath="//input[@id='input-firstname']") WebElement txtFirstName;
	@FindBy(xpath="//input[@id='input-lastname']") WebElement txtLastName;
	@FindBy(xpath="//input[@id='input-email']") WebElement txtEmail;
	@FindBy(xpath="//input[@id='input-telephone']") WebElement txtTelephone;
	@FindBy(xpath="//input[@id='input-password']") WebElement txtPassword;
	@FindBy(xpath="//input[@id='input-confirm']") WebElement txtConfirmPassworf;
	@FindBy(xpath="//label[normalize-space()='Yes']") WebElement radbtnNewsLetter;
	@FindBy(xpath="//input[@name='agree']") WebElement chkdPolicy;
	@FindBy(xpath="//input[@value='Continue']") WebElement btnContinue;
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']") WebElement msgConfirmation;
	
	
	//Action methods
	public void setFirstName(String fname){
		txtFirstName.sendKeys(fname);
	}

	public void setLastName(String lname){
		txtLastName.sendKeys(lname);	
		}
	public void setEmail(String email){
		txtEmail.sendKeys(email);
	} 
	public void setTeliphone(String tel){
		txtTelephone.sendKeys(tel);
	}
	public void setPassword(String pwd){
		txtPassword.sendKeys(pwd);
	}
	public void setConfirmPassword(String pwd){
		txtConfirmPassworf.sendKeys(pwd);
	}
	public void setNewsletter(){
		radbtnNewsLetter.click();
	}
	public void setPrivacy(){
		chkdPolicy.click();
	}
	public void clickContinue(){
		btnContinue.click();
	}
	public String getConfirmationmsg(){
		try {
			return(msgConfirmation.getText());
		} catch (Exception e) {
			return(e.getMessage());
		}
		
	}
}


