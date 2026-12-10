import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CalculatorSwing extends JFrame implements ActionListener {

    private final JTextField displayField;
    private double firstNumber = 0;
    private String operator = "";
    private boolean startNewNumber = true;

    public CalculatorSwing() {
        setTitle("Calculator - Java Swing");
        setSize(340, 440);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        displayField = new JTextField("0");
        displayField.setEditable(false);
        displayField.setHorizontalAlignment(JTextField.RIGHT);
        displayField.setFont(new Font("Arial", Font.BOLD, 28));
        displayField.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        topPanel.add(displayField, BorderLayout.CENTER);
        add(topPanel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(4, 4, 8, 8));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

        String[] buttonLabels = {
            "1", "2", "3", "Clear",
            "4", "5", "6", "=",
            "7", "8", "9", "0",
            "+", "-", "*", "/"
        };

        for (String label : buttonLabels) {
            JButton button = new JButton(label);
            button.setFont(new Font("Arial", Font.BOLD, 18));
            button.setFocusPainted(false);
            button.addActionListener(this);
            buttonPanel.add(button);
        }

        add(buttonPanel, BorderLayout.CENTER);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        if (command.matches("[0-9]")) {
            if (startNewNumber || displayField.getText().equals("0")) {
                displayField.setText(command);
                startNewNumber = false;
            } else {
                displayField.setText(displayField.getText() + command);
            }
            return;
        }

        if (command.equals("Clear")) {
            displayField.setText("0");
            firstNumber = 0;
            operator = "";
            startNewNumber = true;
            return;
        }

        if (command.equals("+") || command.equals("-") || command.equals("*") || command.equals("/")) {
            firstNumber = parseDisplay();
            operator = command;
            startNewNumber = true;
            return;
        }

        if (command.equals("=")) {
            if (operator.isEmpty()) {
                return;
            }

            double secondNumber = parseDisplay();
            double result = calculate(firstNumber, secondNumber, operator);

            if (Double.isNaN(result)) {
                displayField.setText("Error");
                firstNumber = 0;
                operator = "";
                startNewNumber = true;
            } else {
                displayField.setText(formatResult(result));
                firstNumber = result;
                operator = "";
                startNewNumber = true;
            }
        }
    }

    private double parseDisplay() {
        try {
            return Double.parseDouble(displayField.getText());
        } catch (NumberFormatException ex) {
            return 0;
        }
    }

    private double calculate(double a, double b, String op) {
        switch (op) {
            case "+":
                return a + b;
            case "-":
                return a - b;
            case "*":
                return a * b;
            case "/":
                if (b == 0) {
                    return Double.NaN;
                }
                return a / b;
            default:
                return b;
        }
    }

    private String formatResult(double value) {
        if (value == (long) value) {
            return String.valueOf((long) value);
        }
        return String.valueOf(value);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CalculatorSwing calculator = new CalculatorSwing();
            calculator.setVisible(true);
        });
    }
}
