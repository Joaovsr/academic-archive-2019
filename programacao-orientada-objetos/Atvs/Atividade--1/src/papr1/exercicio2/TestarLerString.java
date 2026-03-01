package papr1.exercicio2;

public class TestarLerString {
  public static void main(String[] args) {
    testarLerString();
  }

  public static void testarLerString() {
	String test = "";
	
	while(!test.equals("fim")) {
	  test = LerString.lerString(
	    "Digite fim para sair", 
	    "Insira uma string", 
	    "Forneça uma string válida", 
	    true
	  );
	  System.out.println(test);
	  
	  if (test == null) 
	    test = ""; 
	}
  }
}