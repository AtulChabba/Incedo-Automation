package stepdefinitions;

import hooks.Hooks;
import io.cucumber.java.en.*;
import pages.LoginPage;
import utils.DriverFactory;

public class LoginSteps {

    LoginPage loginPage = new LoginPage();

    @Given("user is on login page")
    public void openLoginPage() {
        Hooks.scenarioNode.createNode(
                com.aventstack.extentreports.gherkin.model.Given.class,
                "User is on login page"
        );
    }

    @When("user enters username {string} and password {string}")
    public void enterCredentials(String username, String password) {

        Hooks.scenarioNode.createNode(
                com.aventstack.extentreports.gherkin.model.When.class,
                "Enter username: " + username + " and password"
        );

        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();
    }

    // ✅ VALID LOGIN
    @Then("user should be logged in")
    public void verifyLogin() {

        String pageText = DriverFactory.getDriver().getPageSource();

        if (!pageText.contains("You logged into a secure area!")) {
            throw new AssertionError("Login failed");
        }

        Hooks.scenarioNode.pass("Login successful");
    }

    // ✅ INVALID LOGIN
    @Then("user should see error message")
    public void verifyInvalidLogin() {

        String error = loginPage.getErrorMessage();
        System.out.println("Actual error: " + error);

        // 🔥 Force retry
        throw new AssertionError("Force retry test");
    }
}