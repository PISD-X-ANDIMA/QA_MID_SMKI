import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.llm.keyword.LlmKeywords as LLM
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.openBrowser(null)

WebUI.maximizeWindow()

WebUI.navigateToUrl(GlobalVariable.HalamanURL)

WebUI.waitForElementVisible(findTestObject('TANGGAL/Page_Andima MID/input_nameandima.co.id'), GlobalVariable.Wait10detik)

WebUI.setText(findTestObject('TANGGAL/Page_Andima MID/input_nameandima.co.id'), GlobalVariable.var_email)

WebUI.setText(findTestObject('TANGGAL/Page_Andima MID/input_'), GlobalVariable.var_password)

WebUI.click(findTestObject('TANGGAL/Page_Andima MID/button_MASUK'))

WebUI.verifyElementPresent(findTestObject('MERGER/Page_Login  ANDIMA HRMS/Login berhasil'), GlobalVariable.Wait5detik)

WebUI.waitForElementClickable(findTestObject('TANGGAL/Page_Andima MID/div_MIDManagement Information DashboardAnalisis'), 
    GlobalVariable.Wait15detik)

WebUI.click(findTestObject('TANGGAL/Page_Andima MID/div_MIDManagement Information DashboardAnalisis'))

WebUI.waitForElementClickable(findTestObject('MERGER/Page_ANDIMA HRMS/a_Papan Issue'), GlobalVariable.Wait10detik)

WebUI.click(findTestObject('MERGER/Page_ANDIMA HRMS/a_Papan Issue'))

WebUI.waitForElementClickable(findTestObject('TANGGAL/Page_Andima MID/button_issue-start-date'), GlobalVariable.Wait10detik)

WebUI.click(findTestObject('TANGGAL/Page_Andima MID/button_issue-start-date'))

WebUI.waitForElementVisible(findTestObject('TANGGAL/Page_Andima MID/div_issue-start-date-calendar'), GlobalVariable.Wait10detik)

WebUI.waitForElementClickable(findTestObject('TANGGAL/Page_Andima MID/button_issue-start-date-month'), GlobalVariable.Wait10detik)

WebUI.click(findTestObject('TANGGAL/Page_Andima MID/button_issue-start-date-month'))

WebUI.waitForElementClickable(findTestObject('TANGGAL/Page_Andima MID/button_issue-start-date-month-10'), GlobalVariable.Wait10detik)

WebUI.click(findTestObject('TANGGAL/Page_Andima MID/button_issue-start-date-month-10'))

WebUI.waitForElementClickable(findTestObject('TANGGAL/Page_Andima MID/input_issue-start-date-year'), GlobalVariable.Wait10detik)

WebUI.setText(findTestObject('TANGGAL/Page_Andima MID/input_issue-start-date-year'), GlobalVariable.Tahun)

// Pilih tanggal 1 Oktober 2026
WebUI.waitForElementClickable(findTestObject('TANGGAL/Page_Andima MID/button_issue-start-date-day-2026-10-01'), GlobalVariable.Wait10detik)

WebUI.click(findTestObject('TANGGAL/Page_Andima MID/button_issue-start-date-day-2026-10-01'))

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

WebUI.waitForElementClickable(findTestObject('TANGGAL/Page_Andima MID/button_issue-end-date'), GlobalVariable.Wait10detik)

WebUI.click(findTestObject('TANGGAL/Page_Andima MID/button_issue-end-date'))

WebUI.waitForElementClickable(findTestObject('TANGGAL/Page_Andima MID/button_issue-end-date-clear'), GlobalVariable.Wait10detik)

WebUI.click(findTestObject('TANGGAL/Page_Andima MID/button_issue-end-date-clear'))

WebUI.waitForElementClickable(findTestObject('TANGGAL/Page_Andima MID/button_issue-start-date'), GlobalVariable.Wait10detik)

WebUI.click(findTestObject('TANGGAL/Page_Andima MID/button_issue-start-date'))

WebUI.waitForElementClickable(findTestObject('TANGGAL/Page_Andima MID/button_issue-start-date-clear'), GlobalVariable.Wait10detik)

WebUI.click(findTestObject('TANGGAL/Page_Andima MID/button_issue-start-date-clear'))

WebUI.delay(GlobalVariable.Wait2detik)

WebUI.closeBrowser()

