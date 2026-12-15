
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

WebUI.openBrowser(null)

WebUI.maximizeWindow()

WebUI.navigateToUrl(GlobalVariable.HalamanURL)

WebUI.waitForElementVisible(
	findTestObject('TANGGAL/Page_Andima MID/input_nameandima.co.id'),
	GlobalVariable.Wait10detik
)

WebUI.setText(
	findTestObject('TANGGAL/Page_Andima MID/input_nameandima.co.id'),
	GlobalVariable.Email
)

WebUI.setText(
	findTestObject('TANGGAL/Page_Andima MID/input_'),
	GlobalVariable.Password
)

WebUI.click(
	findTestObject('TANGGAL/Page_Andima MID/button_MASUK')
)

WebUI.delay(GlobalVariable.Wait2detik)

WebUI.click(
	findTestObject('TANGGAL/Page_Andima MID/div_MIDManagement Information DashboardAnalisis')
)

WebUI.click(
	findTestObject('TANGGAL/Page_Andima MID/a_Papan Issue')
)

WebUI.delay(GlobalVariable.Wait2detik)

WebUI.click(
	findTestObject('TANGGAL/Page_Andima MID/button_issue-start-date')
)

WebUI.waitForElementClickable(
	findTestObject('TANGGAL/Page_Andima MID/button_issue-start-date-month'),
	GlobalVariable.Wait10detik
)

WebUI.click(
	findTestObject('TANGGAL/Page_Andima MID/button_issue-start-date-month')
)

WebUI.waitForElementClickable(
	findTestObject('TANGGAL/Page_Andima MID/button_issue-start-date-month-12'),
	GlobalVariable.Wait10detik
)

WebUI.click(
	findTestObject('TANGGAL/Page_Andima MID/button_issue-start-date-month-12')
)

WebUI.setText(
	findTestObject('TANGGAL/Page_Andima MID/input_issue-start-date-year'),
	GlobalVariable.Tahun
)

WebUI.waitForElementClickable(
	findTestObject('TANGGAL/Page_Andima MID/button_issue-start-date-day-2026-12-31'),
	GlobalVariable.Wait10detik
)

WebUI.click(
	findTestObject('TANGGAL/Page_Andima MID/button_issue-start-date-day-2026-12-31')
)

WebUI.delay(GlobalVariable.Wait2detik)

WebUI.click(
	findTestObject('TANGGAL/Page_Andima MID/button_issue-end-date')
)

WebUI.waitForElementClickable(
	findTestObject('TANGGAL/Page_Andima MID/button_issue-end-date-month'),
	GlobalVariable.Wait10detik
)

WebUI.click(
	findTestObject('TANGGAL/Page_Andima MID/button_issue-end-date-month')
)

WebUI.waitForElementClickable(
	findTestObject('TANGGAL/Page_Andima MID/button_issue-end-date-month-10'),
	GlobalVariable.Wait10detik
)

WebUI.click(
	findTestObject('TANGGAL/Page_Andima MID/button_issue-end-date-month-10')
)

WebUI.setText(
	findTestObject('TANGGAL/Page_Andima MID/input_issue-end-date-year'),
	GlobalVariable.Tahun
)

WebUI.waitForElementClickable(
	findTestObject('TANGGAL/Page_Andima MID/button_issue-end-date-day-2026-10-01'),
	GlobalVariable.Wait10detik
)

WebUI.click(
	findTestObject('TANGGAL/Page_Andima MID/button_issue-end-date-day-2026-10-01')
)

WebUI.delay(GlobalVariable.Wait3detik)

WebUI.takeScreenshot()

WebUI.closeBrowser()
