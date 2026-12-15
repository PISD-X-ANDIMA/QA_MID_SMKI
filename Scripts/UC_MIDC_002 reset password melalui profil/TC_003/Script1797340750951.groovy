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

WebUI.navigateToUrl('https://pisd-b.vercel.app/')

WebUI.setText(findTestObject('Page_Andima MID/input_nameandima.co.id'), 'griselda@andima.co.id')

WebUI.setEncryptedText(findTestObject('Page_Andima MID/input_'), 'Pa/uc61YZ+UwBhxDJs1JZg==')

WebUI.click(findTestObject('Page_Andima MID/button_MASUK'))

WebUI.click(findTestObject('Page_Andima MID/div_IT'))

WebUI.delay(15)

WebUI.click(findTestObject('Page_Andima MID/div_IT_1'))

WebUI.click(findTestObject('Page_Andima MID/button_Ganti Kata Sandi'))

WebUI.setEncryptedText(findTestObject('Page_Andima MID/input__1'), 'Pa/uc61YZ+UwBhxDJs1JZg==')

WebUI.setEncryptedText(findTestObject('Page_Andima MID/input__1'), 'Pa/uc61YZ+UCgmL/AVnGFg==')

WebUI.setEncryptedText(findTestObject('Page_Andima MID/input__2'), 'Pa/uc61YZ+UwBhxDJs1JZg==')

WebUI.setEncryptedText(findTestObject('Page_Andima MID/input__2'), 'Pa/uc61YZ+UCgmL/AVnGFg==')

WebUI.click(findTestObject('Page_Andima MID/button_KONFIRMASI'))

