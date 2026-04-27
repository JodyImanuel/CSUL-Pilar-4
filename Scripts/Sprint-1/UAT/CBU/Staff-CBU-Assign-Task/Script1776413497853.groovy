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

WebUI.callTestCase(findTestCase('Login/UAT/Staff-CBU'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.waitForElementVisible(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/Page_Dashboard/monitorigreview'), 10)

WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/Page_Dashboard/monitorigreview'))

WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/Page_Dashboard/colectionrecovery'))

WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/Page_Dashboard/a_Surat Peringatan'))

WebUI.selectOptionByValue(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewSP/select_b3-b3-b2-DropdownCabang'), 
    '4', false)

WebUI.selectOptionByValue(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewSP/select_b3-b3-b2-DropdownStatus'), 
    '0', false)

WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewSP/button_Cari'))

WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewSP/button_Pemeriksaan'))

suratPeringatanRun()

WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewDetailSP/span_SURAT PERINGATAN 3'))

WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/button_Submit_SP_Final'))

WebUI.waitForElementPresent(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/div_Apakah anda yakin ingin melanjutkan_pop_up_submit'), 
    10)

WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/button_Submit_pop_up'))

WebUI.selectOptionByValue(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewSP/select_b3-b3-b2-DropdownStatus'), 
    '2', false)

WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewSP/button_Cari'))

WebUI.delay(5)

def suratPeringatanRun() {
    def sp1 = WebUI.getText(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewDetailSP/jumlah_surat_peringatan_1'))

    def sp2 = WebUI.getText(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewDetailSP/jumlah_surat_peringatan_2'))

    def sp3 = WebUI.getText(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewDetailSP/jumlah_surat_peringatan_3'))

    if (sp1.trim() == '(0)') {
        WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewDetailSP/span_SURAT PERINGATAN 2'))
    }
    
    if (sp1.trim() == '(1)') {
        WebUI.scrollToElement(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/span_View Detail'), 
            10)

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/span_View Detail'))

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/input_PIC Pengiriman_b3-b1-b3-b8-b2-PICPengiriman'))

        WebUI.setText(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/input_Lainnya_b3-b1-b3-b8-b2-b5-b2-NamaKaryawan4'), 
            'J & T Express')

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/button_Gunakan Lainnya'))

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewDetailSP/span_SURAT PERINGATAN 2'))

        WebUI.waitForElementVisible(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/select_Pilih Register Surat Peringatan'), 
            10, FailureHandling.STOP_ON_FAILURE)

        WebUI.selectOptionByValue(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/select_Pilih Register Surat Peringatan'), 
            '1', false)

        WebUI.selectOptionByValue(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/select_Pilih status airway bill'), 
            '1', false)

        WebUI.selectOptionByValue(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/select_Pilih Kategori_temuan'), 
            '0', false)

        WebUI.setText(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/textarea_Catatan'), 
            'Berkas belum lengkap nih')

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/button_Unggah'))

        WebUI.uploadFile(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/div_Drag  drop files orBrowseSupported form_db4dee'), 
            Lorem1)

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/button_Unggah_1'))

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/button_Simpan'))

        WebUI.delay(5)

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewDetailSP/span_SURAT PERINGATAN 2'))
    }
    
    if (sp2.trim() == '(0)') {
        WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewDetailSP/span_SURAT PERINGATAN 3'))
    }
    
    if (sp2.trim() == '(1)') {
        WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewDetailSP/span_SURAT PERINGATAN 2'))

        WebUI.scrollToElement(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/span_View Detail'), 
            10)

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/span_View Detail'))

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/input_PIC Pengiriman_b3-b1-b3-b8-b2-PICPengiriman'))

        WebUI.setText(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/input_Lainnya_b3-b1-b3-b8-b2-b5-b2-NamaKaryawan4'), 
            'J & T Express')

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/button_Gunakan Lainnya'))

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewDetailSP/span_SURAT PERINGATAN 3'))

        WebUI.waitForElementVisible(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/select_Pilih Register Surat Peringatan'), 
            10, FailureHandling.STOP_ON_FAILURE)

        WebUI.selectOptionByValue(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/select_Pilih Register Surat Peringatan'), 
            '1', false)

        WebUI.selectOptionByValue(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/select_Pilih status airway bill'), 
            '1', false)

        WebUI.selectOptionByValue(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/select_Pilih Kategori_temuan'), 
            '0', false)

        WebUI.setText(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/textarea_Catatan'), 
            'Berkas belum lengkap,coba di cek kembali ya')

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/button_Unggah'))

        WebUI.uploadFile(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/div_Drag  drop files orBrowseSupported form_db4dee'), 
            Lorem1)

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/button_Unggah_1'))

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/button_Simpan'))

        WebUI.delay(5)

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewDetailSP/span_SURAT PERINGATAN 3'))
    }
    
    if (sp3.trim() == '(0)') {
        WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/button_Submit_SP_Final'))

        WebUI.waitForElementPresent(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/div_Apakah anda yakin ingin melanjutkan_pop_up_submit'), 
            10)

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/button_Submit_pop_up'))
    }
    
    if (sp3.trim() == '(1)') {
        WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewDetailSP/span_SURAT PERINGATAN 3'))

        WebUI.scrollToElement(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/span_View Detail'), 
            10)

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/span_View Detail'))

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/input_PIC Pengiriman_b3-b1-b3-b8-b2-PICPengiriman'))

        WebUI.setText(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/input_Lainnya_b3-b1-b3-b8-b2-b5-b2-NamaKaryawan4'), 
            'J & T Express')

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/button_Gunakan Lainnya'))

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewDetailSP/span_SURAT PERINGATAN 2'))

        WebUI.waitForElementVisible(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/select_Pilih Register Surat Peringatan'), 
            10, FailureHandling.STOP_ON_FAILURE)

        WebUI.selectOptionByValue(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/select_Pilih Register Surat Peringatan'), 
            '1', false)

        WebUI.selectOptionByValue(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/select_Pilih status airway bill'), 
            '1', false)

        WebUI.selectOptionByValue(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/select_Pilih Kategori_temuan'), 
            '0', false)

        WebUI.setText(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/textarea_Catatan'), 
            'Berkas ilang ni')

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/button_Unggah'))

        WebUI.uploadFile(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/div_Drag  drop files orBrowseSupported form_db4dee'), 
            Lorem1)

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/button_Unggah_1'))

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/Staff-CBU-Assign-Task/another-element/Page_MonitoringReviewDetailSP/button_Simpan'))

        WebUI.delay(5)
    }
}

