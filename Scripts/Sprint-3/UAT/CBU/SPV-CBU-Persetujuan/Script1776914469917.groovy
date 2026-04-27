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

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Persetujuan/Page_Dashboard/div_Persetujuan'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Persetujuan/Page_Dashboard/div_Collection  Recovery'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Persetujuan/Page_Dashboard/a_Pemeriksaan Aset Tarikan'))

WebUI.setText(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Persetujuan/Page_PersetujuanAT/input_Tanggal Penugasan_b3-b1-b1-StartDate'), 
    '23-04-2026')

WebUI.setText(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Persetujuan/Page_PersetujuanAT/input__b3-b1-b1-EndDate'), 
    '23-04-2026')

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Persetujuan/Page_PersetujuanAT/select_Pilih OpsiSEMARANGSURABAYAJAKARTA GR_05f5b9'), 
    '14', true)

WebUI.selectOptionByValue(findTestObject('Sprint-3/CBU/SPV-CBU-Persetujuan/Page_PersetujuanAT/select_b3-b1-b1-DropdownStatus'), 
    '0', false)

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Persetujuan/Page_PersetujuanAT/button_Cari'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Persetujuan/Page_PersetujuanAT/button_Persetujuan'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Persetujuan/Page_PersetujuanDetailAT/span_PEMERIKSAAN ASET TARIKAN'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Persetujuan/Page_PersetujuanDetailAT/select_Pilih OpsiDisetujuiDikembalikan'), 
    '0', true)

WebUI.setText(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Persetujuan/Page_PersetujuanDetailAT/textarea_Catatan_b3-b10-ApprovalRemarks'), 
    'Done, bisa dilanjut')

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Persetujuan/Page_PersetujuanDetailAT/button_Submit'))

WebUI.selectOptionByValue(findTestObject('Sprint-3/CBU/SPV-CBU-Persetujuan/Page_PersetujuanAT/select_b3-b1-b1-DropdownStatus'), 
    '1', false)

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Persetujuan/Page_PersetujuanAT/button_Cari'))

WebUI.delay(3)

