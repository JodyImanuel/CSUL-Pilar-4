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

WebUI.click(findTestObject('Sprint-2/UAT/CBU/Staff-CBU-Assign-Task/Page_Dashboard/a_Surat Tugas  Surat Kuasa'))

WebUI.selectOptionByValue(findTestObject('Sprint-2/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewSTSK/select_b3-b3-b2-DropdownCabang'), 
    '14', false)

WebUI.selectOptionByValue(findTestObject('Sprint-2/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewSTSK/select_b3-b3-b2-DropdownStatus'), 
    '0', false)

WebUI.click(findTestObject('Sprint-2/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewSTSK/button_Cari'))

WebUI.click(findTestObject('Sprint-2/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewSTSK/button_Pemeriksaan'))

STSKRUN()

WebUI.selectOptionByValue(findTestObject('Sprint-2/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewSTSK/select_b3-b3-b2-DropdownStatus'), 
    '2', false)

WebUI.click(findTestObject('Sprint-2/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewSTSK/button_Cari'))

WebUI.delay(3)

def STSKRUN() {
    def sp1 = WebUI.getText(findTestObject('Sprint-2/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewDetailSTSK/span_(1)'))

    def sp2 = WebUI.getText(findTestObject('Sprint-2/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewDetailSTSK/span_(2)'))

    if (sp1 == '(0)') {
        WebUI.click(findTestObject('Sprint-2/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewDetailSTSK/span_surat_kuasa'))
    }
    
    if (sp1 == '(1)') {
        WebUI.verifyElementVisible(findTestObject('Sprint-2/UAT/RBU/Staff-RBU-Assign-Task/Page_MonitoringReviewDetailSTSK/div_table_exist'))

        WebUI.scrollToElement(findTestObject('Sprint-2/UAT/RBU/Staff-RBU-Assign-Task/Page_MonitoringReviewDetailSTSK/span_View Detail'), 
            10)

        WebUI.click(findTestObject('Sprint-2/UAT/RBU/Staff-RBU-Assign-Task/Page_MonitoringReviewDetailSTSK/span_View Detail'))

        WebUI.selectOptionByValue(findTestObject('Sprint-2/UAT/RBU/Staff-RBU-Assign-Task/Page_MonitoringReviewDetailSTSK/select_Pilih Opsi.TerkirimTidak Terkirim'), 
            '1', false)

        WebUI.selectOptionByValue(findTestObject('Sprint-2/UAT/RBU/Staff-RBU-Assign-Task/Page_MonitoringReviewDetailSTSK/select_Pilih Opsi.AdaTidak Ada'), 
            '1', false)

        WebUI.selectOptionByValue(findTestObject('Sprint-2/UAT/RBU/Staff-RBU-Assign-Task/Page_MonitoringReviewDetailSTSK/select_Pilih Opsi.KembaliBelum Kembali'), 
            '1', false)

        WebUI.selectOptionByValue(findTestObject('Sprint-2/UAT/RBU/Staff-RBU-Assign-Task/Page_MonitoringReviewDetailSTSK/select_Pilih Opsi_keterangan'), 
            '1', false)

        WebUI.selectOptionByValue(findTestObject('Sprint-2/UAT/RBU/Staff-RBU-Assign-Task/Page_MonitoringReviewDetailSTSK/select_Pilih kategori_temuan'), 
            '0', false)

        WebUI.setText(findTestObject('Sprint-2/UAT/RBU/Staff-RBU-Assign-Task/Page_MonitoringReviewDetailSTSK/catatan'), 
            'tolong cek kembali ya')

        WebUI.click(findTestObject('Sprint-2/UAT/RBU/Staff-RBU-Assign-Task/Page_MonitoringReviewDetailSTSK/button_Unggah'))

        WebUI.uploadFile(findTestObject('Sprint-2/UAT/RBU/Staff-RBU-Assign-Task/Page_MonitoringReviewDetailSTSK/div_Drag  drop files orBrowseSupported form_db4dee'), 
            Lorem1)

        WebUI.click(findTestObject('Sprint-2/UAT/RBU/Staff-RBU-Assign-Task/Page_MonitoringReviewDetailSTSK/button_Unggah_1'))

        WebUI.click(findTestObject('Sprint-2/UAT/RBU/Staff-RBU-Assign-Task/Page_MonitoringReviewDetailSTSK/button_Simpan'))

        WebUI.click(findTestObject('Sprint-2/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewDetailSTSK/span_surat_kuasa'))
    }
    
    if (sp2 == '(0)') {
        WebUI.click(findTestObject('Sprint-2/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewDetailSTSK/span_surat_kuasa'))
    }
    
    if (sp2 == '(1)') {
        WebUI.click(findTestObject('Sprint-2/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewDetailSTSK/span_View Detail'))

        WebUI.selectOptionByValue(findTestObject('Sprint-2/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewDetailSTSK/select_Surat Peringatan 123'), 
            '0', false)

        WebUI.selectOptionByValue(findTestObject('Sprint-2/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewDetailSTSK/select_SPBM-Penyerahan'), 
            '1', false)

        WebUI.selectOptionByValue(findTestObject('Sprint-2/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewDetailSTSK/select_SPBM-Penarikan'), 
            '1', false)

        WebUI.selectOptionByValue(findTestObject('Sprint-2/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewDetailSTSK/select_Proposal Reposition_Memo Analisa Kasus'), 
            '1', false)

        WebUI.selectOptionByValue(findTestObject('Sprint-2/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewDetailSTSK/select_Dokumen SK'), 
            '0', false)

        WebUI.setText(findTestObject('Sprint-2/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewDetailSTSK/input_Tanggal Kembali'), 
            '22-04-2026')

        WebUI.selectOptionByValue(findTestObject('Sprint-2/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewDetailSTSK/select_Keterangan'), 
            '1', false)

        WebUI.selectOptionByValue(findTestObject('Sprint-2/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewDetailSTSK/select_Kategori Temuan'), 
            '0', false)

        WebUI.setText(findTestObject('Sprint-2/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewDetailSTSK/textarea_Catatan'), 
            'Coba di cek kembali')

        WebUI.click(findTestObject('Sprint-2/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewDetailSTSK/button_Unggah'))

        WebUI.uploadFile(findTestObject('Sprint-2/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewDetailSTSK/div_b3-b1-b2-b8-b4-b3-dropzone'), 
            Lorem1)

        WebUI.click(findTestObject('Sprint-2/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewDetailSTSK/button_Unggah_1'))

        WebUI.click(findTestObject('Sprint-2/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewDetailSTSK/button_Simpan'))

        WebUI.click(findTestObject('Sprint-2/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewDetailSTSK/button_Submit'))

        WebUI.click(findTestObject('Sprint-2/UAT/CBU/Staff-CBU-Assign-Task/Page_MonitoringReviewDetailSTSK/button_Submit_1'))
    }
}

