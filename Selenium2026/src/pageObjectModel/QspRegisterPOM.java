package pageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class QspRegisterPOM 
{
	//Declaration
	@FindBy(id="name")
	private WebElement userName;
	
	@FindBy(id="email")
	private WebElement email;
	
	@FindBy(id="password")
	private WebElement password;
	
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement registerButton;
	
	//initization
	public QspRegisterPOM(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	//Utilization
	public WebElement userName()
	{
		return userName;
	}
	public WebElement email()
	{
		return email;
	}
	public WebElement password()
	{
		return password;
	}
	public void registerButton()
	{
		registerButton.click();
	}
}
