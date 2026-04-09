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

WebUI.callTestCase(findTestCase('Login/SPV-CBU'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Utilitas-Fasilitas/Utilitas/CBU/Page_Dashboard/div_Master'))

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Utilitas-Fasilitas/Utilitas/CBU/Page_Dashboard/a_Master Utilitas Fasilitas'))

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Utilitas-Fasilitas/Utilitas/CBU/Page_MasterUtilityFacility/button_Tambah'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/Master/Master-Utilitas-Fasilitas/Utilitas/CBU/Page_MasterUtilityFacility/select_Pilih OpsiUtilitasFasilitas'), 
    '0', true)

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Utilitas-Fasilitas/Utilitas/CBU/Page_MasterUtilityFacility/button_Simpan'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/Master/Master-Utilitas-Fasilitas/Utilitas/CBU/Page_MasterUtilityFacility/select_Pilih OpsiCBURBU'), 
    '0', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/Master/Master-Utilitas-Fasilitas/Utilitas/CBU/Page_MasterUtilityFacility/select_Pilih OpsiBALIKPAPANBANJARMASINJAKAR_8fa0d7'), 
    '6', true)

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Utilitas-Fasilitas/Utilitas/CBU/Page_MasterUtilityFacility/input_Utility_b3-b5-NamaUtility'), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.setText(findTestObject('Object Repository/Sprint-4/Master/Master-Utilitas-Fasilitas/Utilitas/CBU/Page_MasterUtilityFacility/input_Utility_b3-b5-NamaUtility'), 
    'Auto Test Here')

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Utilitas-Fasilitas/Utilitas/CBU/Page_MasterUtilityFacility/button_Simpan_1'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Sprint-4/Master/Master-Utilitas-Fasilitas/Utilitas/CBU/Page_MasterUtilityFacility/div_Apakah anda yakin akan menambahkan util_9481c2'), 
    5)

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Utilitas-Fasilitas/Utilitas/CBU/Page_MasterUtilityFacility/button_Ya'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/Master/Master-Utilitas-Fasilitas/Utilitas/CBU/Page_MasterUtilityFacility/select_Pilih OpsiCorporate Business UnitRet_46a7ca'), 
    '0', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/Master/Master-Utilitas-Fasilitas/Utilitas/CBU/Page_MasterUtilityFacility/select_Pilih OpsiBALIKPAPANBANJARMASINJAKAR_8fa0d7_1'), 
    '6', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/Master/Master-Utilitas-Fasilitas/Utilitas/CBU/Page_MasterUtilityFacility/select_Pilih OpsiUtilitasFasilitas_1'), 
    '0', true)

WebUI.setText(findTestObject('Object Repository/Sprint-4/Master/Master-Utilitas-Fasilitas/Utilitas/CBU/Page_MasterUtilityFacility/input_Pencarian_b3-b1-SearchValue'), 
    'Auto Test Here')

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Utilitas-Fasilitas/Utilitas/CBU/Page_MasterUtilityFacility/button_Cari'))

WebUI.delay(3)

