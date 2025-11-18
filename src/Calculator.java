import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame {
    private JTextField numField1, numField2, resultField;
    private JButton addButton, subtractButton, multiplyButton, divideButton;

    public Calculator() {
        super("Калькулятор");
        setLayout(new GridLayout(5, 2, 10, 10));

        // Создаем компоненты
        add(new JLabel("Первое число:"));
        numField1 = new JTextField(10);
        add(numField1);

        add(new JLabel("Второе число:"));
        numField2 = new JTextField(10);
        add(numField2);

        add(new JLabel("Результат:"));
        resultField = new JTextField(10);
        resultField.setEditable(false);
        add(resultField);

        // Создаем кнопки операций
        addButton = new JButton("Сложение (+)");
        subtractButton = new JButton("Вычитание (-)");
        multiplyButton = new JButton("Умножение (*)");
        divideButton = new JButton("Деление (/)");

        // Добавляем слушатели с анонимными классами
        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calculate('+');
            }
        });

        subtractButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calculate('-');
            }
        });

        multiplyButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calculate('*');
            }
        });

        divideButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calculate('/');
            }
        });

        // Добавляем кнопки
        add(addButton);
        add(subtractButton);
        add(multiplyButton);
        add(divideButton);

        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void calculate(char operation) {
        try {
            double num1 = Double.parseDouble(numField1.getText());
            double num2 = Double.parseDouble(numField2.getText());
            double result = 0;

            switch (operation) {
                case '+':
                    result = num1 + num2;
                    break;
                case '-':
                    result = num1 - num2;
                    break;
                case '*':
                    result = num1 * num2;
                    break;
                case '/':
                    if (num2 == 0) {
                        JOptionPane.showMessageDialog(this, "Ошибка: деление на ноль!", "Ошибка", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    result = num1 / num2;
                    break;
            }

            resultField.setText(String.valueOf(result));

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ошибка: введите корректные числа!", "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new Calculator().setVisible(true);
            }
        });
    }
}
