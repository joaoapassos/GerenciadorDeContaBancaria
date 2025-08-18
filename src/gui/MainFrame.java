package gui;

import javax.swing.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.plaf.DimensionUIResource;

/**
 *
 * @author joaoapassos
 */

public class MainFrame extends JFrame{
    final private Font maiFont = new Font("Open Sans", Font.BOLD, 18);
    JLabel lbWelcome;

    public void initialize(){

        JLabel lbName = new JLabel("Nome");
        lbName.setFont(maiFont);

        JTextField tfName = new JTextField();
        tfName.setFont(maiFont);

        lbWelcome = new JLabel("Welcome!!");
        lbWelcome.setFont(maiFont);

        JButton btnOK = new JButton("OK");
        btnOK.setFont(maiFont);
        btnOK.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                lbWelcome.setText("Hello " + tfName.getText());
            }
        });

        JButton btnClear = new JButton("Clear");
        btnClear.setFont(maiFont);

        btnClear.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                tfName.setText("");
                lbWelcome.setText("Welcome!!");
            }
        });

        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setLayout(new GridLayout(1,2,5,5));
        buttonsPanel.add(btnOK);
        buttonsPanel.add(btnClear);


        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(4, 1, 5, 5));
        formPanel.add(lbName);
        formPanel.add(tfName);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(237, 235, 230));  
        mainPanel.add(formPanel, BorderLayout.NORTH);
        mainPanel.add(lbWelcome, BorderLayout.CENTER);
        mainPanel.add(buttonsPanel, BorderLayout.SOUTH);
        
        add(mainPanel);

        setTitle("Gerenciador de Conta Bancaria");
        setSize(800, 600);
        setMinimumSize(new DimensionUIResource(400, 300));
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setVisible(true);

    }

    public static void main(String[] args) {
        MainFrame myFrame = new MainFrame();

        myFrame.initialize();
    }
}
