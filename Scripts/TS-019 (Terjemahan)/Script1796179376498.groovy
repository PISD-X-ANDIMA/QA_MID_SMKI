
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable


// =============================================
// 1. MEMBUKA BROWSER
// =============================================

WebUI.openBrowser(null)

WebUI.maximizeWindow()

WebUI.navigateToUrl(GlobalVariable.HalamanURL)


// =============================================
// 2. LOGIN KE APLIKASI
// =============================================

WebUI.waitForElementVisible(
	findTestObject('Tampilan Issue Board/Page_Andima MID/input_nameandima.co.id'),
	GlobalVariable.Wait10detik
)

WebUI.setText(
	findTestObject('Tampilan Issue Board/Page_Andima MID/input_nameandima.co.id'),
	GlobalVariable.Email
)

WebUI.setText(
	findTestObject('Tampilan Issue Board/Page_Andima MID/input_'),
	GlobalVariable.Password
)

WebUI.click(
	findTestObject('Tampilan Issue Board/Page_Andima MID/button_MASUK')
)


// =============================================
// 3. VERIFIKASI LOGIN
// =============================================

WebUI.waitForElementVisible(
	findTestObject('Tampilan Issue Board/Page_Andima MID/Page_Andima MID/Login verify'),
	GlobalVariable.Wait10detik
)

WebUI.verifyElementPresent(
	findTestObject('Tampilan Issue Board/Page_Andima MID/Page_Andima MID/Login verify'),
	GlobalVariable.Wait10detik
)

WebUI.delay(GlobalVariable.Wait2detik)


// =============================================
// 4. MASUK KE HALAMAN PAPAN ISSUE
// =============================================

WebUI.click(
	findTestObject('Tampilan Issue Board/Page_Andima MID/div_MIDManagement Information DashboardAnalisis')
)

WebUI.click(
	findTestObject('Tampilan Issue Board/Page_Andima MID/a_Papan Issue')
)


// =============================================
// 5. MEMBUKA TAMPILAN TABEL
// =============================================

WebUI.click(
	findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/Record/button_Lihat tabel')
)

WebUI.delay(GlobalVariable.Wait3detik)


// =============================================
// 6. MENGUBAH BAHASA KE INGGRIS
// =============================================

WebUI.waitForElementClickable(
	findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/Record/button_EN'),
	GlobalVariable.Wait10detik
)

WebUI.click(
	findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/Record/button_EN')
)

WebUI.delay(GlobalVariable.Wait3detik)


// =============================================
// 7. MENGUBAH BAHASA KE INDONESIA
// =============================================

WebUI.waitForElementClickable(
	findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/Record/button_ID'),
	GlobalVariable.Wait10detik
)

WebUI.click(
	findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/Record/button_ID')
)

WebUI.delay(GlobalVariable.Wait3detik)


// =============================================
// 8. TOGGLE NAVIGATION
// =============================================

WebUI.waitForElementClickable(
	findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/Record/button_Toggle navigation'),
	GlobalVariable.Wait10detik
)

WebUI.click(
	findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/Record/button_Toggle navigation')
)

WebUI.delay(GlobalVariable.Wait2detik)


// =============================================
// 9. SCREENSHOT
// =============================================

WebUI.takeScreenshot()


// =============================================
// 10. MENUTUP BROWSER
// =============================================

WebUI.closeBrowser()
