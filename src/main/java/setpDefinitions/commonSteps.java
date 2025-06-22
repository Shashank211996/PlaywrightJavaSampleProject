package setpDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class commonSteps {

    @Given("Navigate to the application")
    public void navigate_to_the_application() {
        // Write code here that turns the phrase above into concrete actions
//        throw new io.cucumber.java.PendingException();
        System.out.println("test1");
    }
    @When("User able to validate the homePage title")
    public void user_able_to_validate_the_homePage_title() {
        // Write code here that turns the phrase above into concrete actions
//        throw new io.cucumber.java.PendingException();
        System.out.println("step1");
    }
    @Then("I enter Username")
    public void i_enter_username() {
        // Write code here that turns the phrase above into concrete actions
//        throw new io.cucumber.java.PendingException();
        System.out.println("step2");
    }
    @Then("I enter password")
    public void I_enter_password() {
        // Write code here that turns the phrase above into concrete actions
//        throw new io.cucumber.java.PendingException();
        System.out.println("step3");
    }


}
