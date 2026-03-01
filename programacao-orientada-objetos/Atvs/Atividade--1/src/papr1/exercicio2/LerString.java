package papr1.exercicio2;

import javax.swing.JOptionPane;

public class LerString {

  public static String lerString(
	String mensagem, 
	String titulo, 
	String msgErro, 
	boolean vazia
  ){
	String input = JOptionPane.showInputDialog(titulo,mensagem);
	
	//SE O USUARIO CANCELAR
	if (input == null) {
	  return null;
	}
	
	//VERIFICANDO VAZIA
	if (!vazia && input.isEmpty()) {
	  JOptionPane.showMessageDialog(null, msgErro);
	  return null;
	}
	
	return input;
  }
}