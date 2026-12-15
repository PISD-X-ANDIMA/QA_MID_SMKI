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

WebUI.navigateToUrl('https://pisd-andima.vercel.app/')

WebUI.setText(findTestObject('Page_Login  ANDIMA HRMS/input_nameandima.co.id'), 'louisawedaring@andima.co.id')

WebUI.setText(findTestObject('Page_Login  ANDIMA HRMS/input_'), GlobalVariable.password)

WebUI.click(findTestObject('Page_Login  ANDIMA HRMS/button_LOGIN'))

WebUI.click(findTestObject('Page_Pilih Modul/div_flex h-8 w-8 items-center justify-center rou'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/span_Kinerja Penjualan'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/button_Lihat tabel outstanding'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/button_2'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/button_3'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/button_4'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/button_5'))

WebUI.doubleClick(findTestObject('Page_ANDIMA HRMS/button_5'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/button_Jump to page (131)'))

WebUI.setText(findTestObject('Page_ANDIMA HRMS/input_131'), '30')

WebUI.sendKeys(findTestObject('Page_ANDIMA HRMS/input_131'), Keys.chord(Keys.ENTER))

WebUI.click(findTestObject('Page_ANDIMA HRMS/button_31'))

WebUI.delay(3)

