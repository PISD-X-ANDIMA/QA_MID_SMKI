import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import com.kms.katalon.core.llm.keyword.LlmKeywords as LLM
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import org.openqa.selenium.Keys as Keys

WebUI.openBrowser(null)

WebUI.maximizeWindow()

WebUI.navigateToUrl(GlobalVariable.HalamanURL)

WebUI.waitForElementVisible(findTestObject('TANGGAL/Page_Andima MID/input_nameandima.co.id'), GlobalVariable.Wait10detik)

WebUI.setText(findTestObject('TANGGAL/Page_Andima MID/input_nameandima.co.id'), GlobalVariable.var_email)

WebUI.setText(findTestObject('TANGGAL/Page_Andima MID/input_'), GlobalVariable.var_password)

WebUI.click(findTestObject('TANGGAL/Page_Andima MID/button_MASUK'))

WebUI.verifyElementPresent(findTestObject('MERGER/Page_Login  ANDIMA HRMS/Login berhasil'), GlobalVariable.Wait5detik)

WebUI.delay(GlobalVariable.Wait2detik)

WebUI.click(findTestObject('TANGGAL/Page_Andima MID/div_MIDManagement Information DashboardAnalisis'))

WebUI.click(findTestObject('MERGER/Page_ANDIMA HRMS/a_Papan Issue'))

WebUI.delay(GlobalVariable.Wait2detik)

WebUI.click(findTestObject('TANGGAL/Page_Andima MID/button_issue-start-date'))

WebUI.waitForElementClickable(findTestObject('TANGGAL/Page_Andima MID/button_issue-start-date-month'), GlobalVariable.Wait10detik)

WebUI.click(findTestObject('TANGGAL/Page_Andima MID/button_issue-start-date-month'))

WebUI.waitForElementClickable(findTestObject('TANGGAL/Page_Andima MID/button_issue-start-date-month-12'), GlobalVariable.Wait10detik)

WebUI.click(findTestObject('TANGGAL/Page_Andima MID/button_issue-start-date-month-12'))

WebUI.setText(findTestObject('TANGGAL/Page_Andima MID/input_issue-start-date-year'), GlobalVariable.Tahun)

WebUI.waitForElementClickable(findTestObject('TANGGAL/Page_Andima MID/button_issue-start-date-day-2026-12-31'), GlobalVariable.Wait10detik)

WebUI.click(findTestObject('TANGGAL/Page_Andima MID/button_issue-start-date-day-2026-12-31'))

WebUI.delay(GlobalVariable.Wait2detik)

WebUI.click(findTestObject('TANGGAL/Page_Andima MID/button_issue-end-date'))

WebUI.waitForElementClickable(findTestObject('TANGGAL/Page_Andima MID/button_issue-end-date-month'), GlobalVariable.Wait10detik)

WebUI.click(findTestObject('TANGGAL/Page_Andima MID/button_issue-end-date-month'))

WebUI.waitForElementClickable(findTestObject('TANGGAL/Page_Andima MID/button_issue-end-date-month-10'), GlobalVariable.Wait10detik)

WebUI.click(findTestObject('TANGGAL/Page_Andima MID/button_issue-end-date-month-10'))

WebUI.setText(findTestObject('TANGGAL/Page_Andima MID/input_issue-end-date-year'), GlobalVariable.Tahun)

WebUI.waitForElementClickable(findTestObject('TANGGAL/Page_Andima MID/button_issue-end-date-day-2026-10-01'), GlobalVariable.Wait10detik)

WebUI.click(findTestObject('TANGGAL/Page_Andima MID/button_issue-end-date-day-2026-10-01'))

WebUI.verifyElementPresent(findTestObject('MERGER/Page_ANDIMA HRMS/Tanggal akhir harus sama atau setelah'), 
    0)

WebUI.delay(GlobalVariable.Wait3detik)

WebUI.takeScreenshot()

WebUI.closeBrowser()

