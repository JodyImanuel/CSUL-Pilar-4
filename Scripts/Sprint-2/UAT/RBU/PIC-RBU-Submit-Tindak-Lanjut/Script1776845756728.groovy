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

WebUI.callTestCase(findTestCase('Login/UAT/PIC'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_Dashboard/Tindak_lanjut'))

WebUI.click(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_Dashboard/collection_recovery'))

WebUI.click(findTestObject('Sprint-2/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_Dashboard/a_Surat Tugas  Surat Kuasa'))

WebUI.selectOptionByValue(findTestObject('Sprint-2/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjutSTSK/select_Unit Bisnis'), 
    '1', false)

WebUI.selectOptionByValue(findTestObject('Sprint-2/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjutSTSK/select_b3-b3-b1-DropdownCabang'), 
    '24', false)

WebUI.selectOptionByValue(findTestObject('Sprint-2/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjutSTSK/select_b3-b3-b1-DropdownStatus'), 
    '4', false)

WebUI.click(findTestObject('Sprint-2/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjutSTSK/button_Cari'))

STSKRUN()

WebUI.delay(3)

def STSKRUN() {
    def sp1 = WebUI.getText(findTestObject('Sprint-2/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjutSTSK/span_(1)'))

    def sp2 = WebUI.getText(findTestObject('Sprint-2/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjutSTSK/span_(2)'))

    if (sp1 == '(0)') {
        WebUI.click(findTestObject('Sprint-2/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjutSTSK/span_surat_kuasa'))
    }
    
    if (sp1 == '(1)') {
        WebUI.scrollToElement(findTestObject('Sprint-2/UAT/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutSTSK/a_View Detail-surat-tugas'), 
            10)

        WebUI.click(findTestObject('Sprint-2/UAT/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutSTSK/a_View Detail-surat-tugas'))

        WebUI.setText(findTestObject('Sprint-2/UAT/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutSTSK/input_Tenggat Waktu Penyelesaian_surat-tugas'), 
            '23-04-2026')

        WebUI.setText(findTestObject('Sprint-2/UAT/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutSTSK/textarea_Tindak Lanjut_surat-tugas'), 
            'Sudah benar ya')

        WebUI.click(findTestObject('Sprint-2/UAT/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutSTSK/button_Unggah-surat-tugas'))

        WebUI.uploadFile(findTestObject('Sprint-2/UAT/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutSTSK/div_Drag  drop files_surat-tugas'), 
            Lorem1)

        WebUI.click(findTestObject('Sprint-2/UAT/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutSTSK/button_Unggah-pop-up-surat-tugas'))

        WebUI.click(findTestObject('Sprint-2/UAT/RBU/PIC-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutSTSK/button_Submit-surat-tugas'))

        WebUI.click(findTestObject('Sprint-2/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjutSTSK/span_surat_kuasa'))
    }
    
    if (sp2 == '(0)') {
        WebUI.click(findTestObject('Sprint-2/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjutSTSK/span_surat_kuasa'))
    }
    
    if (sp2 == '(1)') {
        WebUI.scrollToElement(findTestObject('Sprint-2/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjutSTSK/a_View Detail'), 
            0)

        WebUI.click(findTestObject('Sprint-2/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjutSTSK/a_View Detail'))

        WebUI.setText(findTestObject('Sprint-2/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjutSTSK/input_Tenggat Waktu Penyelesaian'), 
            '23-04-2026')

        WebUI.setText(findTestObject('Sprint-2/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjutSTSK/textarea_Tindak Lanjut'), 
            'Sudah benar ya')

        WebUI.click(findTestObject('Sprint-2/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjutSTSK/button_Unggah'))

        WebUI.uploadFile(findTestObject('Sprint-2/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjutSTSK/div_b3-b3-b2-b7-b7-b3-dropzone'), 
            Lorem1)

        WebUI.click(findTestObject('Sprint-2/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjutSTSK/button_Unggah_1'))

        WebUI.click(findTestObject('Sprint-2/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjutSTSK/button_Submit'))
    }
}

