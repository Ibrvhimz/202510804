import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame implements ActionListener {

    private JTextField display = new JTextField("0");
    private double num1 = 0;
    private String op = "";
    private boolean reset = true;

    public Calculator() {
        setTitle("Calculator");
        setSize(320, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setFont(new Font("Arial", Font.BOLD, 26));
        add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(4, 4, 5, 5));
        String[] buttons = {
            "1", "2", "3", "Clear",
            "4", "5", "6", "=",
            "7", "8", "9", "0",
            "+", "-", "*", "/"
        };

        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.BOLD, 16));
            btn.addActionListener(this);
            panel.add(btn);
        }
        add(panel, BorderLayout.CENTER);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        if (cmd.matches("[0-9]")) {
            if (reset || display.getText().equals("0")) {
                display.setText(cmd);
                reset = false;
            } else {
                display.setText(display.getText() + cmd);
            }
        } else if (cmd.equals("Clear")) {
            display.setText("0");
            num1 = 0;
            op = "";
            reset = true;
        } else if (cmd.equals("+") || cmd.equals("-") || cmd.equals("*") || cmd.equals("/")) {
            num1 = Double.parseDouble(display.getText());
            op = cmd;
            reset = true;
        } else if (cmd.equals("=")) {
            if (op.isEmpty()) return;
            double num2 = Double.parseDouble(display.getText());
            double res = 0;
            if (op.equals("+")) res = num1 + num2;
            else if (op.equals("-")) res = num1 - num2;
            else if (op.equals("*")) res = num1 * num2;
            else if (op.equals("/")) {
                if (num2 == 0) {
                    display.setText("Error");
                    reset = true;
                    return;
                }
                res = num1 / num2;
            }
            display.setText(res == (long) res ? String.valueOf((long) res) : String.valueOf(res));
            op = "";
            reset = true;
        }
    }
}
