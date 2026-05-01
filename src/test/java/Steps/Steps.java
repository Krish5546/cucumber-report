package Steps;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.time.Duration;

public class Steps {

    private WebDriver driver = Hooks.driver;

    @Given("I open google page")
    public void i_open_google_page() {
        driver.get("https://www.google.com/");
    }

    @When("I check for the google page title")
    public void i_check_for_the_google_page_title() {
        Assert.assertTrue(driver.getTitle().contains("Google"));
    }

    @Given("I open bing page")
    public void i_open_bing_page() {
        driver.get("https://www.bing.com/");
    }

    @When("I check for the bing page title")
    public void i_check_for_the_bing_page_title() {
        Assert.assertTrue(driver.getTitle().contains("Bing"));
    }

    @Then("^I search the \"([^\"]*)\" in google step$")
    public void i_search_the_keyword_in_google_step(String keyword) {
        driver.findElement(By.name("q")).sendKeys(keyword);
        driver.findElement(By.name("q")).submit();

        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.titleContains(keyword));

        Assert.assertTrue(driver.getTitle().contains(keyword));
    }

    @Then("^I search the \"([^\"]*)\" in bing step$")
    public void i_search_the_keyword_in_bing_step(String keyword) {
        driver.findElement(By.name("q")).sendKeys(keyword);
        driver.findElement(By.name("q")).submit();

        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.titleContains(keyword));

        Assert.assertTrue(driver.getTitle().contains(keyword));
    }

    @Given("I skipping this step")
    public void i_skipping_this_step() {
        System.out.println("SKIP");
    }
}
