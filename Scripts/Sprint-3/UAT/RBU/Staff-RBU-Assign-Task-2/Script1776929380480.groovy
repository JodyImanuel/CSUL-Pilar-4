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

WebUI.delay(3)

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_Dashboard/div_Monitoring  Review'))

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_Dashboard/div_Collection  Recovery'))

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_Dashboard/a_Pemeriksaan Aset Tarikan'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewAT/select_Pilih OpsiBaruDalam ProsesMenunggu P_427f57'), 
    '1', true)

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewAT/button_Cari'))

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewAT/button_Pemeriksaan'))

WebUI.click(findTestObject('Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/span_View Detail_7'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/select_Pilih Opsi.AdaTidak Ada'), 
    '0', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/select_Pilih Opsi.SesuaiTidak Sesuai'), 
    '0', true)

WebUI.setText(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/textarea_Catatan_b3-b1-b7-TextArea_Catatan'), 
    'Done')

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/button_Unggah'))

WebUI.uploadFile(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/div_Drag  drop files orBrowseSupported form_db4dee'), 
    Lorem1)

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/button_Unggah_1'))

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/button_Simpan'))

WebUI.click(findTestObject('Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/span_View Detail_8'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/select_Pilih Opsi.AdaTidak Ada'), 
    '0', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/select_Pilih Opsi.SesuaiTidak Sesuai'), 
    '0', true)

WebUI.setText(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/textarea_Catatan_b3-b1-b7-TextArea_Catatan'), 
    'Done')

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/button_Unggah'))

WebUI.uploadFile(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/div_Drag  drop files orBrowseSupported form_db4dee'), 
    Lorem1)

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/button_Unggah_1'))

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/button_Simpan'))

WebUI.click(findTestObject('Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/span_View Detail_9'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/select_Pilih Opsi.AdaTidak Ada'), 
    '0', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/select_Pilih Opsi.SesuaiTidak Sesuai'), 
    '0', true)

WebUI.setText(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/textarea_Catatan_b3-b1-b7-TextArea_Catatan'), 
    'Done')

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/button_Unggah'))

WebUI.uploadFile(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/div_Drag  drop files orBrowseSupported form_db4dee'), 
    Lorem1)

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/button_Unggah_1'))

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/button_Simpan'))

WebUI.click(findTestObject('Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/span_View Detail_10'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/select_Pilih Opsi.AdaTidak Ada'), 
    '0', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/select_Pilih Opsi.SesuaiTidak Sesuai'), 
    '0', true)

WebUI.setText(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/textarea_Catatan_b3-b1-b7-TextArea_Catatan'), 
    'Done')

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/button_Unggah'))

WebUI.uploadFile(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/div_Drag  drop files orBrowseSupported form_db4dee'), 
    Lorem1)

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/button_Unggah_1'))

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/button_Simpan'))

WebUI.click(findTestObject('Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/span_View Detail_11'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/select_Pilih Opsi.AdaTidak Ada'), 
    '0', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/select_Pilih Opsi.SesuaiTidak Sesuai'), 
    '0', true)

WebUI.setText(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/textarea_Catatan_b3-b1-b7-TextArea_Catatan'), 
    'Done')

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/button_Unggah'))

WebUI.uploadFile(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/div_Drag  drop files orBrowseSupported form_db4dee'), 
    Lorem1)

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/button_Unggah_1'))

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/button_Simpan'))

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/span_PEMERIKSAAN ASET TARIKAN'))

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/button_Submit'))

WebUI.verifyElementVisible(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/div_Apakah anda yakin ingin melanjutkan ke _a92938'))

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewDetailAT/button_Submit_1'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewAT/select_Pilih OpsiBaruDalam ProsesMenunggu P_427f57'), 
    '2', true)

WebUI.click(findTestObject('Object Repository/Sprint-3/RBU/Staff-RBU-Assing-Task/Page_MonitoringReviewAT/button_Cari'))

WebUI.delay(3)

