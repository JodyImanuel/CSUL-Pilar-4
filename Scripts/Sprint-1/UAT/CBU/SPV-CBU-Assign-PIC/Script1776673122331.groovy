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

WebUI.click(findTestObject('Sprint-1/UAT/CBU/SPV-CBU-Assign-PIC/Page_Dashboard/Tindak_Lanjut'))

WebUI.click(findTestObject('Sprint-1/UAT/CBU/SPV-CBU-Assign-PIC/Page_Dashboard/collection_recovery'))

WebUI.click(findTestObject('Sprint-1/UAT/CBU/SPV-CBU-Assign-PIC/Page_Dashboard/a_Surat Peringatan'))

WebUI.selectOptionByValue(findTestObject('Sprint-1/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjut/select_b3-b1-b2-DropdownCabang'), 
    '4', false)

WebUI.selectOptionByValue(findTestObject('Sprint-1/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjut/select_b3-b1-b2-DropdownStatus'), 
    '4', false)

WebUI.click(findTestObject('Sprint-1/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjut/button_Cari'))

WebUI.click(findTestObject('Sprint-1/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjut/button_Tindak Lanjut'))

suratPeringatanRun()

def suratPeringatanRun() {
    def sp1 = WebUI.getText(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/span_(1)'))

    def sp2 = WebUI.getText(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/span_(2)'))

    def sp3 = WebUI.getText(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/span_(3)'))

    if (sp1.trim() == '(0)') {
        WebUI.click(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/span_SURAT PERINGATAN 2'))
    }
    
    if (sp1.trim() == '(1)') {
        WebUI.click(findTestObject('Sprint-1/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetail/span_Surat_peringatan3'))

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetail/input_b3-b1-b2-b10-l1_0-283_0-Checkbox1'))

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetail/button_Kirim Tindak Lanjut'))

        WebUI.setText(findTestObject('Sprint-1/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetail/input_b3-b1-b2-b12-b2-NamaKaryawan'), 
            'Fatimah AZ')

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetail/button_Cari'))

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetail/input_b3-b1-b2-b12-l1_0-325_0-IsPICUtama'))

        WebUI.executeJavaScript('document.body.style.transform=\'scale(0.9)\'; document.body.style.transformOrigin=\'0 0\';', 
            null)

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetail/button_Kirim Tindak Lanjut_after-PIC-Utama'))

        WebUI.executeJavaScript('document.body.style.transform=\'none\'; document.body.style.transformOrigin=\'initial\';', 
            null)

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetail/button_Kirim Tindak Lanjut_Submit'))

        WebUI.delay(3)

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/span_SURAT PERINGATAN 2'))
    }
    
    if (sp2.trim() == '(0)') {
        WebUI.click(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/span_SURAT PERINGATAN 3'))
    }
    
    if (sp2.trim() == '(1)') {
        WebUI.click(findTestObject('Sprint-1/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetail/span_Surat_peringatan3'))

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetail/input_b3-b1-b2-b10-l1_0-283_0-Checkbox1'))

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetail/button_Kirim Tindak Lanjut'))

        WebUI.setText(findTestObject('Sprint-1/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetail/input_b3-b1-b2-b12-b2-NamaKaryawan'), 
            'Fatimah AZ')

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetail/button_Cari'))

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetail/input_b3-b1-b2-b12-l1_0-325_0-IsPICUtama'))

        WebUI.executeJavaScript('document.body.style.transform=\'scale(0.9)\'; document.body.style.transformOrigin=\'0 0\';', 
            null)

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetail/button_Kirim Tindak Lanjut_after-PIC-Utama'))

        WebUI.executeJavaScript('document.body.style.transform=\'none\'; document.body.style.transformOrigin=\'initial\';', 
            null)

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetail/button_Kirim Tindak Lanjut_Submit'))

        WebUI.delay(3)

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/span_SURAT PERINGATAN 3'))
    }
    
    if (sp3.trim() == '(0)') {
        WebUI.click(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/span_SURAT PERINGATAN 3'))
    }
    
    if (sp3.trim() == '(1)') {
        WebUI.click(findTestObject('Sprint-1/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetail/span_Surat_peringatan3'))

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetail/input_b3-b1-b2-b10-l1_0-283_0-Checkbox1'))

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetail/button_Kirim Tindak Lanjut'))

        WebUI.setText(findTestObject('Sprint-1/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetail/input_b3-b1-b2-b12-b2-NamaKaryawan'), 
            'Fatimah AZ')

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetail/button_Cari'))

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetail/input_b3-b1-b2-b12-l1_0-325_0-IsPICUtama'))

        WebUI.executeJavaScript('document.body.style.transform=\'scale(0.9)\'; document.body.style.transformOrigin=\'0 0\';', 
            null)

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetail/button_Kirim Tindak Lanjut_after-PIC-Utama'))

        WebUI.executeJavaScript('document.body.style.transform=\'none\'; document.body.style.transformOrigin=\'initial\';', 
            null)

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetail/button_Kirim Tindak Lanjut_Submit'))

        WebUI.delay(3)

        WebUI.click(findTestObject('Sprint-1/UAT/CBU/PIC-CBU-Submit-Tindak-Lanjut/Page_TindakLanjut/span_SURAT PERINGATAN 3'))
    }
}

