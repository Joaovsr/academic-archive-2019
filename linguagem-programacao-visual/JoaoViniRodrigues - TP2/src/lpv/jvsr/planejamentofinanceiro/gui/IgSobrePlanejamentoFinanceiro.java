package lpv.jvsr.planejamentofinanceiro.gui;

import java.awt.Component;
import java.awt.Font;

import javax.swing.JDialog;
import javax.swing.JLabel;

public class IgSobrePlanejamentoFinanceiro extends JDialog {
	public IgSobrePlanejamentoFinanceiro(Component parentComponent) {
		getContentPane().setLayout(null);
		
		JLabel sobre = new JLabel("Sobre:\r\n");
		sobre.setBounds(10, 11, 156, 28);
		sobre.setFont(new Font("Tahoma", Font.BOLD, 17));
		getContentPane().add(sobre);
		
		JLabel versao = new JLabel("Planejamento Financeiro 1.0");
		versao.setFont(new Font("Tahoma", Font.PLAIN, 12));
		versao.setBounds(10, 60, 180, 35);
		getContentPane().add(versao);
		
		JLabel direitosReservados = new JLabel("Todos os Direitos Reservados.");
		direitosReservados.setFont(new Font("Tahoma", Font.PLAIN, 13));
		direitosReservados.setBounds(10, 130, 200, 21);
		getContentPane().add(direitosReservados);
		
		JLabel direitos = new JLabel("João Vinicius Da Silva Rodrigues");
		direitos.setFont(new Font("Tahoma", Font.PLAIN, 13));
		direitos.setBounds(10, 148, 200, 28);
		getContentPane().add(direitos);
		
		
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		setTitle("Planejamento Financeiro");
		setModal(true);
		setSize(243, 225);
		setLocation(parentComponent.getX()+10, parentComponent.getY()+10);
		setResizable(false);
		setModal(true);
		setVisible(true);
	}
}
