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

WebUI.setText(findTestObject('TC UC MIDB C01/TC22 Reset Filter Tanggal saat Pencarian dan Department Masih Aktif/input_nameandima.co.id'), 
    GlobalVariable.Email1)

WebUI.setText(findTestObject('TC UC MIDB C01/TC22 Reset Filter Tanggal saat Pencarian dan Department Masih Aktif/input_'), 
    GlobalVariable.Pass1)

WebUI.click(findTestObject('TC UC MIDB C01/TC22 Reset Filter Tanggal saat Pencarian dan Department Masih Aktif/button_MASUK'))

WebUI.click(findTestObject('TC UC MIDB C01/TC22 Reset Filter Tanggal saat Pencarian dan Department Masih Aktif/div_ITInformation Security ManagementManajemen k'))

WebUI.click(findTestObject('TC UC MIDB C01/TC22 Reset Filter Tanggal saat Pencarian dan Department Masih Aktif/button_Riwayat Aktivitas'))

WebUI.delay(3)

WebUI.setText(findTestObject('TC UC MIDB C01/TC22 Reset Filter Tanggal saat Pencarian dan Department Masih Aktif/input_Cari nama atau email karyawan'), 
    'delt')

WebUI.delay(3)

WebUI.click(findTestObject('TC UC MIDB C01/TC22 Reset Filter Tanggal saat Pencarian dan Department Masih Aktif/button_Filter departemen'))

WebUI.click(findTestObject('TC UC MIDB C01/TC22 Reset Filter Tanggal saat Pencarian dan Department Masih Aktif/button_Sumber Daya Manusia  Budaya'))

WebUI.click(findTestObject('TC UC MIDB C01/TC22 Reset Filter Tanggal saat Pencarian dan Department Masih Aktif/button_activity-start-date'))

WebUI.delay(3)

WebUI.click(findTestObject('TC UC MIDB C01/TC22 Reset Filter Tanggal saat Pencarian dan Department Masih Aktif/button_activity-start-date-day-2026-12-03'))

WebUI.click(findTestObject('TC UC MIDB C01/TC22 Reset Filter Tanggal saat Pencarian dan Department Masih Aktif/button_activity-end-date'))

WebUI.delay(3)

WebUI.click(findTestObject('TC UC MIDB C01/TC22 Reset Filter Tanggal saat Pencarian dan Department Masih Aktif/button_activity-end-date-day-2026-12-04'))

WebUI.click(findTestObject('TC UC MIDB C01/TC22 Reset Filter Tanggal saat Pencarian dan Department Masih Aktif/button_activity-end-date'))

WebUI.delay(3)

WebUI.click(findTestObject('TC UC MIDB C01/TC22 Reset Filter Tanggal saat Pencarian dan Department Masih Aktif/button_activity-end-date-clear'))

WebUI.click(findTestObject('TC UC MIDB C01/TC22 Reset Filter Tanggal saat Pencarian dan Department Masih Aktif/button_activity-start-date'))

WebUI.delay(3)

WebUI.click(findTestObject('TC UC MIDB C01/TC22 Reset Filter Tanggal saat Pencarian dan Department Masih Aktif/button_activity-start-date-clear'))

WebUI.click(findTestObject('TC UC MIDB C01/TC22 Reset Filter Tanggal saat Pencarian dan Department Masih Aktif/button_Atur ulang'))

WebUI.delay(3)

WebUI.delay(3)

WebUI.rightClick(findTestObject('TC UC MIDB C01/TC22 Reset Filter Tanggal saat Pencarian dan Department Masih Aktif/th_NAMA KARYAWAN'))

WebUI.assertElementPresent(findTestObject('TC UC MIDB C01/TC22 Reset Filter Tanggal saat Pencarian dan Department Masih Aktif/th_NAMA KARYAWAN'), 
    0)

WebUI.closeBrowser()

