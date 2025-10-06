import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorGUI extends JFrame {
    private JTextField xField, yField;
    private JButton addBtn, subtractBtn, multiplyBtn, divideBtn, remainderBtn;
    private JLabel resultLabel;

    // 👇 Create the calculator object
    private Calculator calculator = new Calculator();

    public CalculatorGUI() {
        setTitle("Simple Calculator");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 2, 10, 10));

        // Input fields
        add(new JLabel("Enter x:"));
        xField = new JTextField();
        add(xField);

        add(new JLabel("Enter y:"));
        yField = new JTextField();
        add(yField);

        // Buttons
        addBtn = new JButton("Add");
        subtractBtn = new JButton("Subtract");
        multiplyBtn = new JButton("Multiply");
        divideBtn = new JButton("Divide");
        remainderBtn = new JButton("Remainder");

        add(addBtn);
        add(subtractBtn);
        add(multiplyBtn);
        add(divideBtn);
        add(remainderBtn);

        // Result label
        resultLabel = new JLabel("Result: ");
        add(resultLabel);

        // Actions
        ActionListener operation = e -> {
            try {
                double x = Double.parseDouble(xField.getText());
                double y = Double.parseDouble(yField.getText());

                calculator.setX(x);
                calculator.setY(y);

                double result = 0;

                if (e.getSource() == addBtn) {
                    result = calculator.add();
                } else if (e.getSource() == subtractBtn) {
                    result = calculator.subtract();
                } else if (e.getSource() == multiplyBtn) {
                    result = calculator.multiply();
                } else if (e.getSource() == divideBtn) {
                    result = calculator.divide();
                } else if (e.getSource() == remainderBtn) {
                    result = calculator.remainder();
                }

                resultLabel.setText("Result: " + result);
            } catch (NumberFormatException ex) {
                resultLabel.setText("Invalid input. Please enter numbers.");
            } catch (ArithmeticException ex) {
                resultLabel.setText(ex.getMessage());
            }
        };

        addBtn.addActionListener(operation);
        subtractBtn.addActionListener(operation);
        multiplyBtn.addActionListener(operation);
        divideBtn.addActionListener(operation);
        remainderBtn.addActionListener(operation);

        setVisible(true);
    }

    public static void main(String[] args) {
        new CalculatorGUI();
    }
}
