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

WebUI.callTestCase(findTestCase('Login/Staff-CBU'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Tambah-Asset/Page_Dashboard/div_Monitoring  Review (1)'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Tambah-Asset/Page_Dashboard/div_Collection  Recovery (1)'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Tambah-Asset/Page_Dashboard/a_Pemeriksaan Aset Tarikan (1)'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Tambah-Asset/Page_MonitoringReviewAT/button_Pemeriksaan Aset'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Tambah-Asset/Page_MonitoringReviewAT/input_No Kontrak_b3-b2-b6-Input_NoKontrak2_1'))

WebUI.setText(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Tambah-Asset/Page_MonitoringReviewAT/input_No. Kontrak_b3-b2-b6-Input_NoKontrak'), 
    '06-LS-0005680-001')

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Tambah-Asset/Page_MonitoringReviewAT/button_Cari_1'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Tambah-Asset/Page_MonitoringReviewAT/button_Tambah'))

WebUI.setText(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Tambah-Asset/Page_MonitoringReviewAT/input_Tanggal Repossess_b3-b2-b6-Input_Tang_4f39bc'), 
    '07-04-2026')

WebUI.setText(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Tambah-Asset/Page_MonitoringReviewAT/input_Asset_b3-b2-b6-Input_Asset'), 
    'BUMA-TRUCK-6X4 TIPPER TEST')

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Tambah-Asset/Page_MonitoringReviewAT/select_Pilih Opsi.machineriesland and build_ae3337'), 
    '4', true)

WebUI.setText(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Tambah-Asset/Page_MonitoringReviewAT/input_serial no_b3-b2-b6-Input_NoSerial1'), 
    'LZK12345123512')

WebUI.setText(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Tambah-Asset/Page_MonitoringReviewAT/input_engine no_b3-b2-b6-Input_NoSerial2'), 
    '335241345134')

WebUI.setText(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Tambah-Asset/Page_MonitoringReviewAT/input_Tahun Aset_b3-b2-b6-Input_TahunAset'), 
    '2010')

WebUI.setText(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Tambah-Asset/Page_MonitoringReviewAT/input_Lokasi Aset_b3-b2-b6-Input_LokasiAset'), 
    'Semarang')

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Tambah-Asset/Page_MonitoringReviewAT/button_Tambahkan'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Tambah-Asset/Page_MonitoringReviewAT/div_Apakah Anda yakin ingin menambahkan ase_76904b'), 
    5)

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Tambah-Asset/Page_MonitoringReviewAT/button_Tambahkan_1'))

WebUI.delay(3)

WebUI.closeBrowser()

WebUI.callTestCase(findTestCase('Login/SPV-CBU'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Tambah-Asset/Page_Dashboard/div_Monitoring  Review'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Tambah-Asset/Page_Dashboard/div_Collection  Recovery'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Tambah-Asset/Page_Dashboard/a_Pemeriksaan Aset Tarikan'))

WebUI.setText(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Tambah-Asset/Page_MonitoringReviewAT/input_Tanggal Reposses_b3-b1-b1-StartDate'), 
    '07-04-2026')

WebUI.setText(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Tambah-Asset/Page_MonitoringReviewAT/input__b3-b1-b1-EndDate'), 
    '07-04-2026')

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Tambah-Asset/Page_MonitoringReviewAT/select_Pilih OpsiBALIKPAPANBANJARMASINJAKAR_8fa0d7'), 
    '14', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Tambah-Asset/Page_MonitoringReviewAT/select_Pilih OpsiBaruPenugasanDalam ProsesM_e7f10e'), 
    '0', true)

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Tambah-Asset/Page_MonitoringReviewAT/button_Cari'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Tambah-Asset/Page_MonitoringReviewAT/input_Action_b3-b1-l1_0-164_0-Checkbox2'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Tambah-Asset/Page_MonitoringReviewAT/button_Assign'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Tambah-Asset/Page_MonitoringReviewAT/select_Pilih OpsiIQBAL PUTRA TAWAKALGIANDI _5675aa'), 
    '0', true)

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Tambah-Asset/Page_MonitoringReviewAT/button_Assign_1'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Tambah-Asset/Page_MonitoringReviewAT/select_Pilih OpsiBaruPenugasanDalam ProsesM_e7f10e'), 
    '1', true)

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Tambah-Asset/Page_MonitoringReviewAT/button_Cari'))

WebUI.delay(3)

