package wordcount;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Count extends JFrame implements ActionListener  {
	private JTextArea text;
    private JButton button2;
    
    public Count() {
    	this.setTitle("Word Count");
        this.setSize(700,400);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        
        JPanel panel = new JPanel(null);
        panel.setBackground(new Color(220, 240, 220));
        
        JLabel label = new JLabel("Provide the sentence");
        label.setFont(new Font("Arial", Font.BOLD, 28));
        label.setBounds(90, 80, 300, 40);
        panel.add(label);
        
        text = new JTextArea();                  // use the class variable
        text.setLineWrap(true);
        text.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(text);
        scroll.setBounds(50, 140, 600, 100);
        panel.add(scroll);
        
        button2 = new JButton("Count");
        button2.setBackground(new Color(20, 100, 80));
        button2.setForeground(Color.WHITE);
        button2.setBounds(290, 260, 120, 35); 
        button2.setFocusPainted(false);
        button2.addActionListener(this);
        panel.add(button2);
        
        this.add(panel);
        this.setVisible(true);
        
    }
    public void actionPerformed(ActionEvent event)
	{
	    if (event.getSource()==button2)
	    {
	    	String sentence = text.getText().trim();
	    	int words = sentence.isEmpty() ? 0 : sentence.split("\\s+").length;

	    	JDialog dialog = new JDialog(this, "Result", true); 
	        dialog.setSize(350, 200);       
	        dialog.setLayout(null);   
	        dialog.getContentPane().setBackground(new Color(220, 240, 220));
	        dialog.setLocationRelativeTo(this);                 
	        
	        JLabel label = new JLabel("Word Count: " + words);
	        label.setFont(new Font("Arial", Font.BOLD, 16));
	        label.setBounds(70, 20, 200, 30);
	        dialog.add(label);
	        
	        JLabel labell = new JLabel("Do you want to count again?");
	        labell.setFont(new Font("Arial", Font.PLAIN, 14));
	        labell.setBounds(70, 60, 250, 30);
	        dialog.add(labell);
	        
	        JButton button3 = new JButton("YES");
	        button3.setFocusPainted(false);
	        button3.setBackground(new Color(20, 100, 80));
	        button3.setForeground(Color.WHITE);            
	        button3.setBounds(60, 110, 90, 30);          	        
	        button3.addActionListener(e -> {
	            dialog.dispose();
	            this.setVisible(true);   // shows main window again
	        });
	        dialog.add(button3);
	        
	        JButton button4 = new JButton("NO");
	        button4.setFocusPainted(false);
	        button4.setBackground(new Color(20, 100, 80));
	        button4.setForeground(Color.WHITE);            
	        button4.setBounds(180, 110, 90, 30);          	        
	        button4.addActionListener(e -> dialog.dispose());
	        dialog.add(button4);
	        
	        this.setVisible(false);
	        dialog.setVisible(true);
	    }
	}
}
