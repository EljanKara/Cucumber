package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

public class N11page {

    public N11page() {
        PageFactory.initElements(Driver.getDriver(), this);


    }

    @FindBy(linkText = "Giriş Yap")
    public WebElement btnGirisYap;

    @FindBy(xpath = "//input[@id='email']")
    public WebElement txtEmail;

    @FindBy(xpath = "//input[@id='password']")
    public WebElement txtPassword;

    @FindBy(xpath = "//*[@id=\"loginButton\"]")
    public WebElement btnLogin;

    @FindBy(css = "a[title='Hesabım']")
    public WebElement myAccount;

    @FindBy(xpath = "//a[@title='Bilgi Güncelleme']")
    public WebElement btnBilgi;

}