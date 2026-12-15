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

WebUI.setText(findTestObject('TC UC MIDB C01/TC10 Menghapus Kata Kunci saat Filter Department Masih Aktif/Page_Andima SMKI/input_nameandima.co.id'), 
    GlobalVariable.Email1)

WebUI.setText(findTestObject('TC UC MIDB C01/TC10 Menghapus Kata Kunci saat Filter Department Masih Aktif/Page_Andima SMKI/input_'), 
    GlobalVariable.Pass1)

WebUI.click(findTestObject('TC UC MIDB C01/TC10 Menghapus Kata Kunci saat Filter Department Masih Aktif/Page_Andima SMKI/button_MASUK'))

WebUI.click(findTestObject('TC UC MIDB C01/TC10 Menghapus Kata Kunci saat Filter Department Masih Aktif/Page_Andima SMKI/button_landing-module-it'))

WebUI.click(findTestObject('TC UC MIDB C01/TC10 Menghapus Kata Kunci saat Filter Department Masih Aktif/Page_Andima SMKI/button_Riwayat Aktivitas'))

WebUI.delay(10)

WebUI.click(findTestObject('TC UC MIDB C01/TC10 Menghapus Kata Kunci saat Filter Department Masih Aktif/Page_Andima SMKI/svg_h-3.5 w-3.5 shrink-0 fill-none stroke-curren'))

WebUI.click(findTestObject('TC UC MIDB C01/TC10 Menghapus Kata Kunci saat Filter Department Masih Aktif/Page_Andima SMKI/button_Sumber Daya Manusia  Budaya'))

WebUI.setText(findTestObject('TC UC MIDB C01/TC10 Menghapus Kata Kunci saat Filter Department Masih Aktif/Page_Andima SMKI/input_Cari nama atau email karyawan'), 
    'delta')

WebUI.sendKeys(findTestObject('TC UC MIDB C01/TC10 Menghapus Kata Kunci saat Filter Department Masih Aktif/Page_Andima SMKI/input_Cari nama atau email karyawan'), 
    Keys.chord(Keys.ENTER))

WebUI.setText(findTestObject('TC UC MIDB C01/TC10 Menghapus Kata Kunci saat Filter Department Masih Aktif/Page_Andima SMKI/input_Cari nama atau email karyawan'), 
    '')

WebUI.delay(3)

WebUI.rightClick(findTestObject('TC UC MIDB C01/TC10 Menghapus Kata Kunci saat Filter Department Masih Aktif/Page_Andima SMKI/th_NAMA KARYAWAN'))

WebUI.assertElementPresent(findTestObject('TC UC MIDB C01/TC10 Menghapus Kata Kunci saat Filter Department Masih Aktif/Page_Andima SMKI/th_NAMA KARYAWAN'), 
    0)

WebUI.closeBrowser()

