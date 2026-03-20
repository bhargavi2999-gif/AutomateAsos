package org.asos.automate;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AsosElements extends BaseClass {


    public AsosElements(){ 
        PageFactory.initElements(driver, this);
    }

    //Search
    @FindBy(name = "q")
    public WebElement searchBox;

   // @FindBy(xpath="//span[@type='accountUnfilled']")
   // public WebElement Login;

    //Products
    @FindBy(xpath = "(//img[@tabindex='0'])[1]")
    public WebElement product;
    

    //Add to Bag
     @FindBy(xpath= "//div[text()='Add to bag']")
     public WebElement addToBag;

    //Login
    @FindBy(xpath="//span[@type='accountUnfilled']")
    public WebElement ClickIcon;
    @FindBy(xpath="//span[text()='Sign In']")
    public WebElement SignIn;
    @FindBy(id = "email")
    public WebElement email;
    @FindBy(id = "password")
    public WebElement password;
    @FindBy(xpath = "//span[text()='Sign in']")
    public WebElement loginSubmit;
}
