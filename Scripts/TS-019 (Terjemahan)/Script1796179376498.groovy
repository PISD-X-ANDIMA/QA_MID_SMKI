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

WebUI.waitForElementVisible(findTestObject('Tampilan Issue Board/Page_Andima MID/input_nameandima.co.id'), GlobalVariable.Wait10detik)

WebUI.setText(findTestObject('Tampilan Issue Board/Page_Andima MID/input_nameandima.co.id'), GlobalVariable.var_email)

WebUI.setText(findTestObject('Tampilan Issue Board/Page_Andima MID/input_'), GlobalVariable.var_password)

WebUI.click(findTestObject('Tampilan Issue Board/Page_Andima MID/button_MASUK'))

WebUI.waitForElementVisible(findTestObject('MERGER/Page_Login  ANDIMA HRMS/Login berhasil'), GlobalVariable.Wait10detik)

WebUI.verifyElementPresent(findTestObject('MERGER/Page_Login  ANDIMA HRMS/Login berhasil'), GlobalVariable.Wait10detik)

WebUI.delay(GlobalVariable.Wait2detik)

WebUI.click(findTestObject('Tampilan Issue Board/Page_Andima MID/div_MIDManagement Information DashboardAnalisis'))

WebUI.click(findTestObject('MERGER/Page_ANDIMA HRMS/a_Papan Issue'))

WebUI.click(findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/Record/button_Lihat tabel'))

WebUI.delay(GlobalVariable.Wait3detik)

WebUI.waitForElementClickable(findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/Record/button_EN'), 
    GlobalVariable.Wait10detik)

WebUI.click(findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/Record/button_EN'))

WebUI.delay(GlobalVariable.Wait3detik)

WebUI.waitForElementClickable(findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/Record/button_ID'), 
    GlobalVariable.Wait10detik)

WebUI.click(findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/Record/button_ID'))

WebUI.delay(GlobalVariable.Wait3detik)

WebUI.waitForElementClickable(findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/Record/button_Toggle navigation'), 
    GlobalVariable.Wait10detik)

WebUI.click(findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/Record/button_Toggle navigation'))

WebUI.delay(GlobalVariable.Wait2detik)

WebUI.takeScreenshot()

WebUI.closeBrowser()

