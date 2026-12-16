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
import org.openqa.selenium.interactions.Actions as Actions
import com.kms.katalon.core.webui.driver.DriverFactory as DriverFactory

WebUI.openBrowser('')

WebUI.navigateToUrl(GlobalVariable.BASE_URL + '/login')

WebUI.waitForPageLoad(10)

WebUI.waitForElementVisible(findTestObject('UC001/Page_Andima MID/input_'), 10)

WebUI.setText(findTestObject('UC001/Page_Andima MID/input_'), GlobalVariable.VALID_FORMAT_PASSWORD)

WebUI.waitForElementClickable(findTestObject('UC001/Page_Andima MID/btn_EyeToggle'), 10)

def eyeButton = WebUI.findWebElement(findTestObject('UC001/Page_Andima MID/btn_EyeToggle'), 10)

Actions actions = new Actions(DriverFactory.getWebDriver())

actions.clickAndHold(eyeButton).perform()

WebUI.verifyElementAttributeValue(findTestObject('UC001/Page_Andima MID/input_'), 'type', 'text', 10)

actions.release().perform()

WebUI.verifyElementAttributeValue(findTestObject('UC001/Page_Andima MID/input_'), 'type', 'password', 10)

WebUI.closeBrowser()