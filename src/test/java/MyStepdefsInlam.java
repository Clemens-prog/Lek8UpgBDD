import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.Assert.assertEquals;

public class MyStepdefsInlam {
    WebDriver driver;
    @Given("I am filling out the form")
    public void iAmFillingGoutTheForm() {
        driver = new ChromeDriver();
        driver.get("file:///C:/Users/ryuma/OneDrive/Dokument/utbildning/Inl%C3%A4mningsuppgifter/inlm2/Register.html");

        WebElement date = driver.findElement(By.cssSelector("[class='custom-date date-picker file-border form-control text-box single-line']"));
        date.sendKeys("27/06/2006");

        WebElement foreName = driver.findElement(By.id("member_firstname"));
        foreName.sendKeys("Clemens");
        WebElement sureName = driver.findElement(By.name("Surname"));
        sureName.sendKeys("Rieberer");
        //class="form-control"
        WebElement email = driver.findElement(By.cssSelector("[name='EmailAddress']"));
        email.sendKeys("clemens@hotmail.com");
        WebElement confirmE = driver.findElement(By.cssSelector("[id='member_confirmemailaddress']"));
        confirmE.sendKeys("clemens@hotmail.com");

        WebElement pwd = driver.findElement(By.cssSelector("[name='Password']"));
        pwd.sendKeys("abcdef");

        WebElement confPwd = driver.findElement(By.id("signupunlicenced_confirmpassword"));
        confPwd.sendKeys("abcdef");

        WebElement signUp = driver.findElement(By.cssSelector("[for='sign_up_25'] > [class='box']"));
        signUp.click();
//for="sign_up_26"
        WebElement over18 = driver.findElement(By.cssSelector("[for='sign_up_26'] > [class='box']"));
        over18.click();

        WebElement code = driver.findElement(By.cssSelector("[for='fanmembersignup_agreetocodeofethicsandconduct'] > [class='box']"));
        code.click();
    }

    @When("I click on confirm and join button")
    public void iClickOnConfirmAndJoinButton() {
        WebElement confirm = driver.findElement(By.cssSelector("[value='CONFIRM AND JOIN']"));
        confirm.click();
    }

    @Then("I got confirmation")
    public void iGotConfirmation() {
        /*
        WebElement accountConfirm = driver.findElement(By.cssSelector("[class='bold  gray  text-center  margin-bottom-40']"));
        String actual = accountConfirm.getText();
        String expected = "THANK YOU FOR CREATING AN ACCOUNT WITH BASKETBALL ENGLAND";
        assertEquals(expected, actual);
        */
        //Use with explicite wait
        String actual = getText(driver,By.cssSelector("[class='bold  gray  text-center  margin-bottom-40']"));

        String expected = "THANK YOU FOR CREATING AN ACCOUNT WITH BASKETBALL ENGLAND";
        assertEquals(expected, actual);
    }
    //Private method for wait
    private static String getText(WebDriver driver,By by)
    {
        //Wait until the element appear
        (new WebDriverWait(driver, Duration.ofSeconds(10))).until(ExpectedConditions.elementToBeClickable(by));

        WebElement accountConfirm = driver.findElement(by);
        String actual = accountConfirm.getText();
        return actual;
    }


    WebElement accountConfirm;
    @When("I delete last name and click on confirm and join button")
    public void iDeleteLastNameAndClickOnConfirmAndJoinButton() {
        WebElement sureName = driver.findElement(By.name("Surname"));
        sureName.clear();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        WebElement confirm = driver.findElement(By.cssSelector("[value='CONFIRM AND JOIN']"));
        confirm.click();

        accountConfirm = driver.findElement(By.cssSelector("[for='member_lastname']:nth-child(1)"));


    }

    @Then("I got confirmation missing last name")
    public void iGotConfirmationMissingLastName() {
        String actual = accountConfirm.getText();
        String expected = "Last Name is required";
        assertEquals(expected, actual);
    }

    @When("I mismatch password and click on confirm and join button")
    public void iMismatchPasswordAndClickOnConfirmAndJoinButton() {
        WebElement confPwd = driver.findElement(By.id("signupunlicenced_confirmpassword"));
        confPwd.sendKeys("g");
        WebElement confirm = driver.findElement(By.cssSelector("[value='CONFIRM AND JOIN']"));
        confirm.click();
    }

    @Then("I got confirmation that password is wrong")
    public void iGotConfirmationThatPasswordIsWrong() {
        WebElement accountConfirm = driver.findElement(By.cssSelector("[for='signupunlicenced_confirmpassword']:nth-child(1)"));
        //for="signupunlicenced_confirmpassword"
        String actual = accountConfirm.getText();
        String expected = "Password did not match";
        assertEquals(expected, actual);
    }

    @When("I uncheck terms and condition and click on confirm and join button")
    public void iUncheckTermsAndConditionAndClickOnConfirmAndJoinButton() {
        //class="check"
        WebElement signUp = driver.findElement(By.cssSelector("[for='sign_up_25'] > [class='check']"));
        signUp.click();
        WebElement confirm = driver.findElement(By.cssSelector("[value='CONFIRM AND JOIN']"));
        confirm.click();
    }

    @Then("I got confirmation that terams and condition is not checked")
    public void iGotConfirmationThatTeramsAndConditionIsNotChecked() {
        WebElement TermsAccept = driver.findElement(By.cssSelector("[for='TermsAccept']"));
        //for="TermsAccept"
        String actual = TermsAccept.getText();
        String expected = "You must confirm that you have read and accepted our Terms and Conditions";
        assertEquals(expected, actual);
    }

    @Given("I am filling out the form with {string}")
    public void iAmFillingOutTheFormWith(String browser) {
        if (browser.equals(("Firefox"))) {
            driver = new FirefoxDriver();
            System.out.println("Använder FirefoxDriver");
        }
       else if(browser.equals("Chrome")) {
            driver = new ChromeDriver();
            System.out.println("Använder ChromeDriver");
        }
       else if (browser.equals("Edge")) {
            driver = new EdgeDriver();
            System.out.println("Använder EdgeDriver");
        }else {
            driver = new ChromeDriver();
            //driver = new FirefoxDriver();
            System.out.println("Använder ChromeDriver andra " + browser);
        }

        driver.get("file:///C:/Users/ryuma/OneDrive/Dokument/utbildning/Inl%C3%A4mningsuppgifter/inlm2/Register.html");

        WebElement date = driver.findElement(By.cssSelector("[class='custom-date date-picker file-border form-control text-box single-line']"));
        date.sendKeys("27/06/2006");

        WebElement foreName = driver.findElement(By.id("member_firstname"));
        foreName.sendKeys("Clemens");
        WebElement sureName = driver.findElement(By.name("Surname"));
        sureName.sendKeys("Rieberer");
        //class="form-control"
        WebElement email = driver.findElement(By.cssSelector("[name='EmailAddress']"));
        email.sendKeys("clemens@hotmail.com");
        WebElement confirmE = driver.findElement(By.cssSelector("[id='member_confirmemailaddress']"));
        confirmE.sendKeys("clemens@hotmail.com");

        WebElement pwd = driver.findElement(By.cssSelector("[name='Password']"));
        pwd.sendKeys("abcdef");

        WebElement confPwd = driver.findElement(By.id("signupunlicenced_confirmpassword"));
        confPwd.sendKeys("abcdef");

        WebElement signUp = driver.findElement(By.cssSelector("[for='sign_up_25'] > [class='box']"));
        signUp.click();
//for="sign_up_26"
        WebElement over18 = driver.findElement(By.cssSelector("[for='sign_up_26'] > [class='box']"));
        over18.click();

        WebElement code = driver.findElement(By.cssSelector("[for='fanmembersignup_agreetocodeofethicsandconduct'] > [class='box']"));
        code.click();
        /*try {
            Thread.sleep(120000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        driver.quit();*/
    }
}