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

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/SPV-RBU-Assign-PIC/Page_Dashboard/div_Tindak Lanjut'))

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/SPV-RBU-Assign-PIC/Page_Dashboard/div_Collection  Recovery'))

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/SPV-RBU-Assign-PIC/Page_Dashboard/a_Pemeriksaan Aset Tarikan'))

WebUI.setText(findTestObject('Object Repository/Sprint-3/RBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutAT/input_Tanggal Penugasan_b3-b2-b1-StartDate'), 
    '23-04-2026')

WebUI.setText(findTestObject('Object Repository/Sprint-3/RBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutAT/input__b3-b2-b1-EndDate'), 
    '23-04-2026')

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/RBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutAT/select_Pilih OpsiBALI ABU 1BANDUNG ABU 1BAN_e1d45f'), 
    '24', true)

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutAT/button_Cari'))

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutAT/button_Tindak Lanjut'))

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutDetailAT/button_Tindak Lanjut'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/RBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutPersetujuanAT/select_Select a categorySelesaiSedang Berja_127797'), 
    '0', true)

WebUI.setText(findTestObject('Object Repository/Sprint-3/RBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutPersetujuanAT/textarea_Catatan_b3-b1-l1-333_0-b2-TextArea_804acb'), 
    'Done, Approve')

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutPersetujuanAT/button_Submit'))

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutDetailAT/button_Tindak Lanjut_1'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/RBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutPersetujuanAT/select_Select a categorySelesaiSedang Berja_127797_1'), 
    '0', true)

WebUI.setText(findTestObject('Object Repository/Sprint-3/RBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutPersetujuanAT/textarea_Catatan_b3-b1-l1-1068_0-b2-TextAre_dbc91e'), 
    'Done, Approve ya')

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutPersetujuanAT/button_Submit'))

WebUI.delay(3)

