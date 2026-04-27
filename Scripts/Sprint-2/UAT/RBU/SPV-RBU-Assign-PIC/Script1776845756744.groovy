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

WebUI.click(findTestObject('Sprint-1/UAT/CBU/SPV-CBU-Assign-PIC/Page_Dashboard/Tindak_Lanjut'))

WebUI.click(findTestObject('Sprint-1/UAT/CBU/SPV-CBU-Assign-PIC/Page_Dashboard/collection_recovery'))

WebUI.click(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Assign-PIC/Page_Dashboard/a_Surat Tugas  Surat Kuasa'))

WebUI.selectOptionByValue(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutSTSK/select_Cabang'), '24', 
    false)

WebUI.selectOptionByValue(findTestObject('Sprint-2/UAT/RBU/SPV-RBU-Assign-PIC/Page_TindakLanjutSTSK/select_Pilih Opsi_status'), 
    '4', false)

WebUI.click(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutSTSK/button_Cari'))

WebUI.click(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutSTSK/button_Tindak Lanjut'))

STSKRUN()

WebUI.delay(3)

def STSKRUN() {
    def sp1 = WebUI.getText(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetailSTSK/span_(1)'))

    def sp2 = WebUI.getText(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetailSTSK/span_(2)'))

    if (sp1 == '(0)') {
        WebUI.click(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetailSTSK/span_surat_kuasa'))
    }
    
    if (sp1 == '(1)') {
        WebUI.click(findTestObject('Sprint-2/UAT/RBU/SPV-RBU-Assign-PIC/Page_TindakLanjutDetailSTSK/input_Action_b3-b1-b2-b5-l1_0-194_0-Checkbox3'))

        WebUI.click(findTestObject('Sprint-2/UAT/RBU/SPV-RBU-Assign-PIC/Page_TindakLanjutDetailSTSK/button_Kirim Tindak Lanjut'))

        WebUI.setText(findTestObject('Sprint-2/UAT/RBU/SPV-RBU-Assign-PIC/Page_TindakLanjutDetailSTSK/input_Nama Karyawan_b3-b1-b2-b8-b2-NamaKaryawan'), 
            'Fatimah AZ')

        WebUI.click(findTestObject('Sprint-2/UAT/RBU/SPV-RBU-Assign-PIC/Page_TindakLanjutDetailSTSK/button_Cari'))

        WebUI.click(findTestObject('Sprint-2/UAT/RBU/SPV-RBU-Assign-PIC/Page_TindakLanjutDetailSTSK/input_Tambah_b3-b1-b2-b8-l1_0-321_0-IsPICUtama'))

        WebUI.executeJavaScript('document.body.style.transform=\'scale(0.9)\'; document.body.style.transformOrigin=\'0 0\';', 
            null)

        WebUI.click(findTestObject('Sprint-2/UAT/RBU/SPV-RBU-Assign-PIC/Page_TindakLanjutDetailSTSK/button_Kirim Tindak Lanjut_1'))

        WebUI.executeJavaScript('document.body.style.transform=\'none\'; document.body.style.transformOrigin=\'initial\';', 
            null)

        WebUI.click(findTestObject('Sprint-2/UAT/RBU/SPV-RBU-Assign-PIC/Page_TindakLanjutDetailSTSK/button_Kirim Tindak Lanjut_pop_up'))

        WebUI.click(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetailSTSK/span_surat_kuasa'))
    }
    
    if (sp2 == '(0)') {
        WebUI.click(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetailSTSK/span_surat_kuasa'))
    }
    
    if (sp2 == '(1)') {
        WebUI.click(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetailSTSK/input_b3-b1-b2-b7-l1_0-306_0-Checkbox3'))

        WebUI.click(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetailSTSK/button_Kirim Tindak Lanjut'))

        WebUI.setText(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetailSTSK/input_b3-b1-b2-b8-b2-NamaKaryawan'), 
            'Fatimah AZ')

        WebUI.click(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetailSTSK/button_Cari'))

        WebUI.click(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetailSTSK/input_b3-b1-b2-b8-l1_0-338_0-IsPICUtama'))

        WebUI.executeJavaScript('document.body.style.transform=\'scale(0.9)\'; document.body.style.transformOrigin=\'0 0\';', 
            null)

        WebUI.click(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetailSTSK/button_Kirim Tindak Lanjut_pop_up_submit'))

        WebUI.executeJavaScript('document.body.style.transform=\'none\'; document.body.style.transformOrigin=\'initial\';', 
            null)

        WebUI.click(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutDetailSTSK/button_Kirim Tindak Lanjut_pop_up_New'))
    }
}

