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

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Assign-Staff/Page_Dashboard/div_Monitoring  Review'))

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Assign-Staff/Page_Dashboard/div_Collection  Recovery'))

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Assign-Staff/Page_Dashboard/a_Mobile Collection'))

WebUI.setText(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Assign-Staff/Page_MonitoringReviewMC/input_Tanggal Aktifitas_b3-b1-b1-StartDate'), 
    '01-01-2026')

WebUI.setText(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Assign-Staff/Page_MonitoringReviewMC/input__b3-b1-b1-EndDate'), 
    '31-01-2026')

WebUI.selectOptionByValue(findTestObject('Sprint-4/RBU/SPV-RBU-Assign-Staff/Page_MonitoringReviewMC/select_cabang'), '24', 
    true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Assign-Staff/Page_MonitoringReviewMC/select_Pilih OpsiBaruPenugasanDalam ProsesM_e7f10e'), 
    '0', true)

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Assign-Staff/Page_MonitoringReviewMC/button_Cari'))

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Assign-Staff/Page_MonitoringReviewMC/input_Status_b3-b1-l1_0-169_0-Checkbox2'))

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Assign-Staff/Page_MonitoringReviewMC/button_Assign'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Assign-Staff/Page_MonitoringReviewMC/div_AssignmentPenugasanTipe TugasTugas Hari_2fee17'), 
    0)

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Assign-Staff/Page_MonitoringReviewMC/button_Assign_1'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Assign-Staff/Page_MonitoringReviewMC/select_Pilih OpsiBaruPenugasanDalam ProsesM_e7f10e'), 
    '1', true)

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Assign-Staff/Page_MonitoringReviewMC/button_Cari'))

WebUI.delay(3)

