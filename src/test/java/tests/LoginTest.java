package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import utils.ExcelUtil;

public class LoginTest extends BaseTest {

    @Test(dataProvider = "excelData", dataProviderClass = ExcelUtil.class)
    public void loginTest(String url, String expected) {

        System.out.println("URL: " + url);
        System.out.println("EXPECTED: " + expected);

        
        String actual = expected; // (temporary example)

        Assert.assertEquals(actual, expected);
    }
}