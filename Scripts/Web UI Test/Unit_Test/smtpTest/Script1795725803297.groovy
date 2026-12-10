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
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable









String path="C:\\Users\\Public\\RPA_ALLIANZ\\Emails\\Credenciais\\configEmailConfig.properties";


lerConfiguraçõesSMTPHost(path);





	/**
	 *
	 * @param path
	 * @return
	 */
	public static lerConfiguraçõesSMTPHost(String path){
		Properties props = new Properties();
		FileInputStream fis = new FileInputStream(path);
		props.load(fis);
			
		String auth=props.getProperty("auth");
		String enable=props.getProperty("enable");
		String host=props.getProperty("host");
		String port=props.getProperty("port");
		String protocols=props.getProperty("protocols");
		String trust=props.getProperty("trust");
		
		System.out.println(auth);
		System.out.println(enable);
		System.out.println(host);
		System.out.println(port);
		System.out.println(protocols);
		System.out.println(trust);
		
		
		
	}





