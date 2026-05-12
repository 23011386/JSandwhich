/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.jsandwhich;

/**
 *
 * @author 23011386
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class JSandwhich extends JFrame implements ActionListener {

    private JList<String> fillingList;
    private JList<String> breadList;
    private JButton calculateButton;
    private JLabel resultLabel;

    private double[] fillingPrices = {4.75, 5.50, 6.25};
    private double[] breadPrices = {1.20, 1.75, 2.25};

    public JSandwhich() {
        setTitle("Sublime Sandwich Shop");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        
        String[] fillings = {"Ham ($4.75)", "Chicken ($5.50)", "Tuna ($6.25)"};
        fillingList = new JList<>(fillings);
        fillingList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        fillingList.setSelectedIndex(0);

        
        String[] breads = {"White ($1.20)", "Brown ($1.75)", "Rye ($2.25)"};
        breadList = new JList<>(breads);
        breadList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        breadList.setSelectedIndex(0);

        
        calculateButton = new JButton("Calculate Price");
        calculateButton.addActionListener(this);

        
        resultLabel = new JLabel("Total Price: $0.00");

        
        add(new JLabel("Select Filling:"));
        add(new JScrollPane(fillingList));

        add(new JLabel("Select Bread:"));
        add(new JScrollPane(breadList));

        add(calculateButton);
        add(resultLabel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int fillingIndex = fillingList.getSelectedIndex();
        int breadIndex = breadList.getSelectedIndex();

        double total = fillingPrices[fillingIndex] + breadPrices[breadIndex];
        resultLabel.setText(String.format("Total Price: $%.2f", total));
    }

    public static void main(String[] args) {
        new JSandwhich();
    }
}