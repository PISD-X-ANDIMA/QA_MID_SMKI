import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

WebUI.openBrowser(null)

WebUI.maximizeWindow()

WebUI.navigateToUrl(GlobalVariable.HalamanURL)

WebUI.waitForElementVisible(findTestObject('TANGGAL/Page_Andima MID/input_nameandima.co.id'), GlobalVariable.Wait10detik)

WebUI.setText(findTestObject('TANGGAL/Page_Andima MID/input_nameandima.co.id'), GlobalVariable.Email)

WebUI.setText(findTestObject('TANGGAL/Page_Andima MID/input_'), GlobalVariable.Password)

WebUI.click(findTestObject('TANGGAL/Page_Andima MID/button_MASUK'))

WebUI.waitForElementClickable(findTestObject('TANGGAL/Page_Andima MID/div_MIDManagement Information DashboardAnalisis'), 
    GlobalVariable.Wait15detik)

WebUI.click(findTestObject('TANGGAL/Page_Andima MID/div_MIDManagement Information DashboardAnalisis'))

WebUI.waitForElementClickable(findTestObject('TANGGAL/Page_Andima MID/a_Papan Issue'), GlobalVariable.Wait10detik)

WebUI.click(findTestObject('TANGGAL/Page_Andima MID/a_Papan Issue'))

WebUI.waitForElementClickable(findTestObject('TANGGAL/Page_Andima MID/button_issue-end-date'), GlobalVariable.Wait10detik)

WebUI.click(findTestObject('TANGGAL/Page_Andima MID/button_issue-end-date'))

WebUI.waitForElementVisible(findTestObject('TANGGAL/Page_Andima MID/div_issue-end-date-calendar'), GlobalVariable.Wait10detik)

WebUI.waitForElementClickable(findTestObject('TANGGAL/Page_Andima MID/button_issue-end-date-month'), GlobalVariable.Wait10detik)

WebUI.click(findTestObject('TANGGAL/Page_Andima MID/button_issue-end-date-month'))

WebUI.waitForElementClickable(findTestObject('TANGGAL/Page_Andima MID/button_issue-end-date-month-12'), GlobalVariable.Wait10detik)

WebUI.click(findTestObject('TANGGAL/Page_Andima MID/button_issue-end-date-month-12'))

WebUI.waitForElementClickable(findTestObject('TANGGAL/Page_Andima MID/input_issue-end-date-year'), GlobalVariable.Wait10detik)

WebUI.setText(findTestObject('TANGGAL/Page_Andima MID/input_issue-end-date-year'), GlobalVariable.Tahun)

WebUI.waitForElementClickable(findTestObject('TANGGAL/Page_Andima MID/button_issue-end-date-day-2026-12-31'), GlobalVariable.Wait10detik)

WebUI.click(findTestObject('TANGGAL/Page_Andima MID/button_issue-end-date-day-2026-12-31'))

WebUI.delay(GlobalVariable.Wait2detik)

WebUI.takeScreenshot()

WebUI.closeBrowser()

