package jvsr.lpv.filmoteca.gui;

import java.awt.Color;  
import java.awt.Font;  
import java.awt.event.FocusAdapter;  
import java.awt.event.FocusEvent;  
import javax.swing.JTextField;  

public class HintTextField extends JTextField {  
	Font gainFont, lostFont; 

	public HintTextField(final String hint, int fontSize) {
		
		Font gainFont = new Font("SansSerif", Font.PLAIN, fontSize);  
		Font lostFont = new Font("SansSerif", Font.ITALIC, fontSize);  

		setText(hint);  
		setFont(lostFont);  
		setForeground(Color.GRAY);  

		this.addFocusListener(new FocusAdapter() {  

			@Override  
			public void focusGained(FocusEvent e) {  
				if (getText().equals(hint)) { 
					setFont(gainFont);
					setText("");  
				} else {  
					setFont(gainFont);  
					setText(getText());
				}  
			}  

			@Override  
			public void focusLost(FocusEvent e) {  
				if (getText().equals(hint)|| getText().length()==0) {  
					setFont(lostFont); 
					setText(hint);  
					setForeground(Color.GRAY);  
				} else {  
					setFont(gainFont);  
					setText(getText()); 
					setForeground(Color.BLACK);  
				}  
			}  
		});  

	}  
}  