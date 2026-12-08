import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;
import java.awt.event.*;
import java.io.*;


public class CalculatorSystem extends JFrame implements ActionListener {

    // GUI Components
    private JTextField txtNum1;
    private JTextField txtNum2;
    private JLabel lblResult;
    private JTextArea txtHistory;

    private JButton btnAdd;
    private JButton btnSubtract;
    private JButton btnMultiply;
    private JButton btnDivide;
    private JButton btnSave;
    private JButton btnLoad;
    private JButton btnClear;

    // ArrayList to store history
    private ArrayList<String> history;

    public CalculatorSystem() {

        history = new ArrayList<>();

        setTitle("Calculator System");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel topPanel = new JPanel(new GridLayout(3, 2, 5, 5));

        topPanel.add(new JLabel("First Number:"));
        txtNum1 = new JTextField();
        topPanel.add(txtNum1);

        topPanel.add(new JLabel("Second Number:"));
        txtNum2 = new JTextField();
        topPanel.add(txtNum2);

        lblResult = new JLabel("Result: ");
        topPanel.add(lblResult);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 4, 5, 5));

        btnAdd = new JButton("+");
        btnSubtract = new JButton("-");
        btnMultiply = new JButton("*");
        btnDivide = new JButton("/");

        btnAdd.addActionListener(this);
        btnSubtract.addActionListener(this);
        btnMultiply.addActionListener(this);
        btnDivide.addActionListener(this);

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnSubtract);
        buttonPanel.add(btnMultiply);
        buttonPanel.add(btnDivide);

        txtHistory = new JTextArea();
        txtHistory.setEditable(false);

        JScrollPane scrollPane =
                new JScrollPane(txtHistory);

        JPanel bottomPanel = new JPanel();

        btnSave = new JButton("Save History");
        btnLoad = new JButton("Load History");
        btnClear = new JButton("Clear History");

        btnSave.addActionListener(this);
        btnLoad.addActionListener(this);
        btnClear.addActionListener(this);

        bottomPanel.add(btnSave);
        bottomPanel.add(btnLoad);
        bottomPanel.add(btnClear);

        add(topPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.SOUTH);
        add(bottomPanel, BorderLayout.PAGE_END);

        setVisible(true);
    }

    // Validate user input
    private boolean validateInput() {

        if (txtNum1.getText().trim().isEmpty()
                || txtNum2.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter both numbers.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);

            return false;
        }

        try {
            Double.parseDouble(txtNum1.getText());
            Double.parseDouble(txtNum2.getText());
        }
        catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Numbers only.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);

            return false;
        }

        return true;
    }

    // Addition
    private double add(double n1, double n2) {
        return n1 + n2;
    }

    // Subtraction
    private double subtract(double n1, double n2) {
        return n1 - n2;
    }

    // Multiplication
    private double multiply(double n1, double n2) {
        return n1 * n2;
    }

    // Division
    private double divide(double n1, double n2)
            throws ArithmeticException {

        if (n2 == 0) {
            throw new ArithmeticException(
                    "Cannot divide by zero.");
        }

        return n1 / n2;
    }

    // Add calculation to history
    private void addToHistory(String record) {

        history.add(record);

        txtHistory.setText("");

        for (String item : history) {
            txtHistory.append(item + "\n");
        }
    }

    // Save history to file
    private void saveHistory() {

        try {

            PrintWriter writer =
                    new PrintWriter("history.txt");

            for (String item : history) {
                writer.println(item);
            }

            writer.close();

            JOptionPane.showMessageDialog(
                    this,
                    "History saved successfully!");

        }
        catch (FileNotFoundException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to save file.");
        }
    }

    // Load history from file
    private void loadHistory() {

        try {

            File file = new File("history.txt");

            if (!file.exists()) {

                JOptionPane.showMessageDialog(
                        this,
                        "History file does not exist.");

                return;
            }

            history.clear();
            txtHistory.setText("");

            Scanner input = new Scanner(file);

            while (input.hasNextLine()) {

                String line = input.nextLine();

                history.add(line);

                txtHistory.append(line + "\n");
            }

            input.close();

            JOptionPane.showMessageDialog(
                    this,
                    "History loaded successfully.");
        }
        catch (IOException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error reading history file.");
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        Object source = e.getSource();

        if (source == btnSave) {
            saveHistory();
            return;
        }

        if (source == btnLoad) {
            loadHistory();
            return;
        }

        if (source == btnClear) {

            history.clear();

            txtHistory.setText("");

            JOptionPane.showMessageDialog(
                    this,
                    "History cleared.");

            return;
        }

        if (!validateInput()) {
            return;
        }

        double num1 =
                Double.parseDouble(txtNum1.getText());

        double num2 =
                Double.parseDouble(txtNum2.getText());

        double result = 0;

        String operation = "";

        try {

            if (source == btnAdd) {

                result = add(num1, num2);
                operation = "+";

            } else if (source == btnSubtract) {

                result = subtract(num1, num2);
                operation = "-";

            } else if (source == btnMultiply) {

                result = multiply(num1, num2);
                operation = "*";

            } else if (source == btnDivide) {

                result = divide(num1, num2);
                operation = "/";
            }

            lblResult.setText(
                    "Result: " + result);

            String record =
                    num1 + " " +
                            operation + " " +
                            num2 + " = " +
                            result;

            addToHistory(record);

        }
        catch (ArithmeticException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Math Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
                new CalculatorSystem());
    }
}
