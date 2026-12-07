package com.automation.steps;

import com.automation.config.ConfigReader;
import com.automation.context.TestContext;
import com.automation.pages.InventoryPage;
import com.automation.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginSteps {

    private final TestContext ctx;
    private LoginPage loginPage;

    public LoginSteps(TestContext ctx) {
        this.ctx = ctx;
    }

    @Given("the user is on the login page")
    public void theUserIsOnTheLoginPage() {
        loginPage = new LoginPage(ctx.getPage()).open(ConfigReader.get("base.url"));
    }

    @When("the user logs in with username {string} and password {string}")
    public void theUserLogsIn(String username, String password) {
        loginPage.login(username, password);
    }

    @Then("the user should see the {string} page")
    public void theUserShouldSeeThePage(String title) {
        InventoryPage inventory = new InventoryPage(ctx.getPage());
        assertThat(inventory.pageTitle()).hasText(title);
        assertThat(inventory.inventoryItems().first()).isVisible();
    }

    @Then("an error message {string} should be displayed")
    public void anErrorMessageShouldBeDisplayed(String message) {
        assertThat(loginPage.errorMessage()).containsText(message);
    }
}
