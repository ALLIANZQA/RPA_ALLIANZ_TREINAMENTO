

import java.io.File
import java.util.List

import auxiliares.leitorPdf;
import auxiliares.StringFormatter;
import rpacommands.rpaCommands;


String path="C:\\Users\\Alz_sup54955\\Downloads\\";
//String nome="PDF da cotação"; 
String ext=".pdf";

//System.out.println("PATH "+rpaCommands.caminhoFonte)



//System.out.println("["+retornaNomeArquivo()+"]")


public static String retornaNomeArquivo(){
	List<File> arquivosPdf = leitorPdf.identificaArquivo(rpaCommands.caminhoFonte,".pdf")
	String nome;
	for(int i=0;i<arquivosPdf.size();i++){
	//	System.out.println("["+i+"] ["+arquivosPdf[i]+"]")
		nome = arquivosPdf[i].toString().replace("C:\\Users\\Alz_sup54955\\Downloads\\", "");
	}
	return nome; 
}


//System.out.println( "NAME FILE " + )

//System.out.println( "EXIST FILE "+leitorPdf.existeArquivoXpath(path, nome) )



ArrayList<ArrayList<String>> cotacoes = new ArrayList<ArrayList<String>>();

cotacoes.add(leitorPdf.pdfReaderNPagesList("C:\\Users\\Alz_sup54955\\Downloads\\54a29c6b-cded-427d-b6cb-516371d14caf-PDF da cotação.pdf"));


//cotacoes.add(leitorPdf.pdfReaderNPages("C:\\Users\\Public\\e5a2e3a5-2491-4d76-9618-371173528def@PDF da cotação (1).pdf"));


for(int i = 0; i<cotacoes.size();i++ ){
	int l = i+1;
	System.out.println("\nList: "+l+" **************************************************************************\n")
	
	for(int j = 0; j<cotacoes.get(i).size();j++){
			   System.out.println("["+j+"] - ["+cotacoes[i][j].toString()+"]");
			   
			   if(cotacoes[i][j].toString().contains("Código Cooperativa:")){
				   System.out.println( StringFormatter.nextStop(cotacoes[i][j].toString(), "Código Cooperativa:", 1) );
	//			   break;
			   }
			   
			   
	//		   System.out.println("FOUND ["+StringFormatter.nextStop(cotacoes[i][j].toString(), "Código Cooperativa:", 1)+"]");
	}
}


//StringFormatter.indexGroupLine(leitorPdf.pdfReaderNPagesList("C:\\Users\\Public\\41f09642-dd57-463f-95c3-7fd5c4cde86f@PDF da cotação (1).pdf"), "Parcelas Juros","Juros")



