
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
	findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/input_nameandima.co.id'),
	GlobalVariable.Wait10detik
)

WebUI.setText(
	findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/input_nameandima.co.id'),
	GlobalVariable.Email
)

WebUI.setText(
	findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/input_'),
	GlobalVariable.Password
)

WebUI.click(
	findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/button_MASUK')
)

WebUI.delay(GlobalVariable.Wait2detik)


// =============================================
// 3. VERIFIKASI LOGIN
// =============================================

WebUI.verifyElementPresent(
	findTestObject('Tampilan Issue Board/Page_Andima MID/Page_Andima MID/Login verify'),
	GlobalVariable.Wait5detik
)


// =============================================
// 4. MASUK KE HALAMAN PAPAN ISSUE
// =============================================

WebUI.click(
	findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/div_MIDManagement Information DashboardAnalisis')
)

WebUI.click(
	findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/a_Papan Issue')
)

WebUI.delay(GlobalVariable.Wait2detik)


// =============================================
// 5. MEMBUKA TAMPILAN TABEL
// =============================================

WebUI.click(
	findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/button_Lihat tabel')
)

WebUI.delay(GlobalVariable.Wait2detik)


// =============================================
// 6. VERIFIKASI TABEL PAPAN ISSUE
// =============================================

WebUI.verifyElementPresent(
	findTestObject('Verify/Papan Issue/Papapn Issue'),
	GlobalVariable.Wait5detik
)


// =============================================
// 7. PENCARIAN BERDASARKAN DEPARTEMEN
// =============================================

WebUI.waitForElementVisible(
	findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/input_Cari kode tiket _ issue'),
	GlobalVariable.Wait10detik
)

WebUI.clearText(
	findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/input_Cari kode tiket _ issue')
)

WebUI.setText(
	findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/input_Cari kode tiket _ issue'),
	GlobalVariable.SearchDepart
)

WebUI.delay(GlobalVariable.Wait2detik)

WebUI.verifyElementPresent(
	findTestObject('Verify/Papan Issue/Papapn Issue'),
	GlobalVariable.Wait5detik
)


// =============================================
// 8. PENCARIAN BERDASARKAN PIC
// =============================================

WebUI.waitForElementVisible(
	findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/input_Cari kode tiket _ issue'),
	GlobalVariable.Wait10detik
)

WebUI.clearText(
	findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/input_Cari kode tiket _ issue')
)

WebUI.setText(
	findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/input_Cari kode tiket _ issue'),
	GlobalVariable.SearchPIC
)

WebUI.delay(GlobalVariable.Wait2detik)

WebUI.verifyElementPresent(
	findTestObject('Verify/Papan Issue/Papapn Issue'),
	GlobalVariable.Wait5detik
)


// =============================================
// 9. PENCARIAN BERDASARKAN TANGGAL
// =============================================

WebUI.waitForElementVisible(
	findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/input_Cari kode tiket _ issue'),
	GlobalVariable.Wait10detik
)

WebUI.clearText(
	findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/input_Cari kode tiket _ issue')
)

WebUI.setText(
	findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/input_Cari kode tiket _ issue'),
	GlobalVariable.SearchTanggal
)

WebUI.delay(GlobalVariable.Wait2detik)

WebUI.verifyElementPresent(
	findTestObject('Verify/Papan Issue/Papapn Issue'),
	GlobalVariable.Wait5detik
)


// =============================================
// 10. PENCARIAN BERDASARKAN PRIORITY
// =============================================

WebUI.waitForElementVisible(
	findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/input_Cari kode tiket _ issue'),
	GlobalVariable.Wait10detik
)

WebUI.clearText(
	findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/input_Cari kode tiket _ issue')
)

WebUI.setText(
	findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/input_Cari kode tiket _ issue'),
	GlobalVariable.SearchPriority
)

WebUI.delay(GlobalVariable.Wait2detik)

WebUI.verifyElementPresent(
	findTestObject('Verify/Papan Issue/Papapn Issue'),
	GlobalVariable.Wait5detik
)


// =============================================
// 11. PENCARIAN BERDASARKAN STATUS
// =============================================

WebUI.waitForElementVisible(
	findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/input_Cari kode tiket _ issue'),
	GlobalVariable.Wait10detik
)

WebUI.clearText(
	findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/input_Cari kode tiket _ issue')
)

WebUI.setText(
	findTestObject('Tampilan Issue Board/Page_Andima MID/Record_Tabel_Issue/input_Cari kode tiket _ issue'),
	GlobalVariable.SearchStatus
)

WebUI.delay(GlobalVariable.Wait2detik)

WebUI.verifyElementPresent(
	findTestObject('Verify/Papan Issue/Papapn Issue'),
	GlobalVariable.Wait5detik
)


// =============================================
// 12. SCREENSHOT HASIL PENGUJIAN
// =============================================

WebUI.takeScreenshot()


// =============================================
// 13. MENUTUP BROWSER
// =============================================

WebUI.closeBrowser()
