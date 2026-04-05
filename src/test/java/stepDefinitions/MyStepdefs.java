package stepDefinitions;

import common.TodoList;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MyStepdefs {
    private TodoList todoList;
    private String taskName;
    @Before
    public void setUp() {
        //todoList = new TodoList();
        System.out.println("Start a new test");
    }
    @Given("I have task {string}")
    public void iHaveATask(String taskName) {
        todoList = new TodoList();
        this.taskName = taskName;
        todoList.addTask(taskName);

        System.out.println("Jag har uppgifter");
    }

    @When("I add a task to the list")
    public void iAddATaskToTheList() {
        todoList.addTask(taskName);
        System.out.println("Jag adderar uppgifter");
    }

    @Then("I got a task in the list")
    public void iGotATaskInTheList() {
        //String expected = "TaskName";
        //String expected = "1. [ ] TaskName";
       // 1. [ ] TaskName
        //String expected = "Wrong task";
        String actual = todoList.getList();
        //System.out.println("Jag har uppgiften i listan expected " + expected);
        System.out.println("Jag har uppgiften i listan " + actual);
        //assertEquals(expected,actual);
    }


    @When("I checked the task {int}")
    public void iCheckedTheTask(int index) {
        todoList.completeTask(index);
    }


    @Then("I got a task in {int} the list checked")
    public void iGotATaskInTheListChecked(int index) {
       boolean expected = true;
       // boolean expected = false;
       boolean actual = todoList.isTaskFinished(index);
       assertEquals(expected,actual);
        String lista = todoList.getList();
        System.out.println("Min checkade lista " + lista);

        //System.out.println();
    }

    @After
    public void tearDown() {
        System.out.println("After each test");
    }


    @When("I check the number of task")
    public void iCheckTheNumberOfTask() {
        int numberOfTask = todoList.getNbrOfTasks();
        System.out.println("Number of tasks " + numberOfTask);
    }

    @Given("I have a list")
    public void iHaveAList() {
        todoList = new TodoList();
    }

    @When("I add {string} to the list")
    public void iAddToTheList(String task) {
        todoList.addTask(task);
    }

    @Then("I check how many item have been added")
    public void iCheckHowManyItemHaveBeenAdded() {
        int nbrOfItem = todoList.getNbrOfTasks();
        System.out.println("I have " + nbrOfItem + " item in the list");
    }


    @Then("I check which task I have done")
    public void iCheckWhichTaskIHaveDone() {
        String lista = todoList.getList();
        System.out.println("Min lista " + lista);
    }

    @Then("I check done task {int}")
    public void iCheckDoneTask(int taskNr) {
        todoList.completeTask(taskNr);
    }

    @And("I check how many finished task have been done")
    public void iCheckHowManyFinishedTaskHaveBeenDone() {
        int howManyFinishedTasks = todoList.getFinishedTasks();
        System.out.println("Har " + howManyFinishedTasks + " avklarade uppgifter");
    }

    @When("I delete task {int} from the list")
    public void iDeleteTaskFromTheList(int index) {
        todoList.deleteTask(index);
    }

    @Then("My list is this")
    public void myListIsThis() {
        String listan = todoList.getList();
        System.out.println("Min lista \n" + listan);

    }
/*
    @Then("I got {int} task in my list")
    public void iGotTaskInMyList(int arg0) {
        System.out.println("I Then");
        int actual = todoList.getNbrOfTasks();
        System.out.println("Then actual " + actual);
        System.out.println("Then expected " + arg0);
        assertEquals(arg0,actual);
        //throw new io.cucumber.java.PendingException();
    }
    */


    @Then("I got {int} task in my list")
    //public void i_got_task_in_my_list(Integer expected) {
    public void iGotTaskInMyList(int expected) {
        System.out.println("I Then");
        int actual = todoList.getNbrOfTasks();
        System.out.println("Then actual " + actual);
        System.out.println("Then expected " + expected);
        assertEquals(expected,actual);
        //throw new io.cucumber.java.PendingException();
    }

    @When("I filter to get done tasks")
    public void iFilterToGetDoneTasks() {
        String avslutadeUppgifter = todoList.getFinishedTask();
        System.out.println("Avslutade uppgifter " + avslutadeUppgifter);
    }

    WebDriver driver;
    WebElement books;
    WebElement categori;
    @Given("I am at Tricentis homepage")
    public void iAmAtTricentisHomepage() {
        //driver = new ChromeDriver();
        //driver = new InternetExplorerDriver();
        driver = new FirefoxDriver();
        driver.get("https://demowebshop.tricentis.com/");
        books = driver.findElement(By.cssSelector("[href='/books']"));
    }

    @When("I click on books category")
    public void iClickOnBooksCategory() {
        books.click();
    }

    @Then("I veryfy something there")
    public void iVeryfySomethingThere() {
        String titeln = driver.getTitle();
        String expected = "Demo Web Shop. Books";
        String actual = titeln;
        assertEquals(expected,actual);
    }

    @Given("I am at {string} homepage")
    public void iAmAtHomepage(String homepage) {
        driver = new ChromeDriver();
        driver.get(homepage);
    }

    @When("I click on {string} category")
    public void iClickOnCategory(String category) {
        categori = driver.findElement(By.cssSelector("[href='/" + category + "']"));
        categori.click();
    }

    @Then("I veryfy {string} there")
    public void iVeryfyThere(String title) {
        String titelnHemsida = driver.getTitle();
        String expected = title;
        String actual = titelnHemsida;
        assertEquals(expected,actual);
    }
}