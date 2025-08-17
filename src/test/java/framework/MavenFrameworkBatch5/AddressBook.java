package framework.MavenFrameworkBatch5;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.Base;
import pageObject.Adressbookpage;
import pageObject.HomePage;

public class AddressBook extends Base {
	
	public WebDriver driver;
	
	@BeforeMethod
	public void setUp() throws Exception {
		driver = initializeBrowserAndLaunchApplication();
		HomePage homeP = new HomePage(driver);
		homeP.clickOnMyAccount();
		homeP.selectLoginOption();
		LoginTest test = new LoginTest(driver);
	    test.loginWithValidEmailAndValidPassword();
		homeP.selectaddressbook();
	}
	
	@Test
	public void addnewaddressDetails()
	{
		Adressbookpage Apage=new Adressbookpage(driver);
		Apage.EnterFname("Mallan");
		Apage.EnterLname("Patil");
		Apage.EnterCompanyName("Liveare");
		Apage.EnterAddress1("At/Po-Sindagi ,Bijapur ,586128");
		Apage.EnterAddress2("Near by Rani chennamma Circle");
		Apage.EnterCityName("Sindagi");
		Apage.EnterPostalCode("586128");
		Apage.EnternCountry();
		Apage.SelectState();
		Apage.clickoncontinue();
		Apage.verifysuccessmessage();
	}

}
