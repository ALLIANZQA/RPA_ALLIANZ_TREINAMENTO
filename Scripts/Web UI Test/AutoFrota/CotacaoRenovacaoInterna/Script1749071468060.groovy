import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import internal.GlobalVariable as GlobalVariable
import rpacommands.rpaCommands

try {
	/**
	 * Demanda IBLBDM-70966
	 * Rapid Frota _Robô para digitação dados Renovação Interna
	 * Desenvolvimento: 04/06/2025
	 * Atualização 01/04/26
	 * Atualização 01/05/26
	 * Atualização 30/10/26
	 *
	 */
	autofrota.CotacaoRenovacaoInternaFuncionalidades.fluxoCotacaoRenovacaoInterna('CotacaoRenovacaoInterna',"PRD");
	WebUI.closeBrowser();
 }
   catch (Exception e) {
   System.err.println("Falha ao executar fluxo de Cotacao Renovacao Interna"+ e);
   autofrota.CotacaoRenovacaoInternaFuncionalidades.enviarEmailError("Error", 'ReentradaPropostaAuto' );
   WebUI.closeBrowser();
}



