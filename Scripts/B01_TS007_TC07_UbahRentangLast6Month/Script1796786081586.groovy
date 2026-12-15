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

WebUI.click(findTestObject('Page_ANDIMA HRMS/button_Per 3 Bulan'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/button_Per 6 Bulan'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/button_Per 3 Bulan'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/button_Per Tahun'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/span_2026'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/button_2025'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/svg_h-3.5 w-3.5 shrink-0 fill-none stroke-curren'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/button_2024'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/span_'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/button_Per Bulan'))

WebUI.setText(findTestObject('Page_ANDIMA HRMS/input_text-sm rounded-lg h-10 bg-slate-50 font-s'), '2026-06')

WebUI.click(findTestObject('Page_ANDIMA HRMS/span__1'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/button_Rentang Tanggal'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/svg_lucide lucide-calendar-days h-4 w-4 shrink-0'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/svg_lucide lucide-chevron-down h-3 w-3 shrink-0'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/button_sales-full-start-date-month-6'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/button_sales-full-start-date-day-2026-06-01'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/button_sales-full-end-date'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/svg_lucide lucide-chevron-down h-3 w-3 shrink-0_1'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/button_sales-full-end-date-month-8'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/button_sales-full-end-date-day-2026-08-01'))

WebUI.delay(3)

