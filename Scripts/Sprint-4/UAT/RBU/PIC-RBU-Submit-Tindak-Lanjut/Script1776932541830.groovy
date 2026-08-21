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

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_Dashboard/div_Tindak Lanjut'))

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_Dashboard/div_Collection  Recovery'))

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_Dashboard/a_Mobile Collection'))

WebUI.selectOptionByValue(findTestObject('Sprint-4/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutMC/select_Pilih_cabang'), 
    '24', false)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutMC/select_Pilih OpsiMenunggu PersetujuanDikemb_1812a2'), 
    '4', true)

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutMC/button_Cari'))

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutMC/a_View Detail'))

WebUI.setText(findTestObject('Object Repository/Sprint-4/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutMC/input_Tenggat Waktu Penyelesaian_b3-b2-b2-b_a95b8c'), 
    '31-07-2026')

WebUI.setText(findTestObject('Object Repository/Sprint-4/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutMC/textarea_Tindak Lanjut_b3-b2-b2-b7-TextArea_ac44a3'), 
    'sudah saya tindak lanjut ya pak')

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutMC/button_Unggah'))

WebUI.delay(7)

not_run: WebUI.uploadFile(findTestObject('Object Repository/Sprint-4/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutMC/div_Drag  drop files orBrowseSupported form_db4dee'), 
    Lorem1)

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutMC/button_Unggah_1'))

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutMC/button_Submit'))

not_run: WebUI.selectOptionByValue(findTestObject('Sprint-4/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutMC/select_Pilih_cabang'), 
    '24', false)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutMC/select_Pilih OpsiMenunggu PersetujuanDikemb_1812a2'), 
    '3', true)

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutMC/button_Cari'))

WebUI.delay(3)

