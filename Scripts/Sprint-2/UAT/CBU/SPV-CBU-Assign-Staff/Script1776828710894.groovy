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

WebUI.click(findTestObject('Sprint-1/UAT/CBU/SPV-CBU-Assign-Staff/Page_Dashboard/MonitoringReview'))

WebUI.click(findTestObject('Sprint-1/UAT/CBU/SPV-CBU-Assign-Staff/Page_Dashboard/colelctionRecovery'))

WebUI.click(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Assign-Staff/Page_Dashboard/a_Surat Tugas  Surat Kuasa'))

WebUI.setText(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Assign-Staff/Page_MonitoringReviewSTSK/input_b3-b1-b2-StartDate'), 
    '01-02-2026')

WebUI.setText(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Assign-Staff/Page_MonitoringReviewSTSK/input_b3-b1-b2-EndDate'), 
    '30-04-2026')

WebUI.selectOptionByValue(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Assign-Staff/Page_MonitoringReviewSTSK/select_b3-b1-b2-DropdownCabang'), 
    '14', false)

WebUI.selectOptionByValue(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Assign-Staff/Page_MonitoringReviewSTSK/select_b3-b1-b2-DropdownStatus'), 
    '0', false)

WebUI.click(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Assign-Staff/Page_MonitoringReviewSTSK/button_Cari'))

WebUI.click(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Assign-Staff/Page_MonitoringReviewSTSK/input_b3-b1-l1_0-314_0-Checkbox2'))

WebUI.click(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Assign-Staff/Page_MonitoringReviewSTSK/button_Assign'))

WebUI.selectOptionByValue(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Assign-Staff/Page_MonitoringReviewSTSK/select_Penugasan_pop_up'), 
    '0', false)

WebUI.click(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Assign-Staff/Page_MonitoringReviewSTSK/button_Assign_pop_up'))

WebUI.selectOptionByValue(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Assign-Staff/Page_MonitoringReviewSTSK/select_b3-b1-b2-DropdownStatus'), 
    '1', false)

WebUI.click(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Assign-Staff/Page_MonitoringReviewSTSK/button_Cari'))

WebUI.delay(3)

