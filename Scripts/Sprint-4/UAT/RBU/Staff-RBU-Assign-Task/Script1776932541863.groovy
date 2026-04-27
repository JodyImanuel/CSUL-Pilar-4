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

WebUI.callTestCase(findTestCase('Login/UAT/Staff-RBU'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/Staff-RBU-Assign-Task/Page_Dashboard/div_Monitoring  Review'))

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/Staff-RBU-Assign-Task/Page_Dashboard/div_Collection  Recovery'))

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/Staff-RBU-Assign-Task/Page_Dashboard/a_Mobile Collection'))

WebUI.delay(1)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/RBU/Staff-RBU-Assign-Task/Page_MonitoringReviewMC/select_Pilih OpsiBaruDalam ProsesMenunggu P_427f57'), 
    '0', true)

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/Staff-RBU-Assign-Task/Page_MonitoringReviewMC/button_Cari'))

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/Staff-RBU-Assign-Task/Page_MonitoringReviewMC/button_Pemeriksaan'))

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/Staff-RBU-Assign-Task/Page_MonitoringReviewDetailMC/span_View Detail'))

not_run: WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/RBU/Staff-RBU-Assign-Task/Page_MonitoringReviewDetailMC/select_Pilih Opsi.SesuaiTidak Sesuai'), 
    '1', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/RBU/Staff-RBU-Assign-Task/Page_MonitoringReviewDetailMC/select_Pilih Opsi.RendahSedangTinggi'), 
    '0', true)

WebUI.setText(findTestObject('Object Repository/Sprint-4/RBU/Staff-RBU-Assign-Task/Page_MonitoringReviewDetailMC/textarea_Catatan_b3-b1-b2-b5-TextArea_Catatan'), 
    'Tolong cek kembali ya')

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/Staff-RBU-Assign-Task/Page_MonitoringReviewDetailMC/button_Unggah'))

WebUI.uploadFile(findTestObject('Object Repository/Sprint-4/RBU/Staff-RBU-Assign-Task/Page_MonitoringReviewDetailMC/div_Drag  drop files orBrowseSupported form_db4dee'), 
    Lorem1)

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/Staff-RBU-Assign-Task/Page_MonitoringReviewDetailMC/button_Unggah_1'))

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/Staff-RBU-Assign-Task/Page_MonitoringReviewDetailMC/button_Simpan'))

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/Staff-RBU-Assign-Task/Page_MonitoringReviewDetailMC/button_Submit'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Sprint-4/RBU/Staff-RBU-Assign-Task/Page_MonitoringReviewDetailMC/div_Apakah anda yakin ingin melanjutkan ke _a92938'), 
    0)

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/Staff-RBU-Assign-Task/Page_MonitoringReviewDetailMC/button_Submit_1'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/RBU/Staff-RBU-Assign-Task/Page_MonitoringReviewMC/select_Pilih OpsiBaruDalam ProsesMenunggu P_427f57'), 
    '2', true)

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/Staff-RBU-Assign-Task/Page_MonitoringReviewMC/button_Cari'))

WebUI.delay(3)

