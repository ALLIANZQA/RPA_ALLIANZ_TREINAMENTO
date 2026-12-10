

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


import auto.ReentradaPropostaAutoFuncionalidades;
import auxiliares.leitorPdf;

import java.io.File
import java.util.List

import auxiliares.leitorPdf;
import auxiliares.StringFormatter;
import rpacommands.rpaCommands;



 //String s = "APPLICATION.PAGE.PDADOSRISCORESIDIGIT : 2013-RESIDÊNCIA [823052210]";


 //System.out.println("RESULTADO : "+ StringFormatter.pointStopWord(s, 0) )



//String filepath = "C:\\Users\\Alz_sup54955\\Downloads\\"
//String arquivo = "389216282 Cotação Fabio Goes"

//String filepath = "\\Ntxnas1.intrallianz.es\\brasil\\DIRETORIAS\\DIR EXE OPERACOES\\DIR TI\\SUPERINT DESENV PRODUTOS\\RPA\\Denilson\\"
//String arquivo = "54a29c6b-cded-427d-b6cb-516371d14caf-PDF da cotação"


//String texto1 = "[13] [Vigência: das 24H de 25/03/2025 às 24H de 25/03/2026 Nº da Apólice: ]"

ArrayList<ArrayList<String>> cotacoes = new ArrayList<ArrayList<String>>();
//cotacoes.add(leitorPdf.pdfReaderNPagesList(filepath+arquivo+".pdf"));


cotacoes.add(leitorPdf.pdfReaderNPagesList("C:\\Users\\Alz_sup54955\\Downloads\\54a29c6b-cded-427d-b6cb-516371d14caf-PDF da cotação.pdf"));

//pegaCotacao(cotacoes)

List<String> linha = new ArrayList<String>()

linha = pegaCotacaoResidencia(cotacoes)

//System.out.println(linha.size())

//String txt = retornaLinha(linha, "Cotação")

//System.out.println(txt)


System.out.println( StringFormatter.startWhitch(retornaLinha(linha, "Total"), "Total") )

System.out.println( StringFormatter.retornaProximaLinha(linha,"Preço por Cobertura") )

 
public static List<String> pegaCotacaoResidencia(ArrayList<ArrayList<String>> cotacoes){
	List<String> linha = new ArrayList<String>()
	for(int i = 0; i<cotacoes.size();i++ ){
		int l = i+1;
		System.out.println("\nList: "+l+" **************************************************************************\n")
		for(int j = 0; j<cotacoes.get(i).size();j++){
				   System.out.println("["+j+"] - ["+cotacoes[i][j].toString()+"]");
				   linha.add(cotacoes[i][j].toString());
		}
	}
	return linha;
}


public static List<String> pegaCotacao(ArrayList<ArrayList<String>> cotacoes){
	List<String> linha = new ArrayList<String>()
	for(int i = 0; i<cotacoes.size();i++ ){
		int l = i+1;
		System.out.println("\nList: "+l+" **************************************************************************\n")
		for(int j = 0; j<cotacoes.get(i).size();j++){
			linha.add(cotacoes[i][j].toString());
		}
	}
	
	for(int i = 0;i< linha.size();i++){
		if(linha.get(i).contains("Nome:")){
		System.out.println("["+i+"] ["+linha.get(i)+"]")
		}
	}
	return linha;
}




//linha = pegaCotacaoResidencia(cotacoes)





//buscaComAntecessor(linha, "Página 2 de 5 Nº", "Cotação:")

//buscaComAntecessor(linha, "INFORMAÇÕES DO SEU SEGURO", "Vigência:")


public static String retornaLinha(List<String> linha, String path ){
	System.out.println("BUSCA POR LINHA \n")
	String texto;
	for(int i = 0;i< linha.size();i++){
		if(linha.get(i).contains(path)){
		   // System.out.println("["+i+"] ["+linha.get(i)+"]")
		   texto = linha.get(i);
		   break;
		  }
	}
	return texto;
}


public static String buscaComAntecessor(List<String> linha, String antecessor, String path ){
	System.out.println("BUSCA COM ANTECESSOR \n")
	String texto;
	for(int i = 0;i< linha.size();i++){
		
		System.out.println("["+i+"] ["+linha[i] +"]")
		if(linha.get(i).contains(antecessor)){
			int next = i+1;
			if(linha.get(next).contains(path)){
				 System.out.println("["+next+"] ["+linha.get(next)+"]")
			 texto = linha.get(next);
			break;
			}
		   }
		
		   
		   
	}
	return texto;
}



//[0] [COTAÇÃO]
//[11] [SUAS INFORMAÇÕES]
//[24] [INFORMAÇÕES DO CONDUTOR PRINCIPAL]
//[31] [DETALHES DAS OFERTAS]




