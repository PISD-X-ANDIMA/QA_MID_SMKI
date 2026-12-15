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

WebUI.setText(findTestObject('Penggunaan Filter/Page_Andima MID/input_nameandima.co.id'), GlobalVariable.Email)

WebUI.setText(findTestObject('Penggunaan Filter/Page_Andima MID/input_'), GlobalVariable.Password)

WebUI.click(findTestObject('Penggunaan Filter/Page_Andima MID/button_MASUK'))

WebUI.verifyElementPresent(findTestObject('Tampilan Issue Board/Page_Andima MID/Page_Andima MID/Login verify'), GlobalVariable.Wait5detik)

WebUI.click(findTestObject('Penggunaan Filter/Page_Andima MID/div_MIDManagement Information DashboardAnalisis'))

WebUI.click(findTestObject('Penggunaan Filter/Page_Andima MID/a_Papan Issue'))

WebUI.click(findTestObject('Penggunaan Filter/Page_Andima MID/button_Filter status issue'))

WebUI.click(findTestObject('Penggunaan Filter/Page_Andima MID/button_Baru'))

WebUI.verifyElementPresent(findTestObject('Verify/Status/Baru'), GlobalVariable.Wait5detik)

WebUI.click(findTestObject('Penggunaan Filter/Page_Andima MID/button_Filter status issue'))

WebUI.click(findTestObject('Penggunaan Filter/Page_Andima MID/button_Sedang Dikerjakan'))

WebUI.verifyElementPresent(findTestObject('Verify/Status/Sedang Dikerjakan'), GlobalVariable.Wait5detik)

WebUI.click(findTestObject('Penggunaan Filter/Page_Andima MID/button_Filter status issue'))

WebUI.click(findTestObject('Penggunaan Filter/Page_Andima MID/button_Dalam Peninjauan'))

WebUI.verifyElementPresent(findTestObject('Verify/Status/Dalam Peninjauan'), GlobalVariable.Wait5detik)

WebUI.click(findTestObject('Penggunaan Filter/Page_Andima MID/button_Filter status issue'))

WebUI.click(findTestObject('Penggunaan Filter/Page_Andima MID/button_Tertunda'))

WebUI.verifyElementPresent(findTestObject('Verify/Status/Tertunda'), GlobalVariable.Wait5detik)

WebUI.click(findTestObject('Penggunaan Filter/Page_Andima MID/button_Filter status issue'))

WebUI.click(findTestObject('Penggunaan Filter/Page_Andima MID/button_Selesai'))

WebUI.verifyElementPresent(findTestObject('Verify/Status/Selesai'), GlobalVariable.Wait5detik)

WebUI.click(findTestObject('Penggunaan Filter/Page_Andima MID/button_Filter status issue'))

WebUI.click(findTestObject('Penggunaan Filter/Page_Andima MID/button_Belum Dikerjakan'))

WebUI.verifyElementPresent(findTestObject('Verify/Status/Belum Dikerjakan'), GlobalVariable.Wait5detik)

WebUI.click(findTestObject('Penggunaan Filter/Page_Andima MID/button_Filter status issue'))

WebUI.click(findTestObject('Penggunaan Filter/Page_Andima MID/button_Semua Status'))

WebUI.verifyElementPresent(findTestObject('Verify/Status/Semua Status'), GlobalVariable.Wait5detik)

WebUI.delay(GlobalVariable.Wait2detik)

WebUI.closeBrowser()

