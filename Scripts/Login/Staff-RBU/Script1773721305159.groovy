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

WebUI.openBrowser('')

WebUI.navigateToUrl('https://sakti-sandbox.csulfinance.com/CSULFoundation_Login/Login')

not_run: WebUI.navigateToUrl('https://sakti-test.csulfinance.com/CSULFoundation_Login/Login?RedirectURL=https%3A%2F%2Fsakti-test.csulfinance.com%2F')

WebUI.maximizeWindow()

WebUI.setText(findTestObject('Object Repository/Login/SPV-CBU-Login/Page_Login/input_Username_Input_UsernameVal'), 'dede.ariyanto')

WebUI.setEncryptedText(findTestObject('Object Repository/Login/SPV-CBU-Login/Page_Login/input_Password_Input_PasswordVal'), 
    'DKZg8gTnVzw=')

not_run: WebUI.delay(15)

WebUI.click(findTestObject('Object Repository/Login/SPV-CBU-Login/Page_Login/button_Login'))

WebUI.verifyElementVisible(findTestObject('Object Repository/Login/Staff-RBU-Login/Page_ApplicationsCatalog/span_Risk Control Unit Application'), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.waitForElementPresent(findTestObject('Object Repository/Login/Staff-RBU-Login/Page_ApplicationsCatalog/span_Risk Control Unit Application'), 
    10)

WebUI.doubleClick(findTestObject('Object Repository/Login/Staff-RBU-Login/Page_ApplicationsCatalog/span_Risk Control Unit Application'))

WebUI.verifyElementVisible(findTestObject('Object Repository/Login/Staff-RBU-Login/Page_Dashboard/span_Dashboard_1'))

