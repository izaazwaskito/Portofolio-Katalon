package report

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import report.ReportCLI

public class Helper {

    public enum STATUS {
        PASSED("Passed"),
        FAILED("Failed"),
        DONE("Done")

        private final String value
        
        STATUS(String value) {
            this.value = value
        }

        @Override
        public String toString() {
            return this.value
        }
    }

    public static TestObject createTestObject(String xpath) {
        TestObject to = new TestObject()
        to.addProperty("xpath", ConditionType.EQUALS, xpath)
        return to
    }


    public static void takeScreenshot(String stepName, STATUS status, String notes = "") {
        ReportCLI.INSTANCE.addStepUI(stepName, status.toString(), notes)
    }
}