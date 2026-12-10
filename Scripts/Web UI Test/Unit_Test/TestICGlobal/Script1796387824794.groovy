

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





String PSIS = "R\$ 3.055,81";
String TPDF= "2.975,03";


System.out.println(  calculoICGlobal(PSIS, TPDF) );

public static String calculoICGlobal(String premioTelaSistema, String premioTotalPDF){
	System.out.println()
		  premioTelaSistema = premioTelaSistema.replace("R\$","")
		  premioTelaSistema = premioTelaSistema.replace(".","")
		  premioTelaSistema = premioTelaSistema.replace(",",".").trim()
		  
		//  premioTotalPDF = premioTotalPDF.replace("R\$","")
		  premioTotalPDF = premioTotalPDF.replace(".","")
		  premioTotalPDF = premioTotalPDF.replace(",",".").trim()
		  
		  BigDecimal bigPremioTelaSistema = new BigDecimal(premioTelaSistema.toString());
		  BigDecimal bigPremioTotalPDF = new BigDecimal(premioTotalPDF.toString());
		  
		  BigDecimal ic = new BigDecimal(bigPremioTotalPDF*100/bigPremioTelaSistema)
		  BigDecimal icArredondado = ic.setScale(2, BigDecimal.ROUND_UP);
		  String strngic = icArredondado.toPlainString()
		  strngic = strngic.replace(".", ",")
		  System.out.println("Premio Recuperado ["+premioTelaSistema+"] Premio total ["+bigPremioTotalPDF+"] IC Global ["+strngic+"]")
	
		  return strngic
}







