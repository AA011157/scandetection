package stepdefinition;

import io.cucumber.java.en.*;
import pages.LoginPage;
import pages.ScanPage;
import utils.ExcelUtil;
import org.testng.Assert;

public class ScamSteps {

    LoginPage login = new LoginPage();
    ScanPage scan = new ScanPage();

    @Given("user is on login page")
    public void openPage() {
        login.open();
    }

    @When("user logs in")
    public void loginUser() {
        login.login();
    }

    @When("user enters url from excel row {int}")
    public void enterUrl(int row) {

        String url = ExcelUtil.getData(row, 0);

        System.out.println("URL entered: " + url);

        scan.enterUrl(url);
    }

    @When("clicks scan")
    public void clickScan() {
        scan.clickScan();
    }

    @Then("result should match expected")
    public void validate() {

        String actual = scan.getResult();
        String expected = ExcelUtil.getData(1, 1); 
        // ⚠️ If you want dynamic row-wise expected, we can improve this later

        System.out.println("Actual: " + actual);
        System.out.println("Expected: " + expected);

        Assert.assertEquals(
                actual.trim().toLowerCase(),
                expected.trim().toLowerCase()
        );
    }
}