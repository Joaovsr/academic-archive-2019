package ti.poo.calculardias;

import static java.util.Calendar.DAY_OF_MONTH;
import static java.util.Calendar.MONTH;
import static java.util.Calendar.YEAR;

import java.util.Calendar;

public class Data {
	
	/**
	 * Obtém a data do sistema operacional no formato DD/MM/AAAA.
	 */
	public static String hoje() {
		return String.format("%02d/%02d/%4d", dia(), mes(), ano());
	}
	
	/**
	 * Obtém o dia do mês a partir da data do sistema operacional.
	 */
	public static byte dia() {
		return (byte) tempo().get(DAY_OF_MONTH);
	}
	
	
	/**
	 * Obtém o mês a partir da data do sistema operacional.
	 */
	public static byte mes() {
		return (byte) (tempo().get(MONTH) + 1);
	}
	
	/**
	 * Obtém o ano a partir da data do sistema operacional.
	 */
	public static short ano() {
		return (short) (tempo().get(YEAR));
	}

	/**
	 * Obtém um objeto Calendar representando a data e a hora do sistema operacional.
	 */
	private static Calendar tempo() {
		return Calendar.getInstance();
	}
} // class Data