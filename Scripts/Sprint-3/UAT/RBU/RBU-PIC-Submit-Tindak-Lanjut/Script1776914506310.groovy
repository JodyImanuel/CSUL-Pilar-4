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

WebUI.callTestCase(findTestCase('Login/UAT/PIC'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_Dashboard/div_Tindak Lanjut'))

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_Dashboard/div_Collection  Recovery'))

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_Dashboard/a_Pemeriksaan Aset Tarikan'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutAT/select_Pilih OpsiCorporate Business UnitRet_46a7ca'), 
    '1', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutAT/select_Pilih OpsiBALI ABU 1BANDUNG ABU 1BAN_e1d45f'), 
    '24', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutAT/select_Pilih OpsiMenunggu PersetujuanDikemb_1812a2'), 
    '4', true)

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutAT/button_Cari'))

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutAT/button_Tindak Lanjut'))

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutDetailAT/a_View Detail'))

WebUI.setText(findTestObject('Object Repository/Sprint-3/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutDetailAT/input_Tenggat Waktu Penyelesaian_b3-b2-b6-b_dc1c5c'), 
    '23-04-2026')

WebUI.setText(findTestObject('Object Repository/Sprint-3/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutDetailAT/textarea_Tindak Lanjut_b3-b2-b6-b6-TextArea_422556'), 
    'Done yap - PIC')

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutDetailAT/button_Unggah'))

WebUI.uploadFile(findTestObject('Object Repository/Sprint-3/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutDetailAT/div_Drag  drop files orBrowseSupported form_db4dee'), 
    Lorem1)

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutDetailAT/button_Unggah_1'))

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutDetailAT/button_Submit'))

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutDetailAT/a_View Detail_1'))

WebUI.setText(findTestObject('Object Repository/Sprint-3/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutDetailAT/input_Tenggat Waktu Penyelesaian_b3-b2-b6-b_dc1c5c'), 
    '23-04-2026')

WebUI.setText(findTestObject('Object Repository/Sprint-3/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutDetailAT/textarea_Tindak Lanjut_b3-b2-b6-b6-TextArea_422556'), 
    'Done ya - PIC')

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutDetailAT/button_Unggah'))

WebUI.uploadFile(findTestObject('Object Repository/Sprint-3/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutDetailAT/div_Drag  drop files orBrowseSupported form_db4dee'), 
    Lorem1)

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutDetailAT/button_Unggah_1'))

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutDetailAT/button_Submit'))

WebUI.delay(3)

