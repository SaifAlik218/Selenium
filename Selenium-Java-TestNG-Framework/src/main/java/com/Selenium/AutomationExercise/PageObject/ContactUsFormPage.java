package com.Selenium.AutomationExercise.PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Selenium.AutomationExercise.BasePage.BasePage;

public class ContactUsFormPage extends BasePage {
	public ContactUsFormPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(name = "subject")
	private WebElement subjectField;

	@FindBy(name = "message")
	private WebElement messageField;

	@FindBy(name = "upload_file")
	private WebElement uploadFile;

	@FindBy(name = "submit")
	private WebElement submitButton;

	@FindBy(xpath = "(//div[contains(text(),'Success! Your details have')])[1]")
	private WebElement successText;
	
	@FindBy(className = "btn.btn-success")
	private WebElement homeButton;

	public ContactUsFormPage enterSubjectField(String subject) {
		waitForVisibility(subjectField).sendKeys(subject);
		return this;
	}
	
	public ContactUsFormPage enterMessage(String msg)
	{
		waitForVisibility(messageField).sendKeys(msg);
		return this;
	}
	public ContactUsFormPage scrollToUploadFileButton()
	{
		scroll(homeButton);
		return this;
	}
	public ContactUsFormPage uploadFileButton(String path)
	{
		waitForVisibility(uploadFile).sendKeys(path);
		return this;
	}
}
