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

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Assign-Staff/Page_Dashboard/div_Monitoring  Review'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Assign-Staff/Page_Dashboard/div_Collection  Recovery'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Assign-Staff/Page_Dashboard/a_Pemeriksaan Aset Tarikan'))

WebUI.setText(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Assign-Staff/Page_MonitoringReviewAT/input_Tanggal Reposses_b3-b1-b1-StartDate'), 
    '01-05-2010')

WebUI.setText(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Assign-Staff/Page_MonitoringReviewAT/input__b3-b1-b1-EndDate'), 
    '01-06-2010')

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Assign-Staff/Page_MonitoringReviewAT/select_Pilih OpsiSEMARANGSURABAYAJAKARTA GR_05f5b9'), 
    '14', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Assign-Staff/Page_MonitoringReviewAT/select_Pilih OpsiBaruPenugasanDalam ProsesM_e7f10e'), 
    '0', true)

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Assign-Staff/Page_MonitoringReviewAT/button_Cari'))

WebUI.click(findTestObject('Sprint-3/CBU/SPV-CBU-Assign-Staff/Page_MonitoringReviewAT/button_View Detail_Header_Monitoring'))

WebUI.delay(5)

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Assign-Staff/Page_MonitoringReviewAT/input_Action_b3-b1-l1_0-197_0-Checkbox2'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Assign-Staff/Page_MonitoringReviewAT/button_Assign'))

WebUI.waitForElementPresent(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Assign-Staff/Page_MonitoringReviewAT/div_AssignmentPenugasanPilih OpsiIQBAL PUTR_a025ed'), 
    5)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Assign-Staff/Page_MonitoringReviewAT/select_Pilih OpsiIQBAL PUTRA TAWAKALGIANDI _5675aa'), 
    '1', true)

not_run: WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Assign-Staff/Page_MonitoringReviewAT/button_Assign_1'))

not_run: WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Assign-Staff/Page_MonitoringReviewAT/select_Pilih OpsiBaruPenugasanDalam ProsesM_e7f10e'), 
    '1', true)

not_run: WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/SPV-CBU-Assign-Staff/Page_MonitoringReviewAT/button_Cari'))

not_run: WebUI.delay(3)

