package papr1.exercicio1;

import java.util.Calendar;

public class Mes {
  private String nome;
  private int quantidadeDias;
  private int numeroMes;

  private static int quantidadeDeMeses;
  	
  public Mes() { 
	nome = String.format("Mês %d", ++quantidadeDeMeses);
	numeroMes = quantidadeDeMeses;
  }

  public Mes(String nome, int quantidadeDias, int numeroDias) {
	this();
	setNome(nome);
	setQuantidadeDias(quantidadeDias);
	setNumero(numeroDias);
  }

  public String getNome() {
	return nome;
  }
  public void setNome(String nome) {
	this.nome = (nome.length() <= 15) ? nome : nome.substring(0, 15);
  }

  public int getQuantidadeDias() {
	return quantidadeDias;
  }
  public void setQuantidadeDias(int quantidadeDias) {
	this.quantidadeDias = (quantidadeDias > 0 && quantidadeDias <=31) ? quantidadeDias : 30;
  }
  
  public int getNumero() {
	return numeroMes;
  }
  public void setNumero(int numeroMes) {
	this.numeroMes = (numeroMes > 0 && numeroMes <=12)? numeroMes : 1;
  }

  @Override
  public String toString() {
	return String.format("Mes: %s, tem: %d dias e o número %d o representa.", nome, quantidadeDias, numeroMes);
  } 

  
  public static long calcData() { 
	//Quando nenhum argumento for especificado calcula o número de dias
	//desde 1o de janeiro até a data atual obtida do sistema operacional.
	return calcData(1, 1, getActualYear());
  }
  
  public static long calcData(int dia) {
	//Quarto metodo sobrecarregado
	return calcData(dia, getActualMonth()+1, getActualYear());
  }
  
  public static long calcData(int dia, int mes) {
	//Quando o ano não for
	//especificado considerar o ano atual obtido da data do sistema operacional
	return calcData(dia, mes, getActualYear());
  }
  
  public static long calcData(int dia, int mes, int ano) {
	/*especificada como argumento (p. ex., 18/03, 18/março ou 18/03/2020)
	e a data atual obtida do sistema operacional.*/
	Calendar now =  Calendar.getInstance();
	Calendar date = Calendar.getInstance();
	date.set(ano, mes-1, dia);
	
	return (now.getTimeInMillis() - date.getTimeInMillis())/1000/60/60/24;
  }	
  
  private static int getActualYear() {
    Calendar now = Calendar.getInstance(); 
    return now.get(Calendar.YEAR);
  }
  
  private static int getActualMonth() {
	Calendar now = Calendar.getInstance(); 
	return now.get(Calendar.MONTH);
  }
}//Class Mes