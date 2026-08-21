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

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Assign-PIC/Page_Dashboard/div_Tindak Lanjut'))

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Assign-PIC/Page_Dashboard/div_Collection  Recovery'))

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Assign-PIC/Page_Dashboard/a_Mobile Collection'))

WebUI.setText(findTestObject('Sprint-4/RBU/SPV-RBU-Assign-PIC/Page_TindakLanjutMC/Page_TindakLanjutMC/input_StartDate'), 
    '23-07-2026')

WebUI.setText(findTestObject('Sprint-4/RBU/SPV-RBU-Assign-PIC/Page_TindakLanjutMC/Page_TindakLanjutMC/input__EndDate'), 
    '23-07-2026')

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Assign-PIC/Page_TindakLanjutMC/select_Pilih OpsiBALI ABU 1BANDUNG ABU 1BAN_e1d45f'), 
    '24', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Assign-PIC/Page_TindakLanjutMC/select_Pilih OpsiMenunggu PersetujuanDikemb_1812a2'), 
    '4', true)

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Assign-PIC/Page_TindakLanjutMC/button_Cari'))

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Assign-PIC/Page_TindakLanjutMC/button_Tindak Lanjut'))

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Assign-PIC/Page_TindakLanjutDetailMC/input_Tindak Lanjut_b3-b1-l1_0-191_0-Checkbox2'))

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Assign-PIC/Page_TindakLanjutDetailMC/button_Kirim Tindak Lanjut'))

WebUI.setText(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Assign-PIC/Page_TindakLanjutDetailMC/input_Nama Karyawan_b3-b1-b6-b2-NamaKaryawan'), 
    'Fatimah AZ')

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Assign-PIC/Page_TindakLanjutDetailMC/button_Cari'))

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Assign-PIC/Page_TindakLanjutDetailMC/input_Tambah_b3-b1-b6-l1_0-324_0-IsPICUtama'))

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Assign-PIC/Page_TindakLanjutDetailMC/button_Kirim Tindak Lanjut_1'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Assign-PIC/Page_TindakLanjutDetailMC/div_Apakah Anda yakin ingin mengirimkan tin_b488dd'), 
    5)

WebUI.click(findTestObject('Object Repository/Sprint-4/RBU/SPV-RBU-Assign-PIC/Page_TindakLanjutDetailMC/button_Kirim Tindak Lanjut_2'))

WebUI.delay(3)

