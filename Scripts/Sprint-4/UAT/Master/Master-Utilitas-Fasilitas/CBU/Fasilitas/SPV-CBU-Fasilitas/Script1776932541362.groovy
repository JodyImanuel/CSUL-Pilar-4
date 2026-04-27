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

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Utilitas-Fasilitas/Utilitas/CBU/Page_Dashboard/div_Master'))

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Utilitas-Fasilitas/Utilitas/CBU/Page_Dashboard/a_Master Utilitas Fasilitas'))

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Utilitas-Fasilitas/Fasilitas/CBU/Page_MasterUtilityFacility/button_Tambah'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/Master/Master-Utilitas-Fasilitas/Fasilitas/CBU/Page_MasterUtilityFacility/select_Pilih OpsiUtilitasFasilitas'), 
    '1', true)

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Utilitas-Fasilitas/Fasilitas/CBU/Page_MasterUtilityFacility/button_Simpan'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/Master/Master-Utilitas-Fasilitas/Fasilitas/CBU/Page_MasterUtilityFacility/select_Pilih OpsiCBURBU'), 
    '0', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/Master/Master-Utilitas-Fasilitas/Fasilitas/CBU/Page_MasterUtilityFacility/select_Pilih OpsiBALIKPAPANBANJARMASINJAKAR_8fa0d7_2'), 
    '14', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/Master/Master-Utilitas-Fasilitas/Fasilitas/CBU/Page_MasterUtilityFacility/select_Pilih OpsiAuto Test HereRuang Server_1bb163_1'), 
    '0', true)

WebUI.delay(8)

not_run: WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Utilitas-Fasilitas/Fasilitas/CBU/Page_MasterUtilityFacility/div_Facility_b3-b6-b4-b1-SelectedValues_1'))

not_run: WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Utilitas-Fasilitas/Fasilitas/CBU/Page_MasterUtilityFacility/div_Reception Desk'))

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Utilitas-Fasilitas/Fasilitas/CBU/Page_MasterUtilityFacility/input_Register GAP_b3-b6-Switch4_1'))

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Utilitas-Fasilitas/Fasilitas/CBU/Page_MasterUtilityFacility/button_Simpan_1'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Sprint-4/Master/Master-Utilitas-Fasilitas/Fasilitas/CBU/Page_MasterUtilityFacility/div_Apakah anda yakin akan menambahkan fasi_4da38b_1'), 
    5)

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Utilitas-Fasilitas/Fasilitas/CBU/Page_MasterUtilityFacility/button_Ya_1'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/Master/Master-Utilitas-Fasilitas/Fasilitas/CBU/Page_MasterUtilityFacility/select_Pilih OpsiCorporate Business UnitRet_46a7ca_1'), 
    '0', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/Master/Master-Utilitas-Fasilitas/Fasilitas/CBU/Page_MasterUtilityFacility/select_Pilih OpsiBALIKPAPANBANJARMASINJAKAR_8fa0d7_3'), 
    '14', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/Master/Master-Utilitas-Fasilitas/Fasilitas/CBU/Page_MasterUtilityFacility/select_Pilih OpsiUtilitasFasilitas_2'), 
    '1', true)

WebUI.setText(findTestObject('Object Repository/Sprint-4/Master/Master-Utilitas-Fasilitas/Fasilitas/CBU/Page_MasterUtilityFacility/input_Pencarian_b3-b1-SearchValue_1'), 
    'Meja Biliard')

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Utilitas-Fasilitas/Fasilitas/CBU/Page_MasterUtilityFacility/button_Cari_1'))

