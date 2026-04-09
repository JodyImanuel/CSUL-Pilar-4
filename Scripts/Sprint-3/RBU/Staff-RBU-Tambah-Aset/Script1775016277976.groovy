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

WebUI.callTestCase(findTestCase('Login/Staff-RBU'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Tambah-Aset/Page_Dashboard/div_Monitoring  Review'))

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Tambah-Aset/Page_Dashboard/div_Collection  Recovery'))

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Tambah-Aset/Page_Dashboard/a_Pemeriksaan Aset Tarikan'))

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Tambah-Aset/Page_MonitoringReviewAT/button_Pemeriksaan Aset'))

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Tambah-Aset/Page_MonitoringReviewAT/input_No Kontrak_b3-b2-b6-Input_NoKontrak2'))

WebUI.setText(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Tambah-Aset/Page_MonitoringReviewAT/input_No. Kontrak_b3-b2-b6-Input_NoKontrak'), 
    '21102201999')

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Tambah-Aset/Page_MonitoringReviewAT/button_Cari'))

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Tambah-Aset/Page_MonitoringReviewAT/button_Tambah'))

WebUI.setText(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Tambah-Aset/Page_MonitoringReviewAT/input_Tanggal Repossess_b3-b2-b6-Input_Tang_4f39bc'), 
    '02-04-2026')

WebUI.setText(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Tambah-Aset/Page_MonitoringReviewAT/input_Asset_b3-b2-b6-Input_Asset'), 
    'DAIHATSU-AYLA-1.0 D PLUS M/T')

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Tambah-Aset/Page_MonitoringReviewAT/select_Pilih Opsi.machineriesland and build_ae3337'), 
    '2', true)

WebUI.setText(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Tambah-Aset/Page_MonitoringReviewAT/input_chassis no_b3-b2-b6-Input_NoSerial1'), 
    'LZA123132242')

WebUI.setText(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Tambah-Aset/Page_MonitoringReviewAT/input_engine no_b3-b2-b6-Input_NoSerial2'), 
    'BZ1232386A')

WebUI.setText(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Tambah-Aset/Page_MonitoringReviewAT/input_license plate_b3-b2-b6-Input_NoPolisi'), 
    'B54YNG')

WebUI.setText(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Tambah-Aset/Page_MonitoringReviewAT/input_Tahun Aset_b3-b2-b6-Input_TahunAset'), 
    '2015')

WebUI.setText(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Tambah-Aset/Page_MonitoringReviewAT/input_Lokasi Aset_b3-b2-b6-Input_LokasiAset'), 
    'Tanggerang Kota')

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Tambah-Aset/Page_MonitoringReviewAT/button_Tambahkan'))

WebUI.verifyElementVisible(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Tambah-Aset/Page_MonitoringReviewAT/div_Apakah Anda yakin ingin menambahkan ase_76904b'), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Tambah-Aset/Page_MonitoringReviewAT/button_Tambahkan_1'))

WebUI.delay(3)

WebUI.closeBrowser()

WebUI.callTestCase(findTestCase('Login/SPV-RBU'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Tambah-Aset/Page_Dashboard/div_Monitoring  Review'))

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Tambah-Aset/Page_Dashboard/div_Collection  Recovery'))

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Tambah-Aset/Page_Dashboard/a_Pemeriksaan Aset Tarikan'))

WebUI.setText(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Tambah-Aset/Page_MonitoringReviewAT/input_Tanggal Reposses_b3-b1-b1-StartDate'), 
    '02-04-2026')

WebUI.setText(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Tambah-Aset/Page_MonitoringReviewAT/input__b3-b1-b1-EndDate'), 
    '02-04-2026')

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Tambah-Aset/Page_MonitoringReviewAT/select_Pilih OpsiSEMARANGSURABAYAJAKARTA GR_05f5b9'), 
    '24', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Tambah-Aset/Page_MonitoringReviewAT/select_Pilih OpsiBaruPenugasanDalam ProsesM_e7f10e'), 
    '0', true)

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Tambah-Aset/Page_MonitoringReviewAT/button_Cari_1'))

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Tambah-Aset/Page_MonitoringReviewAT/input_Action_b3-b1-l1_0-163_0-Checkbox2'))

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Tambah-Aset/Page_MonitoringReviewAT/button_Assign'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Tambah-Aset/Page_MonitoringReviewAT/div_AssignmentPenugasanTipe TugasTugas Hari_2fee17'), 
    5)

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Tambah-Aset/Page_MonitoringReviewAT/button_Assign_1'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Tambah-Aset/Page_MonitoringReviewAT/select_Pilih OpsiBaruPenugasanDalam ProsesM_e7f10e'), 
    '1', true)

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Tambah-Aset/Page_MonitoringReviewAT/button_Cari_1'))

WebUI.delay(3)

