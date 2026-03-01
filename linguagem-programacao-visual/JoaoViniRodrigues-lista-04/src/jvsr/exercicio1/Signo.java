package jvsr.exercicio1;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public class Signo {
	final String[][] MATRIZ_SIGNOS = { { "1","20","Capricórnio" },
				{ "2","19","Aquário" },
				{ "3","20","Peixes" },
				{ "4","20","Áries" },
				{ "5","20","Touro" },
				{ "6","20","Gêmeos" },
				{ "7","21","Câncer" },
				{ "8","22","Leão" },
				{ "9","22","Virgem" },
				{ "10","22","Libra" },
				{ "11","21","Escorpião" },
				{ "12","21","Sagitário" } };
				//Mês  Dia   Signo
	public Signo() {}
	
	public String obterSigno(String data) {
		return buscarSigno(data);
	}
	
	public String obterSigno(int dia,int mes, int ano) {
		return buscarSigno( String.format("%02d/%02d/%04d", dia,mes,ano) );
	}
	
	private String buscarSigno(String data) {
		
		if(!isDateValid(data))
			return null;
		
		int dia = Integer.parseInt( data.substring(0,2) );
		int mes = Integer.parseInt( data.substring(4,5) );
		
		for(int i = 0; i< MATRIZ_SIGNOS.length; i++) { //Passa por cada ver linha da matriz
			if (Integer.parseInt(MATRIZ_SIGNOS[i][0]) == mes) 
				if (Integer.parseInt(MATRIZ_SIGNOS[i][1]) >=  dia) 
					return MATRIZ_SIGNOS[i][2]; 
				else 
					return MATRIZ_SIGNOS[i+1][2];  // Retorna a coluna 2 da próxima linha pois o dia é maior que coluna 1 
		}
		return null;
	}
	
	public static boolean isDateValid(String strDate) {
	    String dateFormat = "dd/MM/uuuu";

	    DateTimeFormatter dateTimeFormatter = DateTimeFormatter
	    .ofPattern(dateFormat)
	    .withResolverStyle(ResolverStyle.STRICT);
	    try {
	        LocalDate.parse(strDate, dateTimeFormatter);
	        return true;
	    } catch (DateTimeParseException e) {
	       return false;
	    } 
	}
	
	public String[][] obterTabelaSignos() {
		String tabela[][] = new String[MATRIZ_SIGNOS.length][2];
		
		for (int i=0; i < MATRIZ_SIGNOS.length; i++) {

			int aux = i-1;
			if(i == 0 ) aux = 11;
			else if(i == 11) aux = 0;
			
			int diaA = Integer.parseInt( MATRIZ_SIGNOS[i][1] );
			int diaB = Integer.parseInt( MATRIZ_SIGNOS[aux][1] );
			int mesA = Integer.parseInt( MATRIZ_SIGNOS[i][0]);
			int mesB = Integer.parseInt( MATRIZ_SIGNOS[aux][0]);

			tabela[i][0] = String.format("%02d/%02d a %02d/%02d", diaB, mesB, diaA, mesA );
			tabela[i][1] = MATRIZ_SIGNOS[i][2];
		}
		
		return tabela;
	}
}