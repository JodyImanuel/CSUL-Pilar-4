import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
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

WebUI.callTestCase(findTestCase('Login/UAT/SPV-RBU'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Assign-PIC/Page_Dashboard/div_Tindak Lanjut'))

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Assign-PIC/Page_Dashboard/div_Collection  Recovery'))

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Assign-PIC/Page_Dashboard/a_Mobile Collection'))

WebUI.setText(findTestObject('Sprint-4/RBU/SPV-RBU-Assign-PIC/Page_TindakLanjutMC/Page_TindakLanjutMC/input_StartDate'), 
    '23-07-2026')

WebUI.setText(findTestObject('Sprint-4/RBU/SPV-RBU-Assign-PIC/Page_TindakLanjutMC/Page_TindakLanjutMC/input__EndDate'), 
    '23-07-2026')

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutMC/select_Pilih OpsiBALI ABU 1BANDUNG ABU 1BAN_e1d45f'), 
    '24', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutMC/select_Pilih OpsiMenunggu PersetujuanDikemb_1812a2'), 
    '3', true)

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutMC/button_Cari'))

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutMC/button_Tindak Lanjut'))

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutDetailMC/button_Tindak Lanjut'))

WebUI.click(findTestObject('Sprint-4/RBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutPersetujuanMC/Page_TindakLanjutPersetujuanMC/button_Lihat Dokumen'))

WebUI.click(findTestObject('Sprint-4/RBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutPersetujuanMC/Page_TindakLanjutPersetujuanMC/span_Download dokumen popup'))

WebUI.delay(5)

WebUI.click(findTestObject('Sprint-4/RBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutPersetujuanMC/Page_TindakLanjutPersetujuanMC/button_Tutup'))

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutPersetujuanMC/button_Lihat Tanggapan'))

WebUI.delay(5)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutPersetujuanMC/select_Select a categorySelesaiSedang Berja_127797'), 
    '0', true)

WebUI.setText(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutPersetujuanMC/textarea_Catatan_b3-b1-l1-319_0-b2-TextArea_09b8a4'), 
    'Okay good job, saya selesaikan ya')

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutPersetujuanMC/button_Submit'))

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutDetailMC/button_Tindak Lanjut'))

WebUI.delay(3)

