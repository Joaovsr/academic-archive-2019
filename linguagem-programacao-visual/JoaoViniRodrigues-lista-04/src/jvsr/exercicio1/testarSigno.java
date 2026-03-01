package jvsr.exercicio1;

public class testarSigno {
	public static void main(String[] args) {
		Signo signo = new Signo();
		
		System.out.println(signo.obterSigno("29/02/2016"));
		System.out.println(signo.obterSigno(25,11,1999));
		System.out.println(signo.obterSigno("22/08/1999"));
		
		String tabela[][] = signo.obterTabelaSignos();
		System.out.println( "-------------------------------");
		System.out.println( String.format("PERIODO %7s| SIGNO", ""));
		System.out.println( "-------------------------------");
		for(int i=0; i<tabela.length; i++) {
			System.out.println( String.format("%s  | %s", tabela[i][0],tabela[i][1]) );
			System.out.println( "-------------------------------");

		}
	}
}
