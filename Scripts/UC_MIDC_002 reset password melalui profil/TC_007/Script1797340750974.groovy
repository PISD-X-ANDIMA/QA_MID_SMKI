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

WebUI.setText(findTestObject('Page_Andima MID/TC_001/input_nameandima.co.id'), var_email)

WebUI.setText(findTestObject('Page_Andima MID/TC_005/input_'), var_password)

WebUI.click(findTestObject('Page_Andima MID/TC_001/button_MASUK'))

WebUI.click(findTestObject('Page_Andima MID/TC_002/div_ITInformation Security ManagementManajemen k'))

WebUI.click(findTestObject('Page_Andima MID/TC_002/span_Yohana'))

WebUI.delay(3)


WebUI.setText(findTestObject('Page_Andima MID/TC_002/input__1'), var_passMissFormat)

WebUI.setText(findTestObject('Page_Andima MID/TC_002/input__2'), var_passMissFormat)

WebUI.click(findTestObject('Page_Andima MID/TC_002/button_KONFIRMASI'))

