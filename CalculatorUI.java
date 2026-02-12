import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorUI extends JFrame implements ActionListener {

    private JTextField mainDisplay;      // Big number display
    private JLabel expressionDisplay;    // Expression display

    private StringBuilder expression = new StringBuilder();
    private boolean startNewNumber = true;

    public CalculatorUI() {
        initializeUI();
    }

    private void initializeUI() {

        setTitle("Simple Calculator");
        setSize(350, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(255, 140, 0));
        setLayout(new BorderLayout(10, 10));

        // Expression display (top small text)
        expressionDisplay = new JLabel(" ");
        expressionDisplay.setFont(new Font("Arial", Font.PLAIN, 18));
        expressionDisplay.setHorizontalAlignment(SwingConstants.RIGHT);
        expressionDisplay.setForeground(Color.WHITE);
        expressionDisplay.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

        // Main display (big result)
        mainDisplay = new JTextField("0");
        mainDisplay.setFont(new Font("Arial", Font.BOLD, 32));
        mainDisplay.setHorizontalAlignment(JTextField.RIGHT);
        mainDisplay.setEditable(false);
        mainDisplay.setBackground(Color.WHITE);

        JPanel displayPanel = new JPanel(new BorderLayout());
        displayPanel.setBackground(new Color(255, 140, 0));
        displayPanel.add(expressionDisplay, BorderLayout.NORTH);
        displayPanel.add(mainDisplay, BorderLayout.CENTER);

        add(displayPanel, BorderLayout.NORTH);

        // Buttons
        JPanel panel = new JPanel(new GridLayout(4, 4, 10, 10));
        panel.setBackground(new Color(255, 140, 0));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] buttons = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "C", "0", "=", "+"
        };

        for (String text : buttons) {
            JButton button = new JButton(text);
            button.setFont(new Font("Arial", Font.BOLD, 20));
            button.setFocusPainted(false);

            if (text.matches("[+\\-*/=]")) {
                button.setBackground(new Color(255, 102, 0));
                button.setForeground(Color.WHITE);
            } else if (text.equals("C")) {
                button.setBackground(Color.RED);
                button.setForeground(Color.WHITE);
            } else {
                button.setBackground(Color.WHITE);
                button.setForeground(Color.BLACK);
            }

            button.addActionListener(this);
            panel.add(button);
        }

        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String command = e.getActionCommand();

        // Numbers
        if (command.matches("[0-9]")) {

            if (startNewNumber) {
                mainDisplay.setText(command);
                startNewNumber = false;
            } else {
                mainDisplay.setText(mainDisplay.getText() + command);
            }
        }

        // Operators
        else if (command.matches("[+\\-*/]")) {

            expression.append(mainDisplay.getText()).append(" ").append(command).append(" ");
            expressionDisplay.setText(expression.toString());
            startNewNumber = true;
        }

        // Equals
        else if (command.equals("=")) {

            expression.append(mainDisplay.getText());
            expressionDisplay.setText(expression.toString() + " =");

            try {
                double result = evaluateExpression(expression.toString());
                mainDisplay.setText(String.valueOf(result));
            } catch (Exception ex) {
                mainDisplay.setText("Error");
            }

            expression.setLength(0); // clear expression
            startNewNumber = true;
        }

        // Clear
        else if (command.equals("C")) {
            expression.setLength(0);
            mainDisplay.setText("0");
            expressionDisplay.setText(" ");
            startNewNumber = true;
        }
    }

    // Simple left-to-right evaluator
    private double evaluateExpression(String expr) {

        String[] tokens = expr.split(" ");
        double result = Double.parseDouble(tokens[0]);

        for (int i = 1; i < tokens.length; i += 2) {
            String op = tokens[i];
            double num = Double.parseDouble(tokens[i + 1]);

            switch (op) {
                case "+": result += num; break;
                case "-": result -= num; break;
                case "*": result *= num; break;
                case "/": result /= num; break;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CalculatorUI());
    }
}
