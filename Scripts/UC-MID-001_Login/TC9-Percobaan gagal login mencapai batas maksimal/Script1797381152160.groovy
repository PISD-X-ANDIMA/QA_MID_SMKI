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

WebUI.navigateToUrl(GlobalVariable.BASE_URL + '/login')

WebUI.setText(findTestObject('UC001/Page_Andima MID/input_nameandima.co.id'), GlobalVariable.IT_EMAIL_Nonaktif)

WebUI.setText(findTestObject('UC001/Page_Andima MID/input_'), GlobalVariable.WRONG_PASSWORD)

// Ulangi percobaan login sebanyak 5 kali
for (int i = 1; i <= 5; i++) {

    WebUI.waitForElementClickable(findTestObject('UC001/Page_Andima MID/button_MASUK'), 40)

    WebUI.click(findTestObject('UC001/Page_Andima MID/button_MASUK'))

    WebUI.comment('Percobaan login gagal ke-' + i)

    // Tunggu cooldown 30 detik sebelum percobaan berikutnya
    if (i < 5) {
        WebUI.delay(3)
    }
}

WebUI.closeBrowser()
