package gui;

import generator.PasswordGenerator;
import storage.FileManager;

import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    private JTextField lengthField;
    private JTextField labelField;
    private JTextArea outputArea;

    private JCheckBox upperBox, lowerBox, numberBox, symbolBox;

    public Dashboard() {

        setTitle("SecurePass");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // INPUTS
        add(new JLabel("Length:"));
        lengthField = new JTextField(5);
        add(lengthField);

        add(new JLabel("Label:"));
        labelField = new JTextField(10);
        add(labelField);

        upperBox = new JCheckBox("U");
        lowerBox = new JCheckBox("L");
        numberBox = new JCheckBox("N");
        symbolBox = new JCheckBox("S");

        add(upperBox);
        add(lowerBox);
        add(numberBox);
        add(symbolBox);

        // BUTTONS
        JButton genBtn = new JButton("Generate");
        JButton viewBtn = new JButton("View");
        JButton searchBtn = new JButton("Search");
        JButton deleteBtn = new JButton("Delete");

        add(genBtn);
        add(viewBtn);
        add(searchBtn);
        add(deleteBtn);

        // OUTPUT
        outputArea = new JTextArea(10, 40);
        add(outputArea);

        // ACTIONS

        genBtn.addActionListener(e -> generate());

        viewBtn.addActionListener(e -> {
            outputArea.setText(FileManager.viewAsString());
        });

        searchBtn.addActionListener(e -> {
            String key = JOptionPane.showInputDialog("Enter label to search:");
            outputArea.setText(FileManager.searchAsString(key));
        });

        deleteBtn.addActionListener(e -> {
            String key = JOptionPane.showInputDialog("Enter label to delete:");
            FileManager.deletePassword(key);
            outputArea.setText("Deleted (if found).");
        });

        setVisible(true);
    }

    private void generate() {

        try {
            int length = Integer.parseInt(lengthField.getText().trim());

            String password = PasswordGenerator.generate(
                    length,
                    upperBox.isSelected(),
                    lowerBox.isSelected(),
                    numberBox.isSelected(),
                    symbolBox.isSelected()
            );

            String label = labelField.getText().trim();
            if (label.isEmpty()) label = "Unknown";

            FileManager.savePassword(label, password);

            outputArea.setText("Generated:\n" + password);

        } catch (Exception e) {
            outputArea.setText("Enter valid input!");
        }
    }
}