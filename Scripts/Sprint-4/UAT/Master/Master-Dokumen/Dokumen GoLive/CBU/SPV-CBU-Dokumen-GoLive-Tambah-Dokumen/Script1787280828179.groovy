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

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Dokumen/Aset-Tarikan/CBU/Page_Dashboard/div_Master'))

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Dokumen/Aset-Tarikan/CBU/Page_Dashboard/a_Master Dokumen'))

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Dokumen/Petty-Cash/CBU/Page_MasterDocument/button_Tambah Dokumen'))

WebUI.selectOptionByValue(findTestObject('Sprint-4/UAT/Master/Master-Dokumen/Aset Tarikan/CBU/Page_MasterDocument/select_Pilih SubPilar'), 
    '0', true)

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Dokumen/Petty-Cash/CBU/Page_MasterDocument/button_Simpan'))

WebUI.selectOptionByValue(findTestObject('Sprint-4/UAT/Master/Master-Dokumen/Dokumen GoLive/Page_MasterDocument/select_Tipe Debitur'), 
    '0', true)

WebUI.setText(findTestObject('Sprint-4/UAT/Master/Master-Dokumen/Dokumen GoLive/Page_MasterDocument/input_Nama Dokumen'), 
    'Dokumen GoLive Test (CBU)')

WebUI.selectOptionByValue(findTestObject('Sprint-4/UAT/Master/Master-Dokumen/Dokumen GoLive/Page_MasterDocument/select_SubTipeDokumen'), 
    '16', true)

WebUI.selectOptionByValue(findTestObject('Sprint-4/UAT/Master/Master-Dokumen/Dokumen GoLive/Page_MasterDocument/select_Tipe Penjamin'), 
    '1', false)

WebUI.selectOptionByValue(findTestObject('Sprint-4/UAT/Master/Master-Dokumen/Dokumen GoLive/Page_MasterDocument/select_CaraPembiayaan'), 
    '0', false)

WebUI.selectOptionByValue(findTestObject('Sprint-4/UAT/Master/Master-Dokumen/Dokumen GoLive/Page_MasterDocument/select_TipeDokumen'), 
    '5', false)

WebUI.selectOptionByValue(findTestObject('Sprint-4/UAT/Master/Master-Dokumen/Dokumen GoLive/Page_MasterDocument/select_TipeObjekDokumen'), 
    '0', false)

WebUI.selectOptionByValue(findTestObject('Sprint-4/UAT/Master/Master-Dokumen/Dokumen GoLive/Page_MasterDocument/select_UnitBisnis'), 
    '0', false)

WebUI.setText(findTestObject('Sprint-4/UAT/Master/Master-Dokumen/Dokumen GoLive/Page_MasterDocument/input_Order No'), '001')

WebUI.click(findTestObject('Sprint-4/UAT/Master/Master-Dokumen/Aset Tarikan/CBU/Page_MasterDocument/button_Simpan_PopUp'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Sprint-4/Master/Master-Dokumen/Petty-Cash/CBU/Page_MasterDocument/div_Apakah anda yakin akan menambahkan Doku_6c0405'), 
    5)

WebUI.click(findTestObject('Sprint-4/UAT/Master/Master-Dokumen/Aset Tarikan/CBU/Page_MasterDocument/button_Ya_PopUpSuccess'))

WebUI.selectOptionByValue(findTestObject('Sprint-4/UAT/Master/Master-Dokumen/Aset Tarikan/CBU/Page_MasterDocument/select_SubPilar_Header'), 
    '4', true)

WebUI.selectOptionByValue(findTestObject('Sprint-4/UAT/Master/Master-Dokumen/Aset Tarikan/CBU/Page_MasterDocument/select_Unit Bisnis_Header'), 
    '0', true)

WebUI.selectOptionByValue(findTestObject('Sprint-4/UAT/Master/Master-Dokumen/Aset Tarikan/CBU/Page_MasterDocument/select_Pencarian Berdasarkan'), 
    '0', true)

WebUI.setText(findTestObject('Sprint-4/UAT/Master/Master-Dokumen/Aset Tarikan/CBU/Page_MasterDocument/input_Pencarian Berdasarkan'), 
    'Aset Tarikan Test (CBU)')

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Dokumen/Petty-Cash/CBU/Page_MasterDocument/button_Cari'))

WebUI.delay(3)

WebUI.closeBrowser()

WebUI.callTestCase(findTestCase('Sprint-3/UAT/CBU/SPV-CBU-Assign-Staff'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Login/UAT/Staff-CBU'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Dokumen/Aset-Tarikan/CBU/Page_Dashboard/div_Monitoring  Review'))

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Dokumen/Aset-Tarikan/CBU/Page_Dashboard/div_Collection  Recovery'))

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Dokumen/Aset-Tarikan/CBU/Page_Dashboard/a_Pemeriksaan Aset Tarikan'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/Master/Master-Dokumen/Aset-Tarikan/CBU/Page_MonitoringReviewAT/select_Pilih OpsiBALIKPAPANBANJARMASINJAKAR_8fa0d7'), 
    '14', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/Master/Master-Dokumen/Aset-Tarikan/CBU/Page_MonitoringReviewAT/select_Pilih OpsiBaruDalam ProsesMenunggu P_427f57'), 
    '5', true)

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Dokumen/Aset-Tarikan/CBU/Page_MonitoringReviewAT/button_Cari'))

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Dokumen/Aset-Tarikan/CBU/Page_MonitoringReviewAT/button_Pemeriksaan'))

WebUI.scrollToElement(findTestObject('Object Repository/Sprint-4/Master/Master-Dokumen/Aset-Tarikan/CBU/Page_MonitoringReviewDetailAT/div_DOKUMEN PENARIKANPEMERIKSAAN ASET TARIK_c17a56'), 
    0)

WebUI.delay(3)

WebUI.closeBrowser()

WebUI.callTestCase(findTestCase('Login/UAT/SPV-CBU'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Dokumen/Aset-Tarikan/CBU/Page_Dashboard/div_Master'))

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Dokumen/Aset-Tarikan/CBU/Page_Dashboard/a_Master Dokumen'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/Master/Master-Dokumen/Petty-Cash/CBU/Page_MasterDocument/select_Pilih OpsiDokumen Aplikasi Go LivePe_fed422_1'), 
    '4', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/Master/Master-Dokumen/Petty-Cash/CBU/Page_MasterDocument/select_Pilih OpsiCorporate Business UnitRet_46a7ca'), 
    '0', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/Master/Master-Dokumen/Petty-Cash/CBU/Page_MasterDocument/select_Pilih OpsiNama DokumenTipe DokumenSu_11810e'), 
    '0', true)

WebUI.setText(findTestObject('Object Repository/Sprint-4/Master/Master-Dokumen/Petty-Cash/CBU/Page_MasterDocument/input_Pencarian Berdasarkan_b3-b1-SearchValue'), 
    'Aset Tarikan Test (CBU)')

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Dokumen/Petty-Cash/CBU/Page_MasterDocument/button_Cari'))

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Dokumen/Petty-Cash/CBU/Page_MasterDocument/button_Edit'))

WebUI.click(findTestObject('Sprint-4/UAT/Master/Master-Dokumen/Aset Tarikan/CBU/Page_MasterDocument/input_Is Active_SwitchOff'))

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Dokumen/Petty-Cash/CBU/Page_MasterDocument/button_Simpan'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Sprint-4/Master/Master-Dokumen/Petty-Cash/CBU/Page_MasterDocument/div_Apakah anda yakin menyimpan perubahan t_d2e6f4'), 
    5)

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Dokumen/Petty-Cash/CBU/Page_MasterDocument/button_Ya'))

WebUI.delay(3)

WebUI.closeBrowser()

WebUI.callTestCase(findTestCase('Sprint-3/UAT/CBU/SPV-CBU-Assign-Staff'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Login/UAT/Staff-CBU'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Dokumen/Aset-Tarikan/CBU/Page_Dashboard/div_Monitoring  Review'))

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Dokumen/Aset-Tarikan/CBU/Page_Dashboard/div_Collection  Recovery'))

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Dokumen/Aset-Tarikan/CBU/Page_Dashboard/a_Pemeriksaan Aset Tarikan'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/Master/Master-Dokumen/Aset-Tarikan/CBU/Page_MonitoringReviewAT/select_Pilih OpsiBALIKPAPANBANJARMASINJAKAR_8fa0d7'), 
    '14', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/Master/Master-Dokumen/Aset-Tarikan/CBU/Page_MonitoringReviewAT/select_Pilih OpsiBaruDalam ProsesMenunggu P_427f57'), 
    '5', true)

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Dokumen/Aset-Tarikan/CBU/Page_MonitoringReviewAT/button_Cari'))

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Dokumen/Aset-Tarikan/CBU/Page_MonitoringReviewAT/button_Pemeriksaan'))

WebUI.scrollToElement(findTestObject('Object Repository/Sprint-4/Master/Master-Dokumen/Aset-Tarikan/CBU/Page_MonitoringReviewDetailAT/div_DOKUMEN PENARIKANPEMERIKSAAN ASET TARIK_c17a56'), 
    0)

WebUI.delay(3)

WebUI.closeBrowser()

