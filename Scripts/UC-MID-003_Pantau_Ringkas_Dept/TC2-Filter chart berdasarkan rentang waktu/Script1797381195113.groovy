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

WebUI.closeBrowser()

WebUI.openBrowser(null)

WebUI.navigateToUrl(GlobalVariable.BASE_URL)

WebUI.setText(findTestObject('UC003/Page_Login  ANDIMA HRMS/input_nameandima.co.id'), GlobalVariable.MID_EMAIL)

WebUI.setText(findTestObject('UC003/Page_Login  ANDIMA HRMS/input_'), GlobalVariable.MID_PASSWORD)

WebUI.click(findTestObject('UC003/Page_Login  ANDIMA HRMS/button_LOGIN'))

WebUI.click(findTestObject('UC003/Page_Pilih Modul/div_flex h-8 w-8 items-center justify-center rou'))

WebUI.verifyElementPresent(findTestObject('UC003/Page_ANDIMA HRMS/button_Per 3 Bulan'), 10)

WebUI.click(findTestObject('UC003/Page_ANDIMA HRMS/button_Per 3 Bulan'))

WebUI.verifyElementPresent(findTestObject('UC003/Page_ANDIMA HRMS/button_Per 6 Bulan'), 10)

WebUI.click(findTestObject('UC003/Page_ANDIMA HRMS/button_Per 6 Bulan'))

WebUI.delay(1)

WebUI.closeBrowser()
