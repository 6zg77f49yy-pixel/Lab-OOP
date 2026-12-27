import javax.swing.*;
import java.awt.*;

/** Расчёт стоимости кофе: тип, количество чашек, сахар, сливки. */
public class Main {
    enum Coffee {
        ESPRESSO("Эспрессо", 120), AMERICANO("Американо", 140), CAPPUCCINO("Капучино", 180), LATTE("Латте", 200);
        final String title; final int price;
        Coffee(String title, int price) { this.title = title; this.price = price; }
        @Override public String toString() { return title + " — " + price + " руб."; }
    }

    static int cost(Coffee type, int cups, boolean sugar, boolean cream) {
        return (type.price + (sugar ? 10 : 0) + (cream ? 30 : 0)) * cups;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Стоимость кофе");
            JComboBox<Coffee> type = new JComboBox<>(Coffee.values());
            JSpinner cups = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
            JCheckBox sugar = new JCheckBox("Сахар (+10)");
            JCheckBox cream = new JCheckBox("Сливки (+30)");
            JButton button = new JButton("Рассчитать");
            JLabel result = new JLabel("Итого: —", SwingConstants.CENTER);
            button.addActionListener(e -> result.setText("Итого: " + cost((Coffee) type.getSelectedItem(),
                    (Integer) cups.getValue(), sugar.isSelected(), cream.isSelected()) + " руб."));
            JPanel panel = new JPanel(new GridLayout(0, 2, 8, 8));
            panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
            for (Component c : new Component[]{new JLabel("Кофе:"), type, new JLabel("Чашек:"), cups,
                    sugar, cream, button, result}) panel.add(c);
            frame.add(panel);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(440, 220);
            frame.setVisible(true);
        });
    }
}
