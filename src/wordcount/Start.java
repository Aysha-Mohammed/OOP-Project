package wordcount;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Start extends JFrame implements ActionListener {

	public static void main(String[] args) {
		new Start();
	}
	private JButton button1;

	public Start() {
		this.setTitle("Word Count");
        this.setSize(700,400);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setLayout(null);
        
        JPanel lpanel = new JPanel();
        lpanel.setBackground(new Color(20, 100, 80));
        lpanel.setBounds(0, 0, 300, 400);
        this.add(lpanel);
        
        JPanel rpanel = new JPanel();
        rpanel.setBackground(new Color(220, 240, 220));
        rpanel.setBounds(300, 0, 400, 400);
        this.add(rpanel);
        
        ImageIcon icon = new ImageIcon("images/word.png");
        Image img = icon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        JLabel imgLabel = new JLabel(new ImageIcon(img));
        imgLabel.setBounds(40, 50, 220, 260);
        lpanel.setLayout(null);
        lpanel.add(imgLabel);

        rpanel.setLayout(null);
        JLabel label = new JLabel("WORD COUNT");
        label.setFont(new Font("Arial", Font.BOLD, 28));
        label.setBounds(90, 80, 300, 40);//40 80 300 40
        rpanel.add(label);

        button1 = new JButton("Start");
        button1.setBackground(new Color(20, 100, 80));
        button1.setForeground(Color.WHITE);
        button1.setBounds(130, 170, 120, 35); 
        button1.setFocusPainted(false);
        button1.addActionListener(this);
        rpanel.add(button1);
        
        this.setVisible(true);
    }

    
	public void actionPerformed(ActionEvent event)
	{
	    if (event.getSource()==button1)
	    {
	        this.setVisible(false);  
	        new Count();              
	    }
	}
}
