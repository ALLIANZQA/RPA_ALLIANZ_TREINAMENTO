package residencia


import java.time.Duration
import java.time.Instant
import com.kms.katalon.core.testdata.TestData
import auxiliares.MenuMatriz
import internal.GlobalVariable
import rpacommands.rpaCommands
import auxiliares.ExtractDates
import auxiliares.StringFormatter
import auxiliares.FileInput
import sendEmail.emailDinamico;
import auxiliares.timer;
import auxiliares.GetHost;
import auxiliares.CurrencyMonetary;

import java.util.ArrayList
import java.util.List
import java.util.Map

import org.openqa.selenium.WebElement

import auxiliares.leitorPdf;
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI


public class EntradaManualResidenciaFuncionalidades  extends rpaCommands{
	
	
	private static TestData data
	private static TestData dataOperacao
	private static String testDataPath = 'Data Files/Marketing/GestaoReclamacaoAutomatico/GestaoReclamacaoAutomaticoDataData'
	private static String path
	private static String alerta
	private static String retorno
	private static int cellCheck = 25;
	private static Instant start;
	private static Instant end;
	private static Duration timeLapnse;
	private static String docName = "GestaoReclamacaoAutomatico.xlsx"
	private static int cellCheckAlert = 26;
	private static boolean enviado = true;
	private static String xpath;
	private static String tela;
	private static boolean erroTela = false;
	private static String msgAlerta
	private static String status
	private static String cotTicket;
	private static boolean ticket = true;
	private static String abaGestorOperacoes = "GestorOperacoes";
	private static String aGOS = "GOS";
	private static ArrayList<ArrayList<String>> cotacoes = new ArrayList<ArrayList<String>>();
	private static List<String> cotacao = new ArrayList<String>()
	private static ArrayList<ArrayList<String>> formularios = new ArrayList<ArrayList<String>>();
	private static List<String> formulario = new ArrayList<String>()
	private static Map<Integer,String> hasdates = new HashMap<Integer, String>();
	
	private static String pathPDFValue ="C:\\Users\\Public\\RPA_ALLIANZ\\Data Files\\Auto\\ReentradaPropostaAuto\\Arquivos\\";
	
	
	/**
	 * @author be54955
	 * @param aba
	 * @param a
	 * @return
	 */
	public static init(String aba, String a){
		try{
			acessoAmbiente(aba,a)
			WebUI.delay(20);
		} catch (Exception e){}
	}
	
	/**
	 * @author T_DCDias
	 * @return
	 */
	public static initDataFiles(){
		data = findTestData(testDataPath)
		path = data.sourceUrl
	}
	
	/**
	 * @author be54955
	 * @param aba
	 * @return
	 */
	public static reprocessaFalhas(String aba, String a){
		System.err.println('Reprocessa Falhas')
		initDataFiles()
		if(validaDados(cellCheck)){
			fluxoCompletoEntradaManualResidencia(aba,a)
			reprocessaFalhas(aba,a)
		}
	}
	
	/**
	 * @author T_DCDias
	 * @param tipoAba
	 * @return
	 */
	public static boolean validaDados(int cellStatus){
		boolean value
		for (int i = 1; i <= data.getRowNumbers(); i++) {
			if (data.getValue(cellStatus, i).equals('Processar')) {
				value = true
				break;
			} else {
				value = false
			}
		}
		System.err.println('Data ['+value+']')
		return value
	}
	
	/**
	 * @author ALZ_ServiceQA
	 * @param sinistro
	 * @param v
	 * @return
	 */
	public static List<String> lista( List<String> registros , int v){
		for (int i = 1; i <= data.getColumnNumbers(); i++) {
			int d = i -1
			registros[d] = data.getValue(i, v).trim()
		}

		for (int j = 0; j < registros.size();j++ ){
			System.err.println("["+j+"] ["+registros[j]+"]")
		}
		return registros
	}
	
	/**
	 * @author Alz_sup54955
	 * @param i
	 * @return
	 */
	public static List<String> pegaCotacaoIndex(int i){
		List<String> linha = new ArrayList<String>()
			System.out.println("\nList: "+i+" **************************************************************************\n")
			for(int j = 0; j<cotacoes.get(i).size();j++){
				linha.add(cotacoes[i][j].toString());
			}
		
		for(int x = 0;x< linha.size();x++){
			System.out.println("["+x+"] ["+linha.get(x)+"]")
		}
		
		return linha;
	}
	
	/**
	 * @author Alz_sup54955
	 * @return
	 */
	public static List<String> pegaCotacao(){
		List<String> linha = new ArrayList<String>()
		for(int i = 0; i<cotacoes.size();i++ ){
			int l = i+1;
			System.out.println("\nList: "+l+" **************************************************************************\n")
			for(int j = 0; j<cotacoes.get(i).size();j++){
				linha.add(cotacoes[i][j].toString());
			}
		}
		
		for(int i = 0;i< linha.size();i++){
			System.out.println("["+i+"] ["+linha.get(i)+"]")
		}
		
		return linha;
	}
	
	/**
	 * @author Alz_sup54955
	 * @return
	 */
	public static List<String> pegaFormulario(){
		List<String> linha = new ArrayList<String>()
		for(int i = 0; i<formularios.size();i++ ){
			int l = i+1;
			System.out.println("\nList: "+l+" **************************************************************************\n")
			for(int j = 0; j<formularios.get(i).size();j++){
				linha.add(formularios[i][j].toString());
			}
		}
		
		for(int i = 0;i< linha.size();i++){
			System.out.println("["+i+"] ["+linha.get(i)+"]")
		}
		
		return linha;
	}
	
	/**
	 * @author Alz_sup54955
	 * @param i
	 * @return
	 */
	public static List<String> pegaFormularioIndex(int i){
		List<String> linha = new ArrayList<String>()
		System.out.println("\nList: "+i+" **************************************************************************\n")
		for(int j = 0; j<formularios.get(i).size();j++){
				linha.add(formularios[i][j].toString());
		}
		for(int x = 0;x< linha.size();x++){
			System.out.println("["+x+"] ["+linha.get(x)+"]")
		}
		return linha;
	}
	
	/**
	 * @author ALZ_SUP54955
	 * @param premioTelaSistema
	 * @param premioTotalPDF
	 * @return
	 */
	public static String calculoICGlobal(String premioTelaSistema, String premioTotalPDF){
		
			// premioTelaSistema = premioTelaSistema.replace("R\$","")
			  premioTelaSistema = premioTelaSistema.replace(".","")
			  premioTelaSistema = premioTelaSistema.replace(",",".").trim()
			  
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
	
	/**
	 * @author be54955
	 * @param aba
	 * @return
	 */
	public static fluxoEntradaManualResidencia(String aba, String f, String a){
		System.out.println()
		if(FileInput.validaExistenciaDeArquivo(pathFile)){
			FileInput.criaLog( ExtractDates.dataAtual() , pathFile);
			FileInput.atualizaLog( ExtractDates.horaAtualizada() , pathFile);
			FileInput.atualizaLog( Instant.now().toString(), pathFile)
		}
		fluxoCompletoEntradaManualResidencia(aba,f,a)
		reprocessaFalhas(aba,a)
		FileInput.atualizaLog(Instant.now().toString(), pathFile)
		List<String> times = rpaCommands.convertToInstant(pathFile);
		String dataInicio = times[0];
		String horaInicial =  times[1];
		timeLapnse = Duration.between( Instant.parse(times[2]), Instant.parse(times[3]));
		String dataFinal = ExtractDates.dataAtual();
		String horaFinal =  ExtractDates.horaAtualizada();
		try{
			enviaEmailResumido(aba, timeLapnse, dataInicio, dataFinal, horaInicial, horaFinal );
		} catch (Exception e){
		}
	}
	
	/**
	 * @author Alz_sup54955
	 * @param tipoAba
	 * @param timeLapnse
	 * @param dataInicio
	 * @param dataFinal
	 * @param horaInicial
	 * @param horaFinal
	 * @return
	 */
	public static enviaEmailResumido(String tipoAba, Duration timeLapnse, String dataInicio, String dataFinal, String horaInicial, String horaFinal){
		System.out.println()
		try{
			if(!validaDados(cellCheck)){
				String pathTxtEmailConfig = "C:\\Users\\Public\\RPA_ALLIANZ\\Emails\\Marketing\\GestaoReclamacao\\ConfiguracoesGestaoReclamacaoAutomatico.txt";
				lerConfigurações(pathTxtEmailConfig)
				System.out.println(pathTxtEmail)
				String emaildestination = StringFormatter.formatterEmailDestination(FileInput.readFile(pathTxtEmail));
				// FORMATA SAIDA DO TEMPO DE EXECUÇÃO
				long segds = timeLapnse.toSeconds();
				String hours = timeLapnse.toHours()+"h "+
						timer.converteMinutos(timeLapnse.toHours(), timeLapnse.toMinutes())+"m "+
						timer.converteSegundos(timeLapnse.toMinutes(),segds)+"s";
				// ENVIO DE E-MAIL
				//DADOS DO DOCUMENTO
				initDataFiles();
				// ENVIA E-MAIL DINAMICO
				emailDinamico.enviaEmailDinamico(sender, emaildestination, tipoAba, path, docName, emailDinamico.listaDeAlertas(data, cellCheckAlert)  , hours, horaInicial, horaFinal,  GetHost.getHostname() , dataInicio, dataFinal, "" );
				FileInput.deletaArquivoPdf(pathFile);
			 }
		} catch (Exception e){}
	}
	
	/**
	 * @author be54955
	 * @param aba
	 * @return
	 */
	public static fluxoCompletoEntradaManualResidencia(aba,f,a){
		System.out.println()
		
		reentradaResidencia(aba, a)
		
		deletarTodosOsArquivos()
	    acessoAmbienteForce(f)
		System.out.println()
		WebUI.delay(5);
		clicarEmElementoDaTela('/*/body/div[2]/div[2]/div[1]/div[2]/div/div/div/div/div/div/div/div[1]/div[2]/div[1]', 5);
		WebUI.delay(5);
		String xpath = '//*[@id="root"]/div/div[2]/div/div[2]/div[2]/div/div[3]'
		String tag ="tr";
		selecionaListaDeElementos(xpath,tag)
		if(listOfElements.size()>0){
		  for(int i = 0; i < listOfElements.size(); i++){  
			  if(i>0){
			     System.out.println("["+i+"] ["+listOfElements.get(i).getText()+"]")
			     listOfElements.get(i).click();
			     WebUI.delay(2)
			     selecionaPDF()
			     if(leitorPdf.existeArquivoXpath(caminhoFonte,"PDF da cotação")){
			        reentradaResidencia(aba,a)
			     }
			  }
		  }
		} else {
		  WebUI.closeBrowser();
		}
	}

	/**
	 * @author ALZ_SUP54955	
	 */
	public static void selecionaPDF(){
		System.out.println()
		try{
			List<WebElement> listOfElementsDocs = listaDeElementos('//*[@id="root"]/div/div[2]/div/div[2]/div[3]/div', 'div')
			 for(int j = 0; j < listOfElementsDocs.size(); j++){
				 System.out.println(j)
			     if(verificaTexto("PDF da cotação.pdf", j) ){
			        clicarEmElementoDaTela('//*[@id="root"]/div/div[2]/div/div[2]/div[3]/div/div[2]/div/div/div['+j+']/div/div/div/div[2]/div[1]/div[2]', 0);
				    WebUI.delay(5);
					clicarEmElementoDaTela('//*[@id="root"]/div/div[2]/div/div[2]/div[1]/div/div[2]/div[2]/div/div[2]/div/div[1]/div/div[2]/div/div[2]/div[2]/div[2]', 0);
					WebUI.delay(15)
					break;
			     }
			 }
		}  catch (Exception e){
		
		}
	}
	
	/**
	 * @author ALZ_SUP54955
	 * @param s
	 * @param i
	 * @return
	 */
	public static boolean verificaTexto(String s, int i){
		boolean b=false;
	  	String txt = recuperaValor('//*[@id="root"]/div/div[2]/div/div[2]/div[3]/div/div[2]/div/div/div['+i+']/div/div', 'textContent', 1)
		if(txt.contains(s)){
				System.out.println("CONTEN...")
				System.out.println()
				b=true;
		}
		System.out.println(b)
        return b;
	}
	
	/**
	 * @author ALZ_SUP54955
	 * @param aba
	 * @param a
	 * @return
	 */
	public static reentradaResidencia(String aba,String a){
		
	//		for(int i = 1; i <= data.getRowNumbers(); i++) {
				int i = 1
				int j =  i - 1
		//		if (data.getValue(cellCheck, i).equals('Processar')) {
				//	if(gestorOperacoesBaixaDeArquivos()){
				      System.out.println()
					  String path = caminhoFonte+retornaNomeArquivo();
		              System.out.println(path)
		              carregaArquivosCotacoes(path);
					  
					  List<String> registros = new ArrayList<>();
					  List<String> cotacao = new ArrayList<String>()
				//	  List<String> formulario = new ArrayList<String>()
					  cotacao = pegaCotacaoIndex(0);
					  
				//	  System.out.println( StringFormatter.startWhitch(StringFormatter.retornaLinha(cotacao, "Cotação"), "Cotação") )
					 
					  
					  registros[0]=StringFormatter.startWhitch(StringFormatter.retornaLinha(cotacao, "Cotação"), "Cotação"); //Numero da cotação 
					  registros[1]=StringFormatter.startWhitch(StringFormatter.retornaLinha(cotacao, "Seguro:"), "Seguro:"); //Tipo de seguro 
					  registros[2]=StringFormatter.startWhitch(StringFormatter.retornaLinha(cotacao, "Total"), "Total"); //Prêmio total 
					  registros[3]=StringFormatter.retornaProximaLinha(cotacao,"Preço por Cobertura"); //Tipo Comertura
					  
					  
					  System.out.println(  registros[0] )
					  
					  
					  //formulario = pegaFormularioIndex(0)
				//	  lista( registros , i)
					  init(aba,a);
						if(entrada(registros, cotacao, aba, a)) {
							try{
								deletarTodosOsArquivos()
								fecharTiketGestorOperacoes()
								auxiliares.WriteExcelFactory.updateSheetLine("", j, path, "Processado", 3, aba);
								auxiliares.WriteExcelFactory.updateSheetLine("", j, path, alerta, 4, aba);
							} catch (Exception e){}
						} else {
							try{
								fecharTiketGestorOperacoesComErro(alerta)
								deletarTodosOsArquivos()
								auxiliares.WriteExcelFactory.updateSheetLine("", j, path, "Processado", 3, aba);
								auxiliares.WriteExcelFactory.updateSheetLine("", j, path, "Alerta: Falha ao importar os dados. "+alerta, 4, aba);
							} catch (Exception e){}
						}
						registros.clear();
						cotacao.clear();
						formulario.clear();
			//		}
				//	} else {
				//	    try{
				//		  auxiliares.WriteExcelFactory.updateSheetLine("", j, path, "Processado", 3, aba);
				//		  auxiliares.WriteExcelFactory.updateSheetLine("", j, path, "Alerta: Falha ao importar arquivos do gestor de operações. "+alerta, 4, aba);
				//	    } catch (Exception e){}
				//		WebUI.closeBrowser();
				//	}
		
	}
	
	/**
	 * @author Alz_sup54955
	 */
	public static void deletarTodosOsArquivos(){
		if(leitorPdf.existeArquivoXpath(caminhoFonte,"PDF da cotação")){
		  deletaArquivoPdf(leitorPdf.pegaNomeDoArquivoXpath(caminhoFonte,"PDF da cotação"))
		}
		
		if(leitorPdf.existeArquivoXpath(caminhoFonte,"ticket")){
		  deletaArquivoPdf(leitorPdf.pegaNomeDoArquivoXpath(caminhoFonte,"ticket"))
		}
	}
	
	/**
	 * @author Alz_sup54955
	 */
	public static void carregarTodosOsArquivos(){
		//for(int i = 1; i <= data.getRowNumbers(); i++) {
		//	List<String> registros = new ArrayList<>();
		//	lista( registros , i)
			carregaArquivosCotacoes(leitorPdf.pegaNomeDoArquivo("cotação 412083376 RESIDÊNCIA"))
			carregaArquivosFormularios(leitorPdf.pegaNomeDoArquivo("Protocolo 2025080517571240763 - RESIDÊNCIA"))
		//}
	}
	
	/**
	 * @author Alz_sup54955
	 * @param arquivo
	 * @return
	 */
	public static carregaArquivosFormularios(String arquivo){
		try{
			formularios.add(leitorPdf.pdfReaderNPagesList(arquivo));
		} catch (Exception e){}
	}
	
	
	/**
	 * @author Alz_sup54955
	 * @param arquivo
	 * @return
	 */
	public static carregaArquivosCotacoes(String arquivo){
		System.out.println("carregaArquivosCotacoes\n["+arquivo+"]")
		try{
			cotacoes.add(leitorPdf.pdfReaderNPagesList(arquivo));
		} catch (Exception e){}
	}
	
	public static String retornaNomeArquivo(){
		List<File> arquivosPdf = leitorPdf.identificaArquivo(rpaCommands.caminhoFonte,".pdf")
		String nome;
		for(int i=0;i<arquivosPdf.size();i++){
			nome = arquivosPdf[i].toString().replace("C:\\Users\\Alz_sup54955\\Downloads\\", "");
		}
		return nome;
	}
		
	/**
	 * @author be54955
	 * @return
	 */
	public static boolean entrada( List<String> registros, List<String> cotacao, String aba, String a ){
		System.out.println()
	//	boolean enviado = true;
	//	String msgAlert;
	//	String tela = true;
		try{
			WebUI.delay(10);
			MenuMatriz.producaoSinistro()
			MenuMatriz.subMenuNome("a","Produção")
			alteraJanejaGenerica(1, 5)
			System.out.println()
		    menuProducao()
		    cotacoes(registros)
		    dadosBasicos(registros)
		    applicationPageDadosApolFrota()
			tabelaDePrecos(registros)
		} catch (Exception e){}	
	}
	
	/**
	 * @author Alz_sup54955
	 * @param registros
	 * @return
	 */
	public static boolean menuProducao(List<String> registros){
		System.out.println()
		try{
			if(enviado){
			   WebUI.delay(5);
			   tela = recuperaValor( '//*[@id="cellAppPromptHeaderArea"]', 'innerText', 0)
				if(listaDeTelas(tela)){
				   //Pesquisar Cotações
					selecionaItemLista("Pesquisar Cotações",'//*[@id="divAppContent"]/table/tbody/tr[1]/td/table/tbody/tr[2]/td/table' , "div" )
					enviado = true;
				} else {
				  fecharJanelaAtual(1)
				  alteraJanejaGenerica(0, 0)
				  alerta = "Alerta: Falha Tela - Menu Produção - Não apresentada";
				  enviado = false;
				}
			}
			} catch (Exception e){
			 fecharJanelaAtual(1)
			 alteraJanejaGenerica(0, 0)
			 alerta = "Alerta: Falha ao carregar a tela - Menu Produção";
			 enviado = false;
			 status = "Processado";
		   }
	}
	
	/**
	 * @author Alz_sup54955
	 * @param registros
	 * @return
	 */
	public static boolean cotacoes(List<String> registros){
		System.out.println()
		try{
			if(enviado){
				WebUI.delay(5);
				alerta = recuperaValor('//*[@id="dataErrorSection"]/table/tbody/tr/td[2]', 'innerText', 0)
				System.out.println("Alerta ["+alerta+"]")
				if(!alertListBlocList(alerta)){
					
					tela = recuperaValor('//*[@id="cellAppPromptHeaderArea"]', 'innerText', 1)
					if(listaDeTelas(tela)){
					  //Núm. Cotação
					  preencheXpath('//*[@id="txtPresupuesto"]', registros[0], 0);
					  //Pesquisar Cotações
					  selecionaItemLista("Pesquisar",'//*[@id="sectionBSectionBar"]/table/tbody/tr/td/table' , "div" )
					  WebUI.delay(10);
					  //Pesquisar Cotações
					  selecionaItemLista("Alterar",'//*[@id="detalleSectionBar"]/table/tbody/tr/td/table' , "div" )
					 
					  enviado = true;
					} else {
					  fecharJanelaAtual(1)
					  alteraJanejaGenerica(0, 0)
					  alerta = "Alerta: Falha Tela - Menu Produção - Não apresentada";
					  enviado = false;
					}
				} else {
				  fecharJanelaAtual(1)
				  alteraJanejaGenerica(0, 0)
				  enviado = false;
				  
				  if(alerta.equals(" Campo necessário")){
					  String msg = alerta;
					  String msgAlert= recuperaValor('//*[@id="dataErrorSection"]/table/tbody/tr/td[1]/b', 'innerText', 0)
					  alerta = msg+": "+msgAlert
					  System.out.println("Alerta ["+alerta+"]")
				   }
				}
			}
			} catch (Exception e){
			 fecharJanelaAtual(1)
			 alteraJanejaGenerica(0, 0)
			 alerta = "Alerta: Falha ao carregar a tela - Menu Produção";
			 enviado = false;
			 status = "Processado";
		   }
	}
	
	/**
	 * @author Alz_sup54955
	 * @param cotacao
	 * @return
	 */
	public static boolean dadosBasicos(List<String> registros){
		System.out.println()
		try{
			if(enviado){
				WebUI.delay(5);
				alerta = recuperaValor('//*[@id="dataErrorSection"]/table/tbody/tr/td[2]', 'innerText', 0)
				System.out.println("Alerta ["+alerta+"]")
				if(!alertListBlocList(alerta)){
					System.out.println()
					tela = recuperaValor( '//*[@id="cellAppPromptHeaderArea"]', 'innerText', 0)
					 if(tela.contains("D. BÁSICOS")){ // TELA DADOS BASICOS
						if(registros[1].toString().equals("Renovação")){
						String xpath = '//*[@id="DatosGeneralesBean$fechaEfecto"]';	
						//Núm. Cotação
						limpaCampo(xpath,0);
						preencheXpath(xpath, ExtractDates.dataAtual(), 0);
						commandTAB(xpath);
						}
						 
					    //Avançar
					    clicarEmElementoDaTela('//*[@id="btnAceptar"]', 0);
						enviado = true;
					 } else {
					   fecharJanelaAtual(1)
					   alteraJanejaGenerica(0, 0)
					   alerta = "Alerta: Falha Tela - D. BÁSICOS  - Não apresentada";
					   enviado = false;
					   status = "Processado";
					}
				} else {
				  if(alerta.equals(" Campo necessário")){
					  String msg = alerta;
					  String msgAlert= recuperaValor('//*[@id="dataErrorSection"]/table/tbody/tr/td[1]/b', 'innerText', 0)
					  alerta = msg+": "+msgAlert
					  System.out.println("Alerta ["+alerta+"]")
				   }
				  fecharJanelaAtual(1)
				  alteraJanejaGenerica(0, 0)
				  enviado = false;
				  status = "Processado";
				}
			}
		} catch (Exception e){
		  fecharJanelaAtual(1)
		  alteraJanejaGenerica(0, 0)
		  alerta = "Alerta: Falha ao carregar a tela - D. BÁSICOS";
		  enviado = false;
		  status = "Processado";
	  }
	}
	
	/**
	 * @author Alz_sup54955
	 * @param registros
	 * @return
	 */
	public static boolean applicationPageDadosApolFrota(){
		System.out.println()
		try{
			if(enviado){
				WebUI.delay(5);
				alerta = recuperaValor('//*[@id="dataErrorSection"]/table/tbody/tr/td[2]', 'innerText', 0)
				System.out.println("Alerta ["+alerta+"]")
				if(!alertListBlocList(alerta)){
				  System.out.println()
				  tela = StringFormatter.pointStop(recuperaValor( '//*[@id="cellAppPromptHeaderArea"]', 'innerText', 0),"APPLICATION.PAGE.PDADOSAPOLFROTA");
				  System.out.println(tela)
				  if(listaDeTelas(tela)){
				   //Avançar
					selecionaItemLista("Avançar",'//*[@id="divAppContent"]/table/tbody/tr[1]/td/table/tbody/tr[2]/td/table' , "div" )
					enviado = true;
				  } else {
					fecharJanelaAtual(1)
					alteraJanejaGenerica(0, 0)
					alerta = "Alerta: Falha Tela - Application Page Dados Apol Frota - Não apresentada";
					enviado = false;
					status = "Processado";
				  }
				} else {
				  if(alerta.equals(" Campo necessário")){
					 String msg = alerta;
					 String msgAlert= recuperaValor('//*[@id="dataErrorSection"]/table/tbody/tr/td[1]/b', 'innerText', 0)
					 alerta = msg+": "+msgAlert
					 System.out.println("Alerta ["+alerta+"]")
				  }
				  fecharJanelaAtual(1)
				  alteraJanejaGenerica(0, 0)
				  enviado = false;
				  status = "Processado";
				}
			  }
			} catch (Exception e){
			  fecharJanelaAtual(1)
			  alteraJanejaGenerica(0, 0)
			  alerta = "Alerta: Falha ao carregar a tela - Application Page Dados Apol Frota";
			  enviado = false;
			  status = "Processado";
		   }
	}
	
	/**
	 * @author Alz_sup54955
	 * @param formulario
	 * @return
	 */
	public static tabelaDePrecos(List<String> registros){
		System.out.println()
		try{
	 
		if(enviado){
			WebUI.delay(5);
			alerta = recuperaValor('//*[@id="dataErrorSection"]/table/tbody/tr/td[2]', 'innerText', 0)
			if(!alertListBlocList(alerta)){
				tela = recuperaValor( '//*[@id="cellAppPromptHeaderArea"]', 'innerText', 0)
				if(tela.contains("TABELA DE PREÇOS")){
					String precoSis
					//A VISTA 
					clicarEmElementoDaTela('//*[@id="ParrillaBean$modalidades[0]rad"]', 0);
					WebUI.delay(5);
					for(int j = 0; j < 10; j++){
						System.out.println("["+j+"]" + recuperaValor('/html/body/div[1]/div[2]/table/tbody/tr[1]/td/form/div[1]/table/tbody/tr[2]/td/div/table['+j+']/tbody/tr/td[2]/label', 'innerText', 0))
						if(recuperaValor('/html/body/div[1]/div[2]/table/tbody/tr[1]/td/form/div[1]/table/tbody/tr[2]/td/div/table['+j+']/tbody/tr/td[2]/label', 'innerText', 0).equals(registros[3])){
							System.out.println("["+j+"]" + validarElemento('/html/body/div[1]/div[2]/table/tbody/tr[1]/td/form/div[1]/table/tbody/tr[2]/td/div/table['+j+']/tbody/tr/td[1]/input', 'checked', 0))
							if( validarElemento('/html/body/div[1]/div[2]/table/tbody/tr[1]/td/form/div[1]/table/tbody/tr[2]/td/div/table['+j+']/tbody/tr/td[1]/input', 'checked', 0).equals("true")){
								precoSis = recuperaValor('/html/body/div[1]/div[2]/table/tbody/tr[1]/td/form/div[1]/table/tbody/tr[2]/td/div/table['+j+']/tbody/tr/td[5]/table/tbody/tr/td[2]/table/tbody/tr[1]/td[1]/input', 'defaultValue', 0)
							}else{
							  clicarEmElementoDaTela('/html/body/div[1]/div[2]/table/tbody/tr[1]/td/form/div[1]/table/tbody/tr[2]/td/div/table['+j+']/tbody/tr/td[1]/input', 0);
							  WebUI.delay(10);
							  precoSis = recuperaValor('/html/body/div[1]/div[2]/table/tbody/tr[1]/td/form/div[1]/table/tbody/tr[2]/td/div/table['+j+']/tbody/tr/td[5]/table/tbody/tr/td[2]/table/tbody/tr[1]/td[1]/input', 'defaultValue', 0)
							}
							break;
						}
					}
					
					System.out.println("["+precoSis+"] ["+registros[2]+"]")
					calculoICGlobal(precoSis, registros[2]);
					xpath = '//*[@id="PrimaTotalParrillaBean$icglobal"]'
					limpaCampo(xpath, 0)
					preencheXpath(xpath, calculoICGlobal(precoSis, registros[2]) , 0);
					WebUI.delay(3);
					//Calcular
					clicarEmElementoDaTela('//*[@id="btnCalcular"]', 0);
					
					 WebUI.delay(10);
					//MENU
					selecionaItemLista("Menu", '//*[@id="tableOptMenu_"]', 'td');
					fecharJanelaAtual(1)
					alteraJanejaGenerica(0, 0)
					enviado = true;
				}
			} else {
			fecharJanelaAtual(1)
			alteraJanejaGenerica(0, 0)
			enviado = false;
			
			if(alerta.equals(" Campo necessário")){
				String msg = alerta;
				String msgAlert= recuperaValor('//*[@id="dataErrorSection"]/table/tbody/tr/td[1]/b', 'innerText', 0)
				alerta = msg+": "+msgAlert
				System.out.println("Alerta ["+alerta+"]")
			 }
			
			}
		} else {
		  System.out.println("Erro Tabela de preços ["+alerta+"] ["+enviado+"]")
		}
		} catch (Exception e){
		  fecharJanelaAtual(1)
		  alteraJanejaGenerica(0, 0)
		  enviado = false;
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	/**
	 * @author ALZ_SUP54955
	 * @return
	 */
	public static boolean  gestorOperacoesBaixaDeArquivos(){
		System.out.println();
		boolean b = true;
		try{
		//acessoAmbiente(abaGestorOperacoes,aGOS)
		System.out.println();
		// AGENT PAINEL
		clicarEmElementoDaTela('//*[@id="side-menu"]/li[2]', 0);
		WebUI.delay(5)
		int index = 0;
		selecionaListaDeElementos('//*[@id="layout-wrapper"]/div[2]/div[1]/div/div/div[1]/div[3]','h5')
		System.out.println(listOfElements.size());
		System.out.println();
		for(int k = 0; k < listOfElements.size(); k++){
			System.out.println("["+k+"] ["+listOfElements[k].getText() +"] ["+index+"]" )
			if( k == index){
				int linha = k+1;
				//String xpath = '//*[@id="chat-670adebe-ab6c-4bac-9e71-7a924522120f"][1]['+linha+']'
				String xpath ='//*[@id="layout-wrapper"]/div[2]/div[1]/div/div/div[1]/div[3]/div/div[1]/div/ul/div/li/div'
				System.out.println(xpath)
				try{
					clicarEmElementoDaTelaJavascrip(xpath , 0);
				 } catch (Exception e){ System.err.println(e)}
				 break;
			 }
		}
		
		try{
		if(!leitorPdf.existeArquivo("ticket")){
		//DOWNLOAD TICKET
		clicarEmElementoDaTela('//*[@id="engagementScroll"]/div[1]/div/div[2]/div[2]/div/div[1]/div[2]/div[1]/div', 2);
		clicarEmElementoDaTela('//*[@id="downloadButton"]', 2);
		}
		} catch (Exception e){
		  b = false;
		}
		
		try{
		if(!leitorPdf.existeArquivo("PDF da cotação")){
		//DOWNLOAD COTAÇÃO
		clicarEmElementoDaTela('//*[@id="layout-wrapper"]/div[2]/div[1]/div/div/div[3]/div/div[1]/div/div/div/div[2]/div[1]/div[1]', 2);
		WebUI.delay(5)
		selecionaListaDeElementos('//*[@id="layout-wrapper"]/div[2]/div[1]/div/div/div[3]/div/div[1]/div/div/div/div[2]/div[1]/div[2]','h6')
		System.out.println();
		for(int k = 0; k < listOfElements.size(); k++){
			 int linha = k+1;
			 System.out.println("["+k+"] ["+listOfElements[k].getText() +"] ["+index+"]" )
				 //String xpath = '//*[@id="chat-670adebe-ab6c-4bac-9e71-7a924522120f"][1]['+linha+']'
				 if( listOfElements[k].getText().contains("PDF da cotação (1).pdf")){
				 try{
					 clicarEmElementoDaTela('//*[@id="layout-wrapper"]/div[2]/div[1]/div/div/div[3]/div/div[1]/div/div/div/div[2]/div[1]/div[2]/div/div['+linha+']/div[3]', 2);
				  } catch (Exception e){ System.err.println(e)}
				  break;
				 }
		}
		}
		} catch (Exception e){}
		
		WebUI.delay(10)
		System.out.println();
		if(validaDownloadArquivos("PDF da cotação", "ticket")){
		
		try{
		//SAIR
		//clicarEmElementoDaTela('//*[@id="page-header-user-dropdown"]/div/div[1]', 2);
		//clicarEmElementoDaTela('//*[@id="page-topbar"]/div/div[2]/div/div/div/button', 2);
		} catch (Exception e){
		  b = false;
		}
		
		try{
		//SAIR
		alteraJanejaGenerica(0, 0)
		//clicarEmElementoDaTela('/html/body/div[4]/div/div[1]/div/div/div[2]/button[2]', 2);
		//fecharJanelaAtual(0)
		} catch (Exception e){
		  b = false;
		}
		
		} else {
		String msg = "Devolução - não foi possível fazer o download do "+nomeArquivo();
		enviado = true;
		fecharTiketGestorOperacoesComErro(msg)
		deletarTodosOsArquivos()
		b = false;
		}
		} catch (Exception e){
		 b = false;
		}
	 return b;
	}
	
	
	
	
	
	
	
	
	
	
	
	/**
	 * @author ALZ_SUP54955
	 * @return
	 */
	public static boolean fecharTiketGestorOperacoes(){
		boolean b = true;
		if(enviado){
		try{
		acessoAmbiente(abaGestorOperacoes,aGOS)
		System.out.println();
		// AGENT PAINEL
		clicarEmElementoDaTela('//*[@id="side-menu"]/li[2]', 0);
		WebUI.delay(5)
		
		int index = 0;
		selecionaListaDeElementos('//*[@id="layout-wrapper"]/div[2]/div[1]/div/div/div[1]/div[3]','h5')
		System.out.println();
		for(int k = 0; k < listOfElements.size(); k++){
			System.out.println("["+k+"] ["+listOfElements[k].getText() +"] ["+index+"]" )
			if( k == index){
				int linha = k+1;
				//String xpath = '//*[@id="chat-670adebe-ab6c-4bac-9e71-7a924522120f"][1]['+linha+']'
				
				String xpath ='//*[@id="layout-wrapper"]/div[2]/div[1]/div/div/div[1]/div[3]/div/div[1]/div/ul/div/li/div'
				
				System.out.println(xpath)
				try{
					clicarEmElementoDaTelaJavascrip(xpath , 0);
				 } catch (Exception e){ System.err.println(e)}
				 break;
			 }
		}
		WebUI.delay(5)
		try{
			//MENU
			clicarEmElementoDaTela('//*[@id="engagementScroll"]/div[1]/div/div[1]/div[4]/li/div', 2);
		} catch (Exception e){}
		WebUI.delay(5)
		try{
			//Tabulation
			 selecionaItemLista('Tabulation', '//*[@id="layout-wrapper"]/div[2]/div[1]/div/div/div[2]', 'label');
		} catch (Exception e){}
		
		xpath = '/html/body/div[4]/div/div[1]/div/div'
		try{
			//Solicitsç~so finalizada
			selecionaItemLista('Choose...', xpath, 'div');
			selecionaItemLista('Solicitação Finalizada', xpath, 'div');
		} catch (Exception e){}
		
		try{
			//Emissão manual – outros
			selecionaItemLista('Choose...', xpath, 'div');
			selecionaItemLista('Emissão manual – outros', xpath, 'div');
		} catch (Exception e){}
		
		try{
			// Public Note
		xpath = '/*/body/div[4]/div/div[1]/div/div/form/div[3]/div[2]/div[1]/textarea'
		//cotTicket = '133503785';
		String txt = "Prezado Corretor.\n\n"+
					 "Proposta gerada em sistema através do número "+cotTicket+" com\n"+
					 "PDF do pedido em Ficha de Gestão.\n\n"+
					 "Allianz Seguros"+
					 "Gestão Operacional"
					 preencheXpath(xpath, txt, 0);
		} catch (Exception e){}
		
		try{
			// Confirm Tabulation
			xpath = '/html/body/div[4]/div/div[1]/div/div'
			selecionaItemLista('Confirm Tabulation', xpath, 'button');
		} catch (Exception e){}
		
		try{
		//SAIR
			enviado = false;
		//MENU
		//clicarEmElementoDaTela('//*[@id="page-header-user-dropdown"]/div/div[1]', 2);
		//Logout
		//selecionaItemLista('Logout', '//*[@id="page-topbar"]/div/div[2]/div/div/div', 'button');
		//fecharJanelaAtual(0)
		} catch (Exception e){
		  b = false;
		  enviado = true
		}
		
		} catch (Exception e){
		 b = false;
		 enviado = true
		}
	 return b;
	}
	
	}
	
	public static fecharTiketGestorOperacoesComErro(String msg){
		System.out.println(msg+" "+enviado)
		System.out.println();
		
		if(!enviado){
		  acessoAmbiente(abaGestorOperacoes,aGOS)
		  WebUI.delay(15)
		  // AGENT PAINEL
		  clicarEmElementoDaTela('//*[@id="side-menu"]/li[2]', 0);
		  WebUI.delay(10)
		  int index = 0;
		  selecionaListaDeElementos('//*[@id="layout-wrapper"]/div[2]/div[1]/div/div/div[1]/div[3]','h5')
		  System.out.println(listOfElements.size());
		  System.out.println();
		  for(int k = 0; k < listOfElements.size(); k++){
			  System.out.println("["+k+"] ["+listOfElements[k].getText() +"] ["+index+"]" )
			  if( k == index){
				  int linha = k+1;
				  //String xpath = '//*[@id="chat-670adebe-ab6c-4bac-9e71-7a924522120f"][1]['+linha+']'
				  String xpath ='//*[@id="layout-wrapper"]/div[2]/div[1]/div/div/div[1]/div[3]/div/div[1]/div/ul/div/li/div'
				  System.out.println(xpath)
				  try{
					  clicarEmElementoDaTelaJavascrip(xpath , 0);
				   } catch (Exception e){ System.err.println(e)}
				   break;
			   }
		  }
		}
		WebUI.delay(5)
		try{
			//MENU
			clicarEmElementoDaTela('//*[@id="engagementScroll"]/div[1]/div/div[1]/div[4]/li/div', 2);
		} catch (Exception e){}
		WebUI.delay(5)
		
		try{
			//Inserir comentário
			 selecionaItemLista('Inserir comentário', '//*[@id="layout-wrapper"]/div[2]/div[1]/div/div/div[2]', 'label');
		} catch (Exception e){}
		WebUI.delay(5)
		try{
		 // Public Note
		 xpath = '//*[@id="commentary"]'
		 preencheXpath(xpath, msg, 0);
		} catch (Exception e){}
		WebUI.delay(12)
		try{
			// Add Comment
			xpath = '/html/body'
			selecionaItemLista('Add Comment', xpath, 'span');
		} catch (Exception e){}
		
		WebUI.delay(2)
		
		try{
			//MENU
			clicarEmElementoDaTela('//*[@id="engagementScroll"]/div[1]/div/div[1]/div[4]/li/div', 2);
		} catch (Exception e){}
		
		WebUI.delay(2)
		
		try{
			//Transfer chat
			 selecionaItemLista('Transfer chat', '//*[@id="layout-wrapper"]/div[2]/div[1]/div/div/div[2]', 'label');
		} catch (Exception e){}
		
		WebUI.delay(2)
		
		try{
			//ALLIANZ_ENTRADA_MANUAL_AUTO
			 selecionaItemLista('ALLIANZ_ENTRADA_MANUAL_AUTO', '/*/body/div[4]/div/div[1]/div/div/form/div[2]/div[2]/div/div/div/div/div/div[2]', 'div');
		} catch (Exception e){}
		
		try{
			// Transfer
			xpath = '/html/body/div[4]/div/div[1]/div/div'
			selecionaItemLista('Transfer', xpath, 'button');
		} catch (Exception e){}
		
		enviado = false
		
	}
	
	

}
