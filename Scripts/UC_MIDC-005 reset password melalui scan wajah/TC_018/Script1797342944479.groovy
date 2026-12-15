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

WebUI.navigateToUrl('https://andima-smki.vercel.app/')

WebUI.click(findTestObject('Page_Andima SMKI/a_Lupa kata sandi'))

WebUI.setText(findTestObject('Page_Andima SMKI/input_nameandima.co.id'), 'louisawedaring@andima.co.id')

WebUI.click(findTestObject('Page_Andima SMKI/button_BERIKUTNYA'))

WebUI.click(findTestObject('Page_Andima SMKI/button_Memindai'))

WebUI.delay(50)

WebUI.click(findTestObject('Page_Andima SMKI/button_OKE'))

WebUI.setEncryptedText(findTestObject('Page_Andima SMKI/input_'), var_passwordinvalid)

WebUI.setEncryptedText(findTestObject('Page_Andima SMKI/input__1'), var_konfirpasswordinvalid)

WebUI.click(findTestObject('Page_Andima SMKI/button_KONFIRMASI'))

