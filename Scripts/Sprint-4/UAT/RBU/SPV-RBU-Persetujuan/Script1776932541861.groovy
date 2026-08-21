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

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Persetujuan/Page_Dashboard/div_Persetujuan'))

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Persetujuan/Page_Dashboard/div_Collection  Recovery'))

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Persetujuan/Page_Dashboard/a_Mobile Collection'))

WebUI.setText(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Persetujuan/Page_PersetujuanMC/input_Tanggal Penugasan_b3-b1-b1-StartDate'), 
    '23-07-2026')

WebUI.setText(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Persetujuan/Page_PersetujuanMC/input__b3-b1-b1-EndDate'), 
    '23-07-2026')

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Persetujuan/Page_PersetujuanMC/select_Pilih OpsiBALI ABU 1BANDUNG ABU 1BAN_e1d45f'), 
    '24', true)

WebUI.selectOptionByValue(findTestObject('Sprint-4/RBU/SPV-RBU-Persetujuan/Page_PersetujuanMC/Page_PersetujuanMC/select_Pilih Status'), 
    '2', false)

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Persetujuan/Page_PersetujuanMC/button_Cari'))

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Persetujuan/Page_PersetujuanMC/button_Persetujuan'))

WebUI.click(findTestObject('Sprint-4/RBU/SPV-RBU-Persetujuan/Page_PersetujuanMC/Page_PersetujuanMC/button_Lihat Dokumen'))

WebUI.click(findTestObject('Sprint-4/RBU/SPV-RBU-Persetujuan/Page_PersetujuanDetailMC/span_download dokumen popup'))

WebUI.delay(5)

WebUI.click(findTestObject('Sprint-4/RBU/SPV-RBU-Persetujuan/Page_PersetujuanDetailMC/button_Tutup'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Persetujuan/Page_PersetujuanDetailMC/select_Pilih OpsiDisetujuiDikembalikan'), 
    '1', true)

WebUI.setText(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Persetujuan/Page_PersetujuanDetailMC/textarea_Catatan_b3-b1-b4-TextArea_Remark'), 
    'saya tindak lanjut ya')

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Persetujuan/Page_PersetujuanDetailMC/button_Submit'))

WebUI.selectOptionByValue(findTestObject('Sprint-4/RBU/SPV-RBU-Persetujuan/Page_PersetujuanMC/Page_PersetujuanMC/select_Pilih Status'), 
    '1', false)

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Persetujuan/Page_PersetujuanMC/button_Cari'))

WebUI.delay(3)

