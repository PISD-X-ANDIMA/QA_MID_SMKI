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

WebUI.navigateToUrl('https://pisd-andima.vercel.app/login')

WebUI.setText(findTestObject('Page_Login  ANDIMA HRMS/input_nameandima.co.id'), 'louisawedaring@andima.co.id')

WebUI.setText(findTestObject('Page_Login  ANDIMA HRMS/input_'), GlobalVariable.password)

WebUI.click(findTestObject('Page_Login  ANDIMA HRMS/button_LOGIN'))

WebUI.click(findTestObject('Page_Pilih Modul/div_flex h-8 w-8 items-center justify-center rou'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/span_Kinerja Penjualan'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/svg_Jun 2026Jul 2026Agu 2026Rp0 jtRp60 jtRp120 j'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/h2_sales-title'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/p_Rp 474,7 jt'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/p_Total Laba'))

WebUI.doubleClick(findTestObject('Page_ANDIMA HRMS/p_Total Laba'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/p_Rp 224,2 jt'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/p_Total Tagihan Belum Lunas'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/p_Terlambat _ CCR'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/p_Rp 224,2 jt_1'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/svg_Jun 2026Jul 2026Agu 2026Rp0 jtRp60 jtRp120 j'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/h3_Deskripsi'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/p_Total laba meningkat 49,8_ selama periode Jun'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/p_Total Rp 224,2 jt  307 data tagihan'))

WebUI.delay(3)

