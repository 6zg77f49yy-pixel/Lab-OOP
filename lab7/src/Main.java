import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.Collections;
import java.util.List;

/** Перенос элементов из одного списка в другой. */
public class Main extends JFrame {
    private final DefaultListModel<String> left = new DefaultListModel<>();
    private final DefaultListModel<String> right = new DefaultListModel<>();
    private final JList<String> leftList = new JList<>(left);
    private final JList<String> rightList = new JList<>(right);

    public Main() {
        super("Players List");
        JMenu file = new JMenu("File");
        JMenuItem exit = new JMenuItem("Exit");
        exit.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0));
        exit.addActionListener(e -> {
            if (JOptionPane.showConfirmDialog(this, "Выйти из программы?", "Выход",
                    JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) dispose();
        });
        file.add(exit);
        JMenuBar bar = new JMenuBar();
        bar.add(file);
        setJMenuBar(bar);

        JPanel toolbar = new JPanel();
        toolbar.add(button("Save", "Показать выбранных", () -> JOptionPane.showMessageDialog(this,
                String.join("\n", Collections.list(right.elements())), "Выбраны следующие игроки",
                JOptionPane.INFORMATION_MESSAGE)));
        toolbar.add(button("Reset", "Вернуть всё в начало", this::reset));
        add(toolbar, BorderLayout.NORTH);

        JPanel buttons = new JPanel(new GridLayout(4, 1));
        buttons.add(button(">", "Добавить выбранных", () -> move(leftList.getSelectedValuesList(), left, right)));
        buttons.add(button(">>", "Добавить всех игроков", () -> move(Collections.list(left.elements()), left, right)));
        buttons.add(button("<", "Убрать выбранных", () -> move(rightList.getSelectedValuesList(), right, left)));
        buttons.add(button("<<", "Убрать всех игроков", () -> move(Collections.list(right.elements()), right, left)));

        JPanel center = new JPanel(new GridLayout(1, 3));
        center.add(new JScrollPane(leftList));
        center.add(buttons);
        center.add(new JScrollPane(rightList));
        add(center);

        reset();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(500, 500);
    }

    private static JButton button(String text, String tip, Runnable action) {
        JButton b = new JButton(text);
        b.setToolTipText(tip);
        b.addActionListener(e -> action.run());
        return b;
    }

    private static void move(List<String> items, DefaultListModel<String> from, DefaultListModel<String> to) {
        for (String item : items) {
            from.removeElement(item);
            to.addElement(item);
        }
    }

    private void reset() {
        left.clear();
        right.clear();
        for (String p : PlayersBase.getPlayers()) left.addElement(p);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}
