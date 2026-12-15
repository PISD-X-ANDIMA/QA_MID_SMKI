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

WebUI.navigateToUrl(GlobalVariable.Link)

WebUI.setText(findTestObject('TC UC MIDB C01/TC26 Menolak Akses Log Activity melalui URL Langsung oleh Non-Tim IT/input_nameandima.co.id'), 
    GlobalVariable.Email2)

WebUI.setText(findTestObject('TC UC MIDB C01/TC26 Menolak Akses Log Activity melalui URL Langsung oleh Non-Tim IT/input_'), 
    GlobalVariable.Pass2)

WebUI.click(findTestObject('TC UC MIDB C01/TC26 Menolak Akses Log Activity melalui URL Langsung oleh Non-Tim IT/button_MASUK'))

WebUI.delay(3)

WebUI.rightClick(findTestObject('TC UC MIDB C01/TC26 Menolak Akses Log Activity melalui URL Langsung oleh Non-Tim IT/h2_Selamat Datang, Louisa Wedaring Tyas'))

WebUI.delay(3)

WebUI.assertElementPresent(findTestObject('TC UC MIDB C01/TC26 Menolak Akses Log Activity melalui URL Langsung oleh Non-Tim IT/h2_Selamat Datang, Louisa Wedaring Tyas'), 
    0)

WebUI.closeBrowser()

