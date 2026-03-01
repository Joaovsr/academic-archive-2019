package papr1.exercicio1;

import java.text.ParseException;

public class TestarMes {
	
  public static void main(String[] args) throws ParseException {
	testarMes();
  }

  public static void testarMes() throws ParseException {
	Mes janeiro, dezembro, fevereiro = null;
	janeiro = new Mes("janeiro", 31, 1);
    fevereiro = new Mes ();
	dezembro = new Mes("dezembro", 31, 12);
		
	System.out.printf("\n%s", janeiro.toString());
	System.out.println("\n" + fevereiro);
	System.out.println("\n" + dezembro);
		
	fevereiro.setNome("Fevereiro");
	fevereiro.setQuantidadeDias(28);
	fevereiro.setNumero(2);
	System.out.printf("Mes: %s, tem: %d dias e o número %d o representa.", fevereiro.getNome(), fevereiro.getQuantidadeDias(), fevereiro.getNumero());
  
	System.out.printf("\n"+ Mes.calcData()+"\n");
	System.out.println(Mes.calcData(22));
	System.out.println(Mes.calcData(22,10));
	System.out.println(Mes.calcData(22,10,2020));
  }
}