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

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Assign-PIC/Page_Dashboard/div_Tindak Lanjut'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Assign-PIC/Page_Dashboard/div_Collection  Recovery'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Assign-PIC/Page_Dashboard/a_Pemeriksaan Aset Tarikan'))

WebUI.setText(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutAT/input_Tanggal Penugasan_b3-b2-b1-StartDate'), 
    '23-04-2026')

WebUI.setText(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutAT/input__b3-b2-b1-EndDate'), 
    '23-04-2026')

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutAT/select_Pilih OpsiSEMARANGSURABAYAJAKARTA GR_05f5b9'), 
    '14', true)

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutAT/button_Cari'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutAT/button_Tindak Lanjut'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetailAT/input_Tindak Lanjut_b3-b1-b6-l1_0-199_0-Checkbox2'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetailAT/input_Tindak Lanjut_b3-b1-b6-l1_0-313_1-Checkbox2'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetailAT/button_Kirim Tindak Lanjut'))

WebUI.setText(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetailAT/input_Nama Karyawan_b3-b1-b9-b2-NamaKaryawan'), 
    'Fatimah AZ')

WebUI.setText(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetailAT/input_Jabatan Karyawan_b3-b1-b9-b2-NamaKaryawan2'), 
    'IT Business Partner')

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetailAT/button_Cari'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetailAT/input_Tambah_b3-b1-b9-l1_0-342_0-IsPICUtama'))

WebUI.executeJavaScript('document.body.style.transform=\'scale(0.9)\'; document.body.style.transformOrigin=\'0 0\';', null)

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetailAT/button_Kirim Tindak Lanjut_1'))

WebUI.executeJavaScript('document.body.style.transform=\'none\'; document.body.style.transformOrigin=\'initial\';', null)

WebUI.verifyElementPresent(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetailAT/div_Apakah Anda yakin ingin mengirimkan tin_b488dd'), 
    10)

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetailAT/button_Kirim Tindak Lanjut_2'))

WebUI.delay(3)

