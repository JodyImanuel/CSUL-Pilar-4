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

WebUI.callTestCase(findTestCase('Login/PIC'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.navigateToUrl('https://sakti-sandbox.csulfinance.com/CSUL_RCU/')

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/CBU-PIC-Assign-Task/Page_Dashboard/div_Tindak Lanjut'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/CBU-PIC-Assign-Task/Page_Dashboard/div_Collection  Recovery'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/CBU-PIC-Assign-Task/Page_Dashboard/a_Pemeriksaan Aset Tarikan'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/CBU/CBU-PIC-Assign-Task/Page_TindakLanjutAT/select_Pilih OpsiCorporate Business UnitRet_46a7ca'), 
    '0', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/CBU/CBU-PIC-Assign-Task/Page_TindakLanjutAT/select_Pilih OpsiMenunggu PersetujuanDikemb_1812a2'), 
    '4', true)

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/CBU-PIC-Assign-Task/Page_TindakLanjutAT/button_Cari'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/CBU-PIC-Assign-Task/Page_TindakLanjutAT/button_Tindak Lanjut'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/CBU-PIC-Assign-Task/Page_TindakLanjutDetailAT/a_View Detail'))

WebUI.setText(findTestObject('Object Repository/Sprint-3/CBU/CBU-PIC-Assign-Task/Page_TindakLanjutDetailAT/input_Tenggat Waktu Penyelesaian_b3-b2-b6-b_dc1c5c'), 
    '31-03-2026')

WebUI.setText(findTestObject('Object Repository/Sprint-3/CBU/CBU-PIC-Assign-Task/Page_TindakLanjutDetailAT/textarea_Tindak Lanjut_b3-b2-b6-b6-TextArea_422556'), 
    'Done')

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/CBU-PIC-Assign-Task/Page_TindakLanjutDetailAT/button_Unggah'))

WebUI.uploadFile(findTestObject('Object Repository/Sprint-3/CBU/CBU-PIC-Assign-Task/Page_TindakLanjutDetailAT/div_Drag  drop files orBrowseSupported form_db4dee'), 
    Lorem1)

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/CBU-PIC-Assign-Task/Page_TindakLanjutDetailAT/button_Unggah_1'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/CBU-PIC-Assign-Task/Page_TindakLanjutDetailAT/button_Submit'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/CBU-PIC-Assign-Task/Page_TindakLanjutDetailAT/a_View Detail_1'))

WebUI.setText(findTestObject('Object Repository/Sprint-3/CBU/CBU-PIC-Assign-Task/Page_TindakLanjutDetailAT/input_Tenggat Waktu Penyelesaian_b3-b2-b6-b_dc1c5c'), 
    '31-03-2026')

WebUI.setText(findTestObject('Object Repository/Sprint-3/CBU/CBU-PIC-Assign-Task/Page_TindakLanjutDetailAT/textarea_Tindak Lanjut_b3-b2-b6-b6-TextArea_422556'), 
    'Done')

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/CBU-PIC-Assign-Task/Page_TindakLanjutDetailAT/button_Unggah'))

WebUI.uploadFile(findTestObject('Object Repository/Sprint-3/CBU/CBU-PIC-Assign-Task/Page_TindakLanjutDetailAT/div_Drag  drop files orBrowseSupported form_db4dee'), 
    Lorem2)

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/CBU-PIC-Assign-Task/Page_TindakLanjutDetailAT/button_Unggah_1'), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/CBU-PIC-Assign-Task/Page_TindakLanjutDetailAT/button_Submit'))

