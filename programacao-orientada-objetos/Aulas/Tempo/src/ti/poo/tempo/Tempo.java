package ti.poo.tempo;

import static java.util.Calendar.DAY_OF_MONTH;
import static java.util.Calendar.HOUR_OF_DAY;
import static java.util.Calendar.MINUTE;
import static java.util.Calendar.MONTH;
import static java.util.Calendar.SECOND;
import static java.util.Calendar.YEAR;

import java.util.Calendar;

/**
 * Possui métodos para se obter os componentes do tempo, como hora e data. 
 *  
 * @author Prof. Márlon Oliveira da Silva
 *
 */
public class Tempo {
	
	/**
	 * Obtém a hora do sistema operacional no formato hh:mm:ss.
	 */
	public static String hora() {
		Calendar calendar = tempo();
		return String.format("%2d:%2d:%2d", calendar.get(HOUR_OF_DAY), calendar.get(MINUTE), calendar.get(SECOND));
	}

	/**
	 * Obtém a data do sistema operacional no formato DD/MM/AAAA.
	 */
	public static String data() {
		Calendar calendar = tempo();
		return String.format("%2d/%2d/%d", calendar.get(DAY_OF_MONTH), calendar.get(MONTH) + 1, calendar.get(YEAR));
	}

	/**
	 * Obtém o dia do mês a partir da data do sistema operacional.
	 */
	public static int dia() {
		return tempo().get(DAY_OF_MONTH);
	}
	
	/**
	 * Obtém o mês a partir da data do sistema operacional.
	 */
	public static int mes() {
		return tempo().get(MONTH) + 1;
	}
	
	/**
	 * Obtém o ano a partir da data do sistema operacional.
	 */
	public static int ano () {
		return tempo().get(YEAR);
	}

	/**
	 * Obtém um objeto Calendar representando a data e a horado sistema operacional.
	 */
	public static Calendar tempo() {
		return Calendar.getInstance();
	}
} // class Tempo
