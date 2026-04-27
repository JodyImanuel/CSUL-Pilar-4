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

WebUI.callTestCase(findTestCase('Login/Staff-CBU-Survey-Mobile'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Assign-Task-Mobile/Page_Home/img'))

WebUI.setText(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Assign-Task-Mobile/Page_AssetTarikan/input_Pemeriksaan Aset Tarikan_b4-b1-Input_TextVar'), 
    '06-LS-0005680-001')

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Assign-Task-Mobile/Page_AssetTarikan/div_Pemeriksaan Aset Tarikan_b4-b1-b1-Icon'))

WebUI.doubleClick(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Assign-Task-Mobile/Page_AssetTarikan/div_Pemeriksaan Aset TarikanCBUP4.30326445D_6bddee'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Assign-Task-Mobile/Page_AssetTarikanDetail/button_Survey'))

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Assign-Task-Mobile/Page_AssetTarikanQuestionAnswer/i_Hasil Kunjungan_icon accordion-icon fa fa_609333'))

WebUI.delay(3)

not_run: WebUI.setText(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Assign-Task-Mobile/Page_AssetTarikanQuestionAnswer/input_Tanggal Masuk Pool_b3-l2-13_0-l2-14_1_2d6e48'), 
    '01-04-2026')

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Assign-Task-Mobile/Page_AssetTarikanQuestionAnswer/input_Keberadaan Unit_b3-l2-31_0-l2-32_2-b2_373dab'))

WebUI.setText(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Assign-Task-Mobile/Page_AssetTarikanQuestionAnswer/textarea_Lokasi Aset_b3-l2-31_0-l2-32_3-b2-_5599d5'), 
    'Kondisi barang baik')

WebUI.setText(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Assign-Task-Mobile/Page_AssetTarikanQuestionAnswer/textarea_Hasil Pemeriksaan RCU_b3-l2-31_0-l_418d87'), 
    'Barang baik')

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Assign-Task-Mobile/Page_AssetTarikanQuestionAnswer/i_Foto Kunjungan_icon accordion-icon fa fa-_bcc59f_1'))

WebUI.delay(60)

not_run: WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Assign-Task-Mobile/Page_AssetTarikanQuestionAnswer/div_Ambil Foto_5'))

not_run: WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Assign-Task-Mobile/Page_AssetTarikanQuestionAnswer/div_Kamera_5'))

not_run: WebUI.delay(5)

not_run: WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Assign-Task-Mobile/Page_AssetTarikanQuestionAnswer/div_Ambil Foto_6'))

not_run: WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Assign-Task-Mobile/Page_AssetTarikanQuestionAnswer/div_Kamera_6'))

not_run: WebUI.delay(5)

not_run: WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Assign-Task-Mobile/Page_AssetTarikanQuestionAnswer/div_Ambil Foto_7'))

not_run: WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Assign-Task-Mobile/Page_AssetTarikanQuestionAnswer/div_Kamera_7'))

not_run: WebUI.delay(5)

not_run: WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Assign-Task-Mobile/Page_AssetTarikanQuestionAnswer/div_Ambil Foto_8'))

not_run: WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Assign-Task-Mobile/Page_AssetTarikanQuestionAnswer/div_Kamera_8'))

not_run: WebUI.delay(5)

not_run: WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Assign-Task-Mobile/Page_AssetTarikanQuestionAnswer/div_Ambil Foto_9'))

not_run: WebUI.delay(5)

WebUI.click(findTestObject('Object Repository/Sprint-3/CBU/Staff-CBU-Assign-Task-Mobile/Page_AssetTarikanQuestionAnswer/div_Skip to Content (Press Enter)Pemeriksaa_ca76a6'), 
    FailureHandling.STOP_ON_FAILURE)

