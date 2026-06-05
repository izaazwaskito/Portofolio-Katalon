import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.model.FailureHandling
import report.ReportCLI
import report.Helper
import orangehrm.LoginPage
import orangehrm.MainPage

ReportCLI report = new ReportCLI()
LoginPage loginPage = new LoginPage()
MainPage mainPage = new MainPage()

report.initReport("TC_OrangeHRM_001", "OrangeHRM Automation", "Sanity Test Report")

WebUI.openBrowser("")
WebUI.maximizeWindow()
WebUI.navigateToUrl("https://opensource-demo.orangehrmlive.com/")

report.addSection("Autentikasi & Login System")
loginPage.Login("Admin", "admin123")
report.addSection("Logout")
mainPage.Logout()


report.generatePDF()
WebUI.closeBrowser()