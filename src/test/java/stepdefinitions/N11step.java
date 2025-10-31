package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import pages.N11page;
import utilities.ConfigReader;

import static org.testng.AssertJUnit.assertEquals;
import static org.testng.AssertJUnit.assertTrue;
import static utilities.Driver.getDriver;
import static utilities.ReusableMethods.bekle;

public class N11step {

    N11page n11page =  new N11page();
    Actions actions = new Actions(getDriver());

    @Given("User goes homepage")
    public void userGoesHomepage() {

    }

    @When("HomePage loaded check")
    public void homepageLoadedCheck() {
        String actualTitle = getDriver().getTitle();
        String expectedTitle = "n11 - 10 Üzerinden 11'lik Alışveriş Deneyimi";
        assertEquals(actualTitle, expectedTitle);
        System.out.println("HomePage loaded successfully");
    }


    @And("User find and click login button")
    public void userFindAndClickLoginButton() {
        n11page.btnGirisYap.click();
    }

    @And("Login Page loaded check")
    public void loginPageLoadedCheck() {
        String expectedTitle = "Giriş Yap - n11";
        assertEquals(getDriver().getTitle(), expectedTitle);
        System.out.println("Login Page loaded successfully");
    }

    @And("User enter correct UserName and Password")
    public void userEnterCorrectUserNameAndPassword() {
        n11page.txtEmail.sendKeys(ConfigReader.getProperty("email"));
        n11page.txtPassword.sendKeys(ConfigReader.getProperty("sifre"));
    }

    @And("User click login button")
    public void userClickLoginButton() {
        n11page.btnLogin.click();
    }

    @And("User succesfully log on")
    public void userSuccesfullyLogOn() {
        bekle(5);
        actions.moveToElement(n11page.myAccount).perform();
        assertTrue(n11page.btnBilgi.isEnabled());
        System.out.println("User succesfully log on successfully");
    }

    @Then("User is on HomePage")
    public void userIsOnHomePage() {
    }

    @And("Operation succesfully ended")
    public void operationSuccesfullyEnded() {
    }
}
