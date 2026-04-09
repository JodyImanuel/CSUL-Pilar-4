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

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_Dashboard/div_Monitoring  Review'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_Dashboard/div_Collection  Recovery'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_Dashboard/a_Pemeriksaan Aset Tarikan'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewAT/select_Pilih OpsiSEMARANGSURABAYAJAKARTA GR_05f5b9'), 
    '14', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewAT/select_Pilih OpsiBaruDalam ProsesMenunggu P_427f57'), 
    '0', true)

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewAT/button_Cari'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewAT/button_Pemeriksaan'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/div_Detail Kontrak_osui-accordion-item__ico_c862e2'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/div_Detail Asset_osui-accordion-item__icon _b037ec'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/span_View Detail'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/select_Pilih Opsi.AdaTidak Ada'), 
    '0', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/select_Pilih Opsi.SesuaiTidak Sesuai'), 
    '0', true)

WebUI.setText(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/textarea_Catatan_b3-b1-b7-TextArea_Catatan'), 
    'Barang sesuai')

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/button_Unggah'))

WebUI.uploadFile(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/div_Drag  drop files orBrowseSupported form_db4dee'), 
    Lorem1)

WebUI.uploadFile(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/div_Drag  drop files orBrowseSupported form_db4dee'), 
    Lorem2)

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/button_Unggah_1'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/button_Simpan'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/span_View Detail_1'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/select_Pilih Opsi.AdaTidak Ada'), 
    '0', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/select_Pilih Opsi.SesuaiTidak Sesuai'), 
    '1', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/select_Pilih Opsi.RendahSedangTinggi'), 
    '0', true)

WebUI.setText(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/textarea_Catatan_b3-b1-b7-TextArea_Catatan_1'), 
    'Tidak sesuai')

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/button_Unggah_2'))

WebUI.uploadFile(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/div_Drag  drop files orBrowseSupported form_db4dee_1'), 
    Lorem1)

WebUI.uploadFile(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/div_Drag  drop files orBrowseSupported form_db4dee_1'), 
    Lorem2)

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/button_Unggah_3'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/button_Simpan_1'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/span_View Detail_2'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/select_Pilih Opsi.AdaTidak Ada'), 
    '0', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/select_Pilih Opsi.SesuaiTidak Sesuai'), 
    '0', true)

WebUI.setText(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/textarea_Catatan_b3-b1-b7-TextArea_Catatan'), 
    'Barang sesuai')

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/button_Unggah'))

WebUI.uploadFile(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/div_Drag  drop files orBrowseSupported form_db4dee'), 
    Lorem1)

WebUI.uploadFile(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/div_Drag  drop files orBrowseSupported form_db4dee'), 
    Lorem2)

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/button_Unggah_1'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/button_Simpan'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/span_View Detail_3'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/select_Pilih Opsi.AdaTidak Ada'), 
    '0', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/select_Pilih Opsi.SesuaiTidak Sesuai'), 
    '1', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/select_Pilih Opsi.RendahSedangTinggi'), 
    '0', true)

WebUI.setText(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/textarea_Catatan_b3-b1-b7-TextArea_Catatan_1'), 
    'Tidak sesuai')

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/button_Unggah_2'))

WebUI.uploadFile(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/div_Drag  drop files orBrowseSupported form_db4dee_1'), 
    Lorem1)

WebUI.uploadFile(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/div_Drag  drop files orBrowseSupported form_db4dee_1'), 
    Lorem2)

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/button_Unggah_3'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/button_Simpan_1'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/span_View Detail_4'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/select_Pilih Opsi.AdaTidak Ada'), 
    '0', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/select_Pilih Opsi.SesuaiTidak Sesuai'), 
    '0', true)

WebUI.setText(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/textarea_Catatan_b3-b1-b7-TextArea_Catatan'), 
    'Barang sesuai')

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/button_Unggah'))

WebUI.uploadFile(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/div_Drag  drop files orBrowseSupported form_db4dee'), 
    Lorem1)

WebUI.uploadFile(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/div_Drag  drop files orBrowseSupported form_db4dee'), 
    Lorem2)

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/button_Unggah_1'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/button_Simpan'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/span_View Detail_5'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/select_Pilih Opsi.AdaTidak Ada'), 
    '0', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/select_Pilih Opsi.SesuaiTidak Sesuai'), 
    '0', true)

WebUI.setText(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/textarea_Catatan_b3-b1-b7-TextArea_Catatan'), 
    'Barang sesuai')

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/button_Unggah'))

WebUI.uploadFile(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/div_Drag  drop files orBrowseSupported form_db4dee'), 
    Lorem1)

WebUI.uploadFile(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/div_Drag  drop files orBrowseSupported form_db4dee'), 
    Lorem2)

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/button_Unggah_1'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/button_Simpan'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/span_View Detail_6'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/select_Pilih Opsi.AdaTidak Ada'), 
    '0', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/select_Pilih Opsi.SesuaiTidak Sesuai'), 
    '0', true)

WebUI.setText(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/textarea_Catatan_b3-b1-b7-TextArea_Catatan'), 
    'Barang sesuai')

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/button_Unggah'))

WebUI.uploadFile(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/div_Drag  drop files orBrowseSupported form_db4dee'), 
    Lorem1)

WebUI.uploadFile(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/div_Drag  drop files orBrowseSupported form_db4dee'), 
    Lorem2)

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/button_Unggah_1'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/button_Simpan'))

not_run: WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/span_View Detail_7'))

not_run: WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/select_Pilih Opsi.AdaTidak Ada'), 
    '0', true)

not_run: WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/select_Pilih Opsi.SesuaiTidak Sesuai'), 
    '0', true)

not_run: WebUI.setText(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/textarea_Catatan_b3-b1-b7-TextArea_Catatan'), 
    'Barang sesuai')

not_run: WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/button_Unggah'))

not_run: WebUI.uploadFile(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/div_Drag  drop files orBrowseSupported form_db4dee'), 
    Lorem1)

not_run: WebUI.uploadFile(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/div_Drag  drop files orBrowseSupported form_db4dee'), 
    Lorem2)

not_run: WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/button_Unggah_1'))

not_run: WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/button_Simpan'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/span_PEMERIKSAAN ASET TARIKAN'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/div_Pemeriksaan Aset Tarikan_osui-accordion_8bca7f'))

not_run: WebUI.delay(60)

not_run: WebUI.refresh()

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/button_Submit'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-Assign-Task/Page_MonitoringReviewDetailAT/button_Submit_1'))

WebUI.delay(3)

