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

WebUI.selectOptionByValue(findTestObject('Sprint-2/UAT/RBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutSTSK/select_Pilih Opsi_status'), 
    '0', false)

WebUI.click(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutSTSK/button_Cari'))

WebUI.click(findTestObject('Sprint-2/UAT/CBU/SPV-CBU-Assign-PIC/Page_TindakLanjutSTSK/button_Tindak Lanjut'))

STSKRUN()

WebUI.delay(3)

def STSKRUN() {
    def sp1 = WebUI.getText(findTestObject('Sprint-2/UAT/CBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutDetailSTSK/span_(1)'))

    def sp2 = WebUI.getText(findTestObject('Sprint-2/UAT/CBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutDetailSTSK/span_(2)'))

    if (sp1 == '(0)') {
        WebUI.click(findTestObject('Sprint-2/UAT/CBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutDetailSTSK/span_surat_kuasa'))
    }
    
    if (sp1 == '(1)') {
        WebUI.click(findTestObject('Sprint-2/UAT/RBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutDetailSTSK/button_Tindak Lanjut_surat-kuasa'))

        WebUI.selectOptionByValue(findTestObject('Sprint-2/UAT/RBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutPersetujuanSTSK/select_Select a category-surat-kuasa'), 
            '0', false)

        WebUI.setText(findTestObject('Sprint-2/UAT/RBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutPersetujuanSTSK/textarea_Catatan_surat-kuasa'), 
            'Data Approved ya')

        WebUI.click(findTestObject('Sprint-2/UAT/RBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutPersetujuanSTSK/button_Submit-surat-kuasa'))

        WebUI.click(findTestObject('Sprint-2/UAT/CBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutDetailSTSK/span_surat_kuasa'))
    }
    
    if (sp2 == '(0)') {
        WebUI.click(findTestObject('Sprint-2/UAT/CBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutDetailSTSK/span_surat_kuasa'))
    }
    
    if (sp2 == '(1)') {
        WebUI.click(findTestObject('Sprint-2/UAT/CBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutDetailSTSK/button_Tindak Lanjut'))

        WebUI.selectOptionByValue(findTestObject('Sprint-2/UAT/CBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutPersetujuanSTSK/select_b3-b1-l1-345_0-b2-TindakLanjutStatus'), 
            '0', false)

        WebUI.setText(findTestObject('Sprint-2/UAT/CBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutPersetujuanSTSK/textarea_b3-b1-l1-345_0-b2-TextArea_Remarks'), 
            'Data Approved ya')

        WebUI.click(findTestObject('Sprint-2/UAT/CBU/SPV-RBU-Submit-Tindak-Lanjut/Page_TindakLanjutPersetujuanSTSK/button_Submit'))
    }
}

