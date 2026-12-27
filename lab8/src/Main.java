import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        IGenerator[] generators = {new ZeroGenerator(), new IdentityGenerator(), new DiagonalGenerator(),
                new RandomGenerator(), new BorderGenerator(), new ChessGenerator()};
        SwingUtilities.invokeLater(() -> {
            Matrix matrix = new Matrix();
            JComboBox<String> combo = new JComboBox<>();
            for (IGenerator g : generators) combo.addItem(g.getName());

            AbstractTextMatrixListener display = new DisplayMatrixListener();
            AbstractTextMatrixListener[] stats = {new MaxListener(), new SumListener(),
                    new TraceListener(), new ZeroCountListener()};
            matrix.addListener(display);
            JPanel bottom = new JPanel(new GridLayout(1, 0, 8, 0));
            for (AbstractTextMatrixListener s : stats) {
                matrix.addListener(s);
                bottom.add(s);
            }
            combo.addActionListener(e -> {
                matrix.setGenerator(generators[combo.getSelectedIndex()]);
                matrix.update();
            });
            combo.setSelectedIndex(0);

            JFrame frame = new JFrame("Шаблоны проектирования");
            frame.add(combo, BorderLayout.NORTH);
            frame.add(display);
            frame.add(bottom, BorderLayout.SOUTH);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(440, 290);
            frame.setVisible(true);
        });
    }
}
