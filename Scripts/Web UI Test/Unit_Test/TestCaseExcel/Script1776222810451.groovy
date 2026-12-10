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

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.*;
import java.io.File;
import java.io.FileInputStream;

int j = 2;
String path = "C:\\Users\\Public\\RPA_ALLIANZ\\Data Files\\AutoFrota\\CotacaoRenovacaoInterna.xlsx"
//String path = "\\Ntxnas1.intrallianz.es\\brasil\\DIRETORIAS\\DIR EXE OPERACOES\\DIR TI\\SUPERINT DESENV PRODUTOS\\RPA\\Denilson\\EXECUÇÃO\\CotacaoRenovacaoInterna.xlsx"
String aba="Sinistros";

//auxiliares.WriteExcelFactory.updateSheetLine("", j, path,"Proposta teste 3", 1, aba);
//auxiliares.WriteExcelFactory.updateSheetLine("", j, path, "Item teste 3", 2, aba);
//auxiliares.WriteExcelFactory.updateSheetLine("", j, path, "Sinistro teste 3", 3, aba);

//updateSheetLine("", j, path,"Proposta teste", 1, aba);
//updateSheetLine("", j, path, "Item teste", 2, aba);
//updateSheetLine("", j, path, "Sinistro teste", 3, aba);


//updateSheetLine("", j,  path, "TESTEEEEEE", 1, aba)

System.out.println("Linhas preenchidas ["+ retornaIndexLinhaVazia(path,1)+"]")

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
		if (cell != null && cell.getCellType() != CellType.BLANK) {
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






public static void updateSheetLine(String s, int linhaFile, String path, String valor, int cell, String abaFile){

try{
	int cellFile = cell - 1;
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
	 Row linha = aba.getRow(linhaFile);
	 if (linha == null) {
		linha = aba.createRow(linhaFile);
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
	 System.out.println("Célula atualizada com sucesso no arquivo existente!");
		
   } catch (Exception e){}		
	
}

