import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

try {
	/**
	 * IBLBDM-78321
	 * RPA - Entrada Manual Residencia Fase 6
	 * Desenvolvimento: 22/06/2026
	 *
	 */
	residencia.EntradaManualResidenciaFuncionalidades.fluxoEntradaManualResidencia("EntradaManualResidencia","ForceTicket","PRD");
	WebUI.closeBrowser();
 }
   catch (Exception e) {
   System.err.println("Falha ao executar fluxo de Entrada Manual Residencia"+ e);
   residencia.EntradaManualResidenciaFuncionalidades.enviarEmailError("Error", 'EntradaManualResidencia' );
   WebUI.closeBrowser();
}