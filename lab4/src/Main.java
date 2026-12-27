import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/** События ComboBox, CheckBox и нажатия клавиш. Кнопки не используются. */
public class Main {
    public static void main(String[] args) {
        String[] countries = {"Россия", "Германия", "Италия", "Испания"};
        String[] capitals = {"Столица России — Москва", "Столица Германии — Берлин",
                "Столица Италии — Рим", "Столица Испании — Мадрид"};
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("События элементов управления");
            JComboBox<String> box = new JComboBox<>(countries);
            JLabel info = new JLabel(capitals[0]);
            box.addActionListener(e -> info.setText(capitals[box.getSelectedIndex()]));

            JCheckBox check = new JCheckBox("Не заполнять имя");
            JTextField name = new JTextField();
            check.addItemListener(e -> name.setEnabled(e.getStateChange() == ItemEvent.DESELECTED));

            JLabel greeting = new JLabel("Введите имя в поле");
            name.addKeyListener(new KeyAdapter() {
                @Override public void keyReleased(KeyEvent e) {
                    String text = name.getText();
                    String size = text.length() <= 5 ? "короткое" : text.length() <= 10 ? "нормальное" : "длинное";
                    greeting.setText("Привет, " + text + "! Имя " + size + " (" + text.length() + ")");
                }
            });

            JPanel panel = new JPanel(new GridLayout(0, 1, 6, 6));
            panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
            for (Component c : new Component[]{box, info, check, name, greeting}) panel.add(c);
            frame.add(panel);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400, 260);
            frame.setVisible(true);
        });
    }
}
