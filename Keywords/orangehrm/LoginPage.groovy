package orangehrm

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import internal.GlobalVariable
import report.Helper
import report.ReportCLI

public class LoginPage extends Helper{
	
	// =========================================================================
	// ELEMENT LOCATORS / OBJECT REPOSITORY
	// =========================================================================
	
	private TestObject getInput_Username() {
		return createTestObject("//input[@name ='username']")
	}
	
	private TestObject getInput_Password() {
		return createTestObject("//input[@name ='password']")
	}
	
	private TestObject getButton_Login() {
		return createTestObject("//button[text()=' Login ']")
	}
	
	private TestObject getElement_Dashboard() {
		return createTestObject("//h6[text()='Dashboard']")
	}
	
	// =========================================================================
	// ACTION FUNCTIONS / WORKFLOWS
	// =========================================================================
	
	public Login(String Username, String Password) {
		WebUI.waitForElementPresent(input_Username, 20)
		WebUI.setText(input_Username, Username)
		WebUI.setText(input_Password, Password)
		takeScreenshot("Input Field Login", STATUS.DONE, "Berhasil input semua field pada Login Page")
		WebUI.click(button_Login)
		def isLogin = WebUI.verifyElementVisible(element_Dashboard)
		if (isLogin) {
			takeScreenshot("Validasi Dashboard", STATUS.PASSED, "User berhasil login")
		} else {
			takeScreenshot("Validasi Dashboard", STATUS.FAILED, "Gagal login, dashboard tidak muncul")
		}
		
	}

}
