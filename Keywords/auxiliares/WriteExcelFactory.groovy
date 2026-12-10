package auxiliares;

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint;
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase;
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData;
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject;

import bean.CasoDeTeste;

import bean.MassaDados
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
import java.text.SimpleDateFormat
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;

 
import org.apache.poi.ss.usermodel.Sheet;
 
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.*;
import java.io.File;
import java.io.FileInputStream;



public class WriteExcelFactory extends FileInput{


	/**
	 * @author T_DCDias
	 * @param caminho_arquivo_xlsx
	 * @return
	 * Retorna qualquer tipo de lista
	 */
	public static List<MassaDados> readExcelFileToObjectMassaDados(String caminho_arquivo_xlsx, String aba, int lineCheck){

		List<MassaDados> listCasoDeTeste = new ArrayList<MassaDados>();
		String filePath = caminho_arquivo_xlsx;

		try{
			FileInputStream file = new FileInputStream(new File(filePath));
			XSSFWorkbook workbook = new XSSFWorkbook(file);
			XSSFSheet sheet = workbook.getSheet(aba);
			Iterator<?> rowIterator = sheet.rowIterator();
			while (rowIterator.hasNext()) {
				Row row = (Row) rowIterator.next();
				// Descartando a primeira linha com o header
				if (row.getRowNum() == 0) {
					continue;
				}
				if (row.getCell(lineCheck).getStringCellValue().contentEquals(RegrasLeitura.regrasLeituraExcel(row.getCell(lineCheck).getStringCellValue()))){
					continue;
				}
				if (row.getCell(lineCheck).getStringCellValue().contentEquals(RegrasLeitura.regrasLeituraExcelStop(row.getCell(lineCheck).getStringCellValue()))){
					//if(XLSXSelection.verificaStop(row, lineCheck, )){
					break;
				}


				Iterator<?> cellIterator = row.cellIterator();
				MassaDados massa = new MassaDados()

				while (cellIterator.hasNext()) {
					Cell cell = (Cell) cellIterator.next();
					cell.setCellType(cell.CELL_TYPE_STRING);
					massa = XLSXSelection.switchCellRules(cell,massa,aba);
				}
				listCasoDeTeste.add(massa);
			}
			file.close();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		return listCasoDeTeste;
	}

	/**
	 * @author T_DCDias
	 * @param caminho_arquivo_xlsx
	 * @param ct
	 * @throws IOException
	 * Salvar evidência no arquivo xlsx
	 * 
	 * O Index deste método começa em 0 
	 */
	public static void updateSheetLine(String apolice, int rowNum, String caminho_arquivo_xlsx, String msg, int numCell, String aba) throws IOException{
		println("\nUpdate Cell Apolice - ["+apolice+"]  - Status - ["+msg+"] - Linha - ["+rowNum+"] Cell ["+numCell+"] ABA ["+aba+"]");
		Iterator<?> rowItr = null;
		XSSFSGetrow xssfsgetrow = null;
		try {
			XSSFWorkbook workbook = new XSSFWorkbook(fileInput(caminho_arquivo_xlsx));
			XSSFSheet sheet = workbook.getSheet(aba);
			rowItr = sheet.rowIterator();
			xssfsgetrow = new XSSFSGetrow();
			xssfsgetrow.setrowLine(rowItr,msg,numCell,rowNum);
			FileOutputStream outFile = new FileOutputStream(new File(caminho_arquivo_xlsx));
			workbook.write(outFile);
			workbook.finalize();
			outFile.close();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
	}


	/**
	 * @author T_DCDias
	 * @param caminho_arquivo_xlsx
	 * @param ct
	 * @throws IOException
	 * Salvar evidência no arquivo xlsx
	 * 
	 * O Index deste método começa em 1 
	 * 
	 */
	public static void updateSheetLineWorkbook(String s, int linhaFile, String path, String valor, int cell, String abaFile) throws IOException{
		println("\nUpdate Cell Apolice - ["+s+"]  - Valor - ["+valor+"] - Linha - ["+linhaFile+"] Cell ["+cell+"] ABA ["+abaFile+"]");
		try{
	       int cellFile = cell - 1;
		   int linhaAtual = linhaFile+1;
           // 1. Carregar o arquivo existente usando FileInputStream
           FileInputStream fileIn = new FileInputStream(path);
	       Workbook workbook = new XSSFWorkbook(fileIn) 
	       // 2. Acessar a aba pelo nome (ou use workbook.getSheetAt(0) para a primeira aba)
	       Sheet aba = workbook.getSheet(abaFile);
	       if (aba == null) {
		       System.out.println("A aba especificada não foi encontrada!");
		   return;
	       }
	       // Obter a linha existente. Se não existir, cria uma nova.
	       Row linha = aba.getRow(linhaAtual);
	       if (linha == null) {
		       linha = aba.createRow(linhaAtual);
	       }
	       // Obter a célula existente. Se não existir, cria uma nova.
	       Cell celula = linha.getCell(cellFile);
	       if (celula == null) {
		       celula = linha.createCell(cellFile);
	       }
	       // 4. Preencher ou atualizar o valor da célula
	       celula.setCellValue(valor);
	       // 5. Salvar as alterações de volta no arquivo físico usando FileOutputStream
	       FileOutputStream fileOut = new FileOutputStream(path) 
	       workbook.write(fileOut);
	    } catch (Exception e){
          System.out.println("Erro:\n"+e.getStackTrace());
        }	
	}

	/**
	 * @author T_DCDias
	 * @param caminho_arquivo_xlsx
	 * @return
	 * Retorna qualquer tipo de lista
	 */
	public static List<MassaDados> readExcelAllFileToObjectMassaDados(String caminho_arquivo_xlsx, String aba, int lineCheck){

		List<MassaDados> listCasoDeTeste = new ArrayList<MassaDados>();
		String filePath = caminho_arquivo_xlsx;

		try{
			FileInputStream file = new FileInputStream(new File(filePath));
			XSSFWorkbook workbook = new XSSFWorkbook(file);
			XSSFSheet sheet = workbook.getSheet(aba);
			Iterator<?> rowIterator = sheet.rowIterator();
			while (rowIterator.hasNext()) {
				Row row = (Row) rowIterator.next();
				// Descartando a primeira linha com o header
				if (row.getRowNum() == 0) {
					continue;
				}
				//	if (row.getCell(lineCheck).getStringCellValue().contentEquals(RegrasLeitura.regrasLeituraExcel(row.getCell(lineCheck).getStringCellValue()))){
				//		continue;
				//	}
				//	if (row.getCell(lineCheck).getStringCellValue().contentEquals(RegrasLeitura.regrasLeituraExcelStop(row.getCell(lineCheck).getStringCellValue()))){
				//if(XLSXSelection.verificaStop(row, lineCheck, )){
				//		break;
				//	}


				Iterator<?> cellIterator = row.cellIterator();
				MassaDados massa = new MassaDados()

				while (cellIterator.hasNext()) {
					Cell cell = (Cell) cellIterator.next();
					cell.setCellType(cell.CELL_TYPE_STRING);
					massa = XLSXSelection.switchCellRules(cell,massa,aba);
				}
				listCasoDeTeste.add(massa);
				
			}
			
			file.close();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
	
		
		return listCasoDeTeste;
	}

	/**
	 * @author ALZ_SUP54955
	 * @param caminho_arquivo_xlsx
	 * @return
	 */
	public static Map<String, Integer> readExcelAllFileOfColunm(String caminho_arquivo_xlsx){
		Map<String, Integer> cellNames;
		try{
			cellNames = new HashMap<String, Integer>();
		    FileInputStream file = new FileInputStream(new File(caminho_arquivo_xlsx));
			XSSFWorkbook workbook = new XSSFWorkbook(file);
			XSSFSheet sheet = workbook.getSheetAt(0);
			Iterator<?> rowIterator = sheet.rowIterator();
			System.out.println("\nOpen read Excel All File Of Colunm...\n");
			while (rowIterator.hasNext()) {
				Row row = (Row) rowIterator.next();
				Iterator<?> cellIterator = row.cellIterator();
					while (cellIterator.hasNext()) {
					if (row.getRowNum() == 0) {
					    Cell cell = (Cell) cellIterator.next();
						if(cell.getStringCellValue().length()>0){
					       cell.setCellType(cell.CELL_TYPE_STRING);
					       cell.getStringCellValue();
					       System.out.println("\n ["+cell.getColumnIndex()+"] ["+cell.getStringCellValue().trim()+"]");
						   cellNames.put(cell.getStringCellValue().toString().trim(), cell.getColumnIndex() );
						}
					}
					if (row.getRowNum() > 0) {
						break;
					}
				}
			}
			file.close();
			System.out.println("\nClosed read Excel All File Of Colunm...\n");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
	 return cellNames;
	}
	
	
	/**
	 * @author ALZ_SUP54955
	 */
	public static int retornaIndexLinhaVazia(String caminhoExcel, int aba){
	   int linha;
	   try{
			FileInputStream fis = new FileInputStream(new File(caminhoExcel));
			Workbook workbook = WorkbookFactory.create(fis)
			// Pega a primeira aba/planilha do arquivo
			Sheet sheet = workbook.getSheetAt(aba);
			// Descobre o número da última linha preenchida na planilha
			int ultimaLinha = sheet.getLastRowNum();
			for (int i = 0; i <= ultimaLinha; i++) {
			   Row row = sheet.getRow(i);
			   if (isLinhaVazia(row)) {
				   // +1 serve apenas para exibir o número real da linha como aparece no Excel (humanizado)
				   linha = i + 1;
				   System.out.println("Linha " + linha + ": [VAZIA]");
			   } else {
				   linha = i + 1;
				   System.out.println("Linha " + linha + ": [CONTÉM DADOS]");
			   }
			linha = linha -1;
			}
		} catch (Exception e){}
		 return linha;
	}
	
	
	/**
	 * Método auxiliar robusto para verificar se uma linha está vazia.
	 */
	private static boolean isLinhaVazia(Row row) {
		// Caso 1: A linha é nula (nunca foi tocada/editada no Excel)
		if (row == null) {
			return true;
		}
		// Caso 2: A linha existe, então varremos todas as células dela
		for (int c = row.getFirstCellNum(); c < row.getLastCellNum(); c++) {
			Cell cell = row.getCell(c);
			// Se encontrar qualquer célula que NÃO esteja em branco, a linha NÃO está vazia
			if (cell != null && cell.getCellType() != CellType.BLANK  ) {
				// Validação extra caso a célula tenha apenas espaços em branco dentro do texto
				if (cell.getCellType() == CellType.STRING && cell.getStringCellValue().trim().isEmpty()) {
					continue; // Se for string vazia "", ignora e continua checando as próximas
				}
				return false; // Linha contém dados reais
			}
		}
		// Caso todas as células analisadas sejam nulas ou do tipo BLANK
		return true;
	}
	
	

}
