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

WebUI.click(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_Dashboard/a_Surat Peringatan'))

WebUI.selectOptionByValue(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/select_Unit Bisnis'), 
    '0', false)

WebUI.selectOptionByValue(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/select_b3-b3-b1-DropdownCabang'), 
    '4', false)

WebUI.selectOptionByValue(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/select_b3-b3-b1-DropdownStatus'), 
    '4', false)

WebUI.click(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/button_Cari'))

suratPeringatanRun()

WebUI.selectOptionByValue(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/select_b3-b3-b1-DropdownStatus'), 
    '0', false)

WebUI.click(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/button_Cari'))

WebUI.delay(3)

def suratPeringatanRun() {
    def sp1 = WebUI.getText(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/span_(1)'))

    def sp2 = WebUI.getText(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/span_(2)'))

    def sp3 = WebUI.getText(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/span_(3)'))

    if (sp1.trim() == '(0)') {
        WebUI.click(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/span_SURAT PERINGATAN 2'))
    }
    
    if (sp1.trim() == '(1)') {
        WebUI.scrollToElement(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/a_View Detail_1'), 
            10)

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/a_View Detail_1'))

        WebUI.setText(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/another-element/Page_TindakLanjut/input_Tenggat Waktu Penyelesaian'), 
            '21-04-2026')

        WebUI.setText(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/another-element/Page_TindakLanjut/textarea_Tindak Lanjut_b3-b3-b2-b6-b5-TextA_545a6c'), 
            'Surat sudah sesuai ya')

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/another-element/Page_TindakLanjut/button_Unggah'))

        WebUI.uploadFile(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/another-element/Page_TindakLanjut/div_Drag  drop files orBrowseSupported form_12d9d4'), 
            Lorem1)

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/another-element/Page_TindakLanjut/button_Unggah_1'))

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/another-element/Page_TindakLanjut/button_Submit'))

        WebUI.delay(3)

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/span_SURAT PERINGATAN 2'))
    }
    
    if (sp2.trim() == '(0)') {
        WebUI.click(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/span_SURAT PERINGATAN 3'))
    }
    
    if (sp2.trim() == '(1)') {
        WebUI.scrollToElement(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/a_View Detail_2'), 
            10)

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/a_View Detail_3'))

        WebUI.setText(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/input_Tenggat Waktu Penyelesaian'), 
            '21-04-2026')

        WebUI.setText(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/textarea_Tindak Lanjut'), 
            'Surat sudah sesuai ya')

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/button_Unggah'))

        WebUI.uploadFile(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/div_b3-b3-b2-b10-b5-b3-dropzone'), 
            Lorem1)

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/button_Unggah_1'))

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/button_Submit'))

        WebUI.delay(3)

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/span_SURAT PERINGATAN 3'))
    }
    
    if (sp3.trim() == '(0)') {
        WebUI.click(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/span_SURAT PERINGATAN 3'))
    }
    
    if (sp3.trim() == '(1)') {
        WebUI.scrollToElement(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/a_View Detail_3'), 
            10)

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/a_View Detail_3'))

        WebUI.setText(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/input_Tenggat Waktu Penyelesaian'), 
            '21-04-2026')

        WebUI.setText(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/textarea_Tindak Lanjut'), 
            'Surat sudah sesuai ya')

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/button_Unggah'))

        WebUI.uploadFile(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/div_b3-b3-b2-b10-b5-b3-dropzone'), 
            Lorem1)

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/button_Unggah_1'))

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/button_Submit'))

        WebUI.delay(3)

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/span_SURAT PERINGATAN 3'))
    }
}

