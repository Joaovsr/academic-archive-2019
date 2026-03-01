package lpv.jvsr.planejamentofinanceiro.helpers;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public class Helpers {
	public static final String mesesString[] = new String[] {"Janeiro", "Fevereiro", "Março", "Abril", "Maio", "Junho", "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"};
	public static final String tiposReceitaString[] = new String[] {"Salario","Aluguel","Bolda de Estudos","Bolsa de Pesquisa","Bonificação","Comissão","Investimentos"};
	public static String formatarData(String data) {
	    String dateFormat = "dd/MM";

	    DateTimeFormatter dateTimeFormatter = DateTimeFormatter
	    .ofPattern(dateFormat)
	    .withResolverStyle(ResolverStyle.STRICT);
	    
	    try {
	    	return LocalDate.parse(data, dateTimeFormatter).toString();
	    } catch (DateTimeParseException e) {
	    	return null;
	    } 
	}
}
