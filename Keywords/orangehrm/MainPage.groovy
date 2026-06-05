package orangehrm

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import org.eclipse.persistence.internal.helper.Helper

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

public class MainPage extends report.Helper {
	
	// =========================================================================
	// ELEMENT LOCATORS / OBJECT REPOSITORY
	// =========================================================================
	
	private TestObject getElement_UserInfo() {
		return createTestObject("//li[@class='oxd-userdropdown']")
	}
	
	private TestObject getButton_Logout() {
		return createTestObject("//a[text()='Logout']")
	}
	
	private TestObject getInput_Password() {
		return createTestObject("//input[@name ='password']")
	}
	
	// =========================================================================
	// ACTION FUNCTIONS / WORKFLOWS
	// =========================================================================
	
	public Logout() {
		WebUI.click(element_UserInfo)
		WebUI.waitForElementVisible(button_Logout, 5)
		takeScreenshot("Logout", STATUS.DONE, "Berhasil menampilkan pilihan Logout")
		WebUI.click(button_Logout)
		def isLogout = WebUI.verifyElementVisible(input_Password)
		if (isLogout) {
			takeScreenshot("Validasi Logout", STATUS.PASSED, "User berhasil logout")
		} else {
			takeScreenshot("Validasi Logout", STATUS.FAILED, "Gagal logout, user masih di halaman dashboard")
		}
	}
}
