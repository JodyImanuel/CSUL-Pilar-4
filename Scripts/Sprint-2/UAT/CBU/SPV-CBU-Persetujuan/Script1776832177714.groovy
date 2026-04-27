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

WebUI.callTestCase(findTestCase('Login/UAT/SPV-CBU'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Sprint-1/UAT/CBU/SPV-CBU-Persetujuan/Page_Dashboard/Persetujuan'))

WebUI.click(findTestObject('Sprint-1/UAT/CBU/SPV-CBU-Persetujuan/Page_Dashboard/collection and Recovery'))

WebUI.click(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Persetujuan/Page_Dashboard/a_Surat Tugas  Surat Kuasa'))

WebUI.setText(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Persetujuan/Page_PersetujuanSTSK/input_b3-b1-b1-StartDate'), '22-04-2026')

WebUI.setText(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Persetujuan/Page_PersetujuanSTSK/input_b3-b1-b1-EndDate'), '22-04-2026')

WebUI.selectOptionByValue(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Persetujuan/Page_PersetujuanSTSK/select_b3-b1-b1-DropdownCabang'), 
    '14', false)

WebUI.selectOptionByValue(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Persetujuan/Page_PersetujuanSTSK/select_Pilih Opsi_status'), 
    '0', false)

WebUI.click(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Persetujuan/Page_PersetujuanSTSK/button_Cari'))

WebUI.click(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Persetujuan/Page_PersetujuanSTSK/button_Persetujuan'))

WebUI.click(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Persetujuan/Page_PersetujuanDetailSTSK/span_surat_kuasa'))

WebUI.selectOptionByValue(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Persetujuan/Page_PersetujuanDetailSTSK/select_Status'), 
    '0', false)

WebUI.setText(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Persetujuan/Page_PersetujuanDetailSTSK/textarea_Catatan'), 'Bisa dilanjut ya')

WebUI.click(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Persetujuan/Page_PersetujuanDetailSTSK/button_Submit'))

WebUI.selectOptionByValue(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Persetujuan/Page_PersetujuanSTSK/select_Pilih Opsi_status'), 
    '1', false)

WebUI.click(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Persetujuan/Page_PersetujuanSTSK/button_Cari'))

WebUI.delay(3)

