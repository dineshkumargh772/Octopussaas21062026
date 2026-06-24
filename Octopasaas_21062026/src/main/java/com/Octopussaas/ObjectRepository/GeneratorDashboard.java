package com.Octopussaas.ObjectRepository;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class GeneratorDashboard {
	WebDriver driver;

	public GeneratorDashboard(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public WebDriver getDriver() {
		return driver;
	}

	public void setDriver(WebDriver driver) {
		this.driver = driver;
	}

	@FindBy(xpath = "//button[h6[normalize-space()='Add New']]")
	private WebElement Addnew;
	@FindBy(xpath = "//li[@role='menuitem' and text()='Generator']")
	private WebElement Generator;
	@FindBy(xpath = "//input[contains(@id,'tag-option-checkbox')]")
	private WebElement tagoptioncheckbox;
	@FindBy(id = "tag-add-button")
	private WebElement tagaddbutton;
	@FindBy(xpath = "//button[normalize-space()='Manage Future Services']")
	private WebElement ManageFutureServices;
	@FindBy(xpath = "(//h1[contains(@class,'text-xl') and contains(@class,'text-nowrap')])[2]")
	private WebElement NextService;

	@FindBy(xpath = "(//h1[contains(@class,'text-xl') and contains(@class,'text-nowrap')])[2]")
	private WebElement NextServiceWidget;

	@FindBy(xpath = "(//h1[contains(@class,'text-xl') and contains(@class,'text-nowrap')])[2]")
	private WebElement ScheduleServiceDate;
	@FindBy(xpath = "//p[contains(text(),'Last Service')]/following-sibling::h1]")
	private WebElement LastServiceWidget;
	@FindBy(xpath = "//a[text()='Generator Dashboard']")
	private WebElement GeneratorDashboard;
	public void setNextServiceWidget(WebElement nextServiceWidget) {
		NextServiceWidget = nextServiceWidget;
	}

	@FindBy(xpath = "//button[text()='...']")
	private WebElement ThreeDots;
	@FindBy(xpath = "//button[text()='Generator Dashboard']")
	private WebElement GeneratorDashboard1;
	@FindBy(xpath = "//input[@placeholder='Enter generator name']")
	private WebElement EnterGeneratorName;
	@FindBy(xpath = "//input[@placeholder='Enter internal account number']")
	private WebElement EnterInternalAccountno;
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement AddnewGen;
	@FindBy(xpath = "//input[@placeholder='Add parent generator']")
	private WebElement Addparentgenerator;

	public WebElement getEnterGeneratorName() {
		return EnterGeneratorName;
	}

	public WebElement getEnterInternalAccountno() {
		return EnterInternalAccountno;
	}

	public WebElement getAddparentgenerator() {
		return Addparentgenerator;
	}

	public WebElement getAddnewGen() {
		return AddnewGen;
	}

	public WebElement getGeneratorDashboard1() {
		return GeneratorDashboard1;
	}

	public WebElement getThreeDots() {
		return ThreeDots;
	}

	public WebElement getGeneratorDashboard() {
		return GeneratorDashboard;
	}

	public WebElement getLastServiceWidget() {
		return LastServiceWidget;
	}

	public WebElement getScheduleServiceDate() {
		return ScheduleServiceDate;
	}

	public WebElement getNextServiceWidget() {
		return NextServiceWidget;
	}

	public WebElement getNextService() {
		return NextService;
	}

	public WebElement getManageFutureServices() {
		return ManageFutureServices;
	}

	public WebElement getTagaddbutton() {
		return tagaddbutton;
	}

	public WebElement getTagoptioncheckbox() {
		return tagoptioncheckbox;
	}

	public WebElement getAddnew() {
		return Addnew;
	}

	public WebElement getGenerator() {
		return Generator;
	}

}
