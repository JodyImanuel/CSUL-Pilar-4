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

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Limit-Cabang/CBU/Page_Dashboard/div_Master'))

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Limit-Cabang/CBU/Page_Dashboard/a_Master Limit Cabang'))

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Limit-Cabang/CBU/Page_MasterLimit/button_Tambah Limit'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/Master/Master-Limit-Cabang/CBU/Page_MasterLimit/select_Pilih Unit BisnisCBURBU'), 
    '1', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/Master/Master-Limit-Cabang/CBU/Page_MasterLimit/select_Pilih CabangBALIKPAPANBANJARMASINJAK_f792aa'), 
    '15', true)

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Limit-Cabang/CBU/Page_MasterLimit/input_Limit_b3-b4-b2-Input_Mask'), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.setText(findTestObject('Object Repository/Sprint-4/Master/Master-Limit-Cabang/CBU/Page_MasterLimit/input_Limit_b3-b4-b2-Input_Mask'), 
    '1234567')

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Limit-Cabang/CBU/Page_MasterLimit/button_Simpan'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Sprint-4/Master/Master-Limit-Cabang/CBU/Page_MasterLimit/div_Apakah anda yakin akan menambahkan Doku_6c0405'), 
    5)

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Limit-Cabang/CBU/Page_MasterLimit/button_Ya'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/Master/Master-Limit-Cabang/CBU/Page_MasterLimit/select_Select a categoryCBURBU'), 
    '1', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/Master/Master-Limit-Cabang/CBU/Page_MasterLimit/select_Select a categoryBALIKPAPANBANJARMAS_082542'), 
    '15', true)

WebUI.click(findTestObject('Object Repository/Sprint-4/Master/Master-Limit-Cabang/CBU/Page_MasterLimit/button_Cari'))

