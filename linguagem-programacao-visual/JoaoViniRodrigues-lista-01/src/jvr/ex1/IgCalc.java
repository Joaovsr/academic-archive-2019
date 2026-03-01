package jvr.ex1;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Insets;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class IgCalc extends JDialog {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTextField textField;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			IgCalc dialog = new IgCalc();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public IgCalc() {
		setBounds(100, 100, 310, 300);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		{
			GridBagLayout gbl_contentPanel = new GridBagLayout();
			gbl_contentPanel.columnWidths = new int[]{89, 89, 89, 0};
			gbl_contentPanel.rowHeights = new int[]{88, 23, 23, 23, 23, 0, 0, 0};
			gbl_contentPanel.columnWeights = new double[]{0.0, 1.0, 0.0, Double.MIN_VALUE};
			gbl_contentPanel.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE};
			contentPanel.setLayout(gbl_contentPanel);
			{
				textField = new JTextField();
				GridBagConstraints gbc_textField = new GridBagConstraints();
				gbc_textField.insets = new Insets(0, 0, 5, 5);
				gbc_textField.fill = GridBagConstraints.HORIZONTAL;
				gbc_textField.gridx = 1;
				gbc_textField.gridy = 0;
				contentPanel.add(textField, gbc_textField);
				textField.setColumns(10);
			}
			{
				JButton btnNewButton_5 = new JButton("New button");
				GridBagConstraints gbc_btnNewButton_5 = new GridBagConstraints();
				gbc_btnNewButton_5.insets = new Insets(0, 0, 5, 5);
				gbc_btnNewButton_5.gridx = 0;
				gbc_btnNewButton_5.gridy = 3;
				contentPanel.add(btnNewButton_5, gbc_btnNewButton_5);
			}
			{
				JButton btnNewButton_6 = new JButton("New button");
				GridBagConstraints gbc_btnNewButton_6 = new GridBagConstraints();
				gbc_btnNewButton_6.insets = new Insets(0, 0, 5, 5);
				gbc_btnNewButton_6.gridx = 1;
				gbc_btnNewButton_6.gridy = 3;
				contentPanel.add(btnNewButton_6, gbc_btnNewButton_6);
			}
			{
				JButton btnNewButton_7 = new JButton("New button");
				GridBagConstraints gbc_btnNewButton_7 = new GridBagConstraints();
				gbc_btnNewButton_7.insets = new Insets(0, 0, 5, 0);
				gbc_btnNewButton_7.gridx = 2;
				gbc_btnNewButton_7.gridy = 3;
				contentPanel.add(btnNewButton_7, gbc_btnNewButton_7);
			}
		}
		JButton btn1 = new JButton("New button");
		btn1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		GridBagConstraints gbc_btn1 = new GridBagConstraints();
		gbc_btn1.insets = new Insets(0, 0, 5, 5);
		gbc_btn1.gridx = 0;
		gbc_btn1.gridy = 4;
		contentPanel.add(btn1, gbc_btn1);
		{
			JButton btnNewButton_3 = new JButton("New button");
			GridBagConstraints gbc_btnNewButton_3 = new GridBagConstraints();
			gbc_btnNewButton_3.insets = new Insets(0, 0, 5, 5);
			gbc_btnNewButton_3.gridx = 1;
			gbc_btnNewButton_3.gridy = 4;
			contentPanel.add(btnNewButton_3, gbc_btnNewButton_3);
		}
		{
			JButton btnNewButton_4 = new JButton("New button");
			GridBagConstraints gbc_btnNewButton_4 = new GridBagConstraints();
			gbc_btnNewButton_4.insets = new Insets(0, 0, 5, 0);
			gbc_btnNewButton_4.gridx = 2;
			gbc_btnNewButton_4.gridy = 4;
			contentPanel.add(btnNewButton_4, gbc_btnNewButton_4);
		}
		{
			JButton btnNewButton_2 = new JButton("New button");
			GridBagConstraints gbc_btnNewButton_2 = new GridBagConstraints();
			gbc_btnNewButton_2.insets = new Insets(0, 0, 5, 5);
			gbc_btnNewButton_2.gridx = 0;
			gbc_btnNewButton_2.gridy = 5;
			contentPanel.add(btnNewButton_2, gbc_btnNewButton_2);
		}
		{
			JButton btnNewButton = new JButton("New button");
			GridBagConstraints gbc_btnNewButton = new GridBagConstraints();
			gbc_btnNewButton.insets = new Insets(0, 0, 5, 5);
			gbc_btnNewButton.gridx = 1;
			gbc_btnNewButton.gridy = 5;
			contentPanel.add(btnNewButton, gbc_btnNewButton);
		}
		{
			JButton btnNewButton_1 = new JButton("New button");
			GridBagConstraints gbc_btnNewButton_1 = new GridBagConstraints();
			gbc_btnNewButton_1.insets = new Insets(0, 0, 5, 0);
			gbc_btnNewButton_1.gridx = 2;
			gbc_btnNewButton_1.gridy = 5;
			contentPanel.add(btnNewButton_1, gbc_btnNewButton_1);
		}
		{
			JButton btnNewButton_9 = new JButton("New button");
			GridBagConstraints gbc_btnNewButton_9 = new GridBagConstraints();
			gbc_btnNewButton_9.insets = new Insets(0, 0, 0, 5);
			gbc_btnNewButton_9.gridx = 0;
			gbc_btnNewButton_9.gridy = 6;
			contentPanel.add(btnNewButton_9, gbc_btnNewButton_9);
		}
		{
			JButton btnNewButton_8 = new JButton("New button");
			GridBagConstraints gbc_btnNewButton_8 = new GridBagConstraints();
			gbc_btnNewButton_8.insets = new Insets(0, 0, 0, 5);
			gbc_btnNewButton_8.gridx = 1;
			gbc_btnNewButton_8.gridy = 6;
			contentPanel.add(btnNewButton_8, gbc_btnNewButton_8);
		}
		{
			JButton button = new JButton("New button");
			GridBagConstraints gbc_button = new GridBagConstraints();
			gbc_button.gridx = 2;
			gbc_button.gridy = 6;
			contentPanel.add(button, gbc_button);
		}
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
		}
	}

}
