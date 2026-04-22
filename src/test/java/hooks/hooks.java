package hooks;

import io.cucumber.java.*;
import utils.DriverFactory;

public class hooks {

    @Before
    public void setup() {

        DriverFactory.initDriver(); // 🔥 FIRST CREATE DRIVER

        if (DriverFactory.getDriver() == null) {
            throw new RuntimeException("Driver NOT initialized. Check Grid is running!");
        }

        DriverFactory.getDriver().manage().window().maximize();
    }

    @After
    public void tearDown() {
        
    }
}