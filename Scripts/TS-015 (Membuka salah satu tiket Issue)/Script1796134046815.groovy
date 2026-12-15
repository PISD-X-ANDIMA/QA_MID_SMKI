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

WebUI.click(findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/div_PT. ANDIMATRANSPORTINDOSelamat Malam,Silakan'))

WebUI.setText(findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/input_nameandima.co.id'), GlobalVariable.Email)

WebUI.setText(findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/input_'), GlobalVariable.Password)

WebUI.click(findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/button_MASUK'))

WebUI.verifyElementPresent(findTestObject('Tampilan Issue Board/Page_Andima MID/Page_Andima MID/Login verify'), GlobalVariable.Wait5detik)

WebUI.click(findTestObject('Tampilan Issue Board/Page_Andima MID/div_MIDManagement Information DashboardAnalisis'))

WebUI.click(findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/a_Papan Issue'))

WebUI.click(findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/button_Lihat tabel'))

WebUI.verifyElementPresent(findTestObject('Verify/Papan Issue/Papapn Issue'), GlobalVariable.Wait5detik)

WebUI.setText(findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/input_Cari kode tiket _ issue'), GlobalVariable.KodeTiket2)

WebUI.click(findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/spy_tabel/th_TKT-9C9A178862'))

WebUI.verifyElementPresent(findTestObject('Verify/Papan Issue/Tiket (1)/Tiket Issue'), GlobalVariable.Wait5detik)

WebUI.click(findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/spy_tabel/dialog_Detail IssueIssuekaryawan kantor seb_f4e55c'))

WebUI.click(findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/spy_tabel/div_Issuekaryawan kantor sebelah ributDiter_234dc5'))

WebUI.click(findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/button_Tutup'))

WebUI.closeBrowser()

