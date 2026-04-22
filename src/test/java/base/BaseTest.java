package base;

import org.testng.annotations.BeforeSuite;

public class BaseTest {

    @BeforeSuite
    public void runApiTests() throws Exception {

        System.out.println("Running JMeter API tests...");

        ProcessBuilder pb = new ProcessBuilder(
                "cmd", "/c",
                "jmeter -n -t \"src/test/resources/jmeter/scam_api_test.jmx\" -l result.jtl"
        );

        pb.inheritIO();

      
        pb.start();

        System.out.println("JMeter triggered successfully");

        
    }
}