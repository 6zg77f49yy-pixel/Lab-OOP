import javax.swing.*;
import java.awt.*;

/** Вывод элемента массива по индексу с обработкой исключений. */
public class Main {
    public static void main(String[] args) {
        String[] data = {"Меркурий", "Венера", "Земля", "Марс", "Юпитер", "Сатурн", "Уран", "Нептун"};
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Обработка исключений");
            JTextField index = new JTextField(8);
            JButton button = new JButton("Показать");
            JLabel result = new JLabel("Индекс от 0 до " + (data.length - 1), SwingConstants.CENTER);
            button.addActionListener(e -> {
                try {
                    int i = Integer.parseInt(index.getText().trim());
                    result.setText("Элемент [" + i + "]: " + data[i]);
                } catch (NumberFormatException ex) {
                    result.setText("NumberFormatException: введите целое число");
                } catch (ArrayIndexOutOfBoundsException ex) {
                    result.setText("ArrayIndexOutOfBoundsException: нет такого индекса");
                }
            });
            JPanel top = new JPanel();
            top.add(new JLabel("Индекс:")); top.add(index); top.add(button);
            frame.add(top, BorderLayout.NORTH);
            frame.add(result);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(440, 150);
            frame.setVisible(true);
        });
    }
}
