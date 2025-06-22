package setpDefinitions;

import Pages.BasePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import static Pages.BasePage.page;

public class CommonSteps  {
   public static BasePage obj = new BasePage();

    @Given("Navigate to the application")
    public void navigate_to_the_application() {
        page.navigate(BasePage.baseUrl);
    }
    @When("User able to validate the homePage title")
    public void user_able_to_validate_the_homePage_title() {

        System.out.println("step1");
    }

    @Then("click on {string} in {string} page")
    public boolean clickOnInPage(String text, String page) throws Exception {
       boolean result = obj.GetObjectPage(page).clickElement(text);
        Assert.assertTrue(result,"Unable to click on " + text + " in " + page + " page");
        return result;
    }

    @Then("I enter {string} value in {string} in {string} page")
    public void iEnterValueInInPage(String value, String place, String page) throws Exception {
        boolean result = obj.GetObjectPage(page).enterValue(value, place);
        Assert.assertTrue(result,"Unable to enter value in " + place + " in " + page + " page");
    }
}

