package sendEmail;

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint;
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase;
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData;
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject;

import com.kms.katalon.core.annotation.Keyword;
import com.kms.katalon.core.checkpoint.Checkpoint;
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW;
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile;
import com.kms.katalon.core.model.FailureHandling;
import com.kms.katalon.core.testcase.TestCase;
import com.kms.katalon.core.testdata.TestData;
import com.kms.katalon.core.testobject.TestObject;
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS;
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI;

import internal.GlobalVariable;
import java.security.Security;

public class ConfigOutlook {

	public static String pathSMTPHost="C:\\Users\\Public\\RPA_ALLIANZ\\Emails\\Credenciais\\configEmailConfig.properties";
	public static String auth; 
	public static String enable; 
	public static String hosts; 
	public static String port; 
	public static String protocols; 
	public static String trust; 
	
	/**
	 * @author ALZ_ServiceQA
	 * @return
	 */
	public static Properties configureOutLook(String host, String porta ){
		readConfigEmailConfig();
		Properties props = new Properties();
		props.put(auth, "false");
		props.put(enable, "true");
		props.put(hosts, host);
		props.put(port, porta);
		props.put(protocols, "TLSv1.2");
		props.put(trust, "*");
		System.out.println("configureOutLook done")
		return props;
	}

	/**
	 * @author ALZ_ServiceQA
	 * @return
	 */
	public static Properties configureOutLookAuth(String host, String porta ){
		readConfigEmailConfig();
		Properties props = new Properties();
		props.put(auth, "true");
		props.put(enable, "true");
		props.put(hosts, host);
		props.put(port, porta);
		props.put(protocols, "TLSv1.2");
		props.put(trust, "*");
		return props;
	}
	
	/**
	 * @author ALZ_SUP54955
	 */
	public static void readConfigEmailConfig(){
		Properties smtpHost  = new Properties();
		FileInputStream fis = new FileInputStream(pathSMTPHost);
		smtpHost .load(fis);
		auth=smtpHost.getProperty("auth");
		enable=smtpHost.getProperty("enable");
		hosts=smtpHost.getProperty("host");
		port=smtpHost.getProperty("port");
		protocols=smtpHost.getProperty("protocols");
		trust=smtpHost.getProperty("trust");
	}
	
	
	
}