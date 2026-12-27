import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        Operation[] operations = {new Div(), new Mod(), new Gcd(), new Lcm()};
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Целочисленные операции");
            JTextField a = new JTextField("84", 7), b = new JTextField("36", 7);
            JComboBox<String> box = new JComboBox<>();
            for (Operation op : operations) box.addItem(op.sign());
            JButton button = new JButton("=");
            JLabel result = new JLabel("Выберите операцию и нажмите =", SwingConstants.CENTER);
            button.addActionListener(e -> {
                Operation op = operations[box.getSelectedIndex()];
                try {
                    long x = Long.parseLong(a.getText().trim()), y = Long.parseLong(b.getText().trim());
                    // Полиморфный вызов: код один для всех операций
                    result.setText(op.name() + ": " + x + " " + op.sign() + " " + y + " = " + op.apply(x, y));
                } catch (NumberFormatException ex) {
                    result.setText("Введите целые числа");
                } catch (ArithmeticException ex) {
                    result.setText("Деление на ноль невозможно");
                }
            });
            JPanel top = new JPanel();
            top.add(a); top.add(box); top.add(b); top.add(button);
            frame.add(top, BorderLayout.NORTH);
            frame.add(result);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(480, 150);
            frame.setVisible(true);
        });
    }
}
