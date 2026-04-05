package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MyStepdefs2 {
    private WebDriver driver;
    @Given("I am at webshop")
    public void iAmAtWebshop() {
        driver = new ChromeDriver();
        driver.get("https://demowebshop.tricentis.com/");
    }
    @When("I click on the {string}")
    public void iClickOnThe(String article) {
        //WebElement bokFlik = driver.findElement(By.linkText("https://demowebshop.tricentis.com/books"));
        WebElement bokFlik = driver.findElement(By.linkText(article));

        https://demowebshop.tricentis.com/books
        //href="/books"
        bokFlik.click();
    }


    @Then("I confirm that I have the {string}")
    public void iConfirmThatIHaveThe(String expected) {
        String actual = driver.getTitle();
        assertEquals(expected,actual);
    }

    /*@When("I click on the {}")
    public void iClickOnThe(String arg0) {
    }*/

    /*@Then("I confirm that I have the {}")
    public void iConfirmThatIHaveThe(String arg0) {
    }*/
}
