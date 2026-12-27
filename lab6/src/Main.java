import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            List<Ball> balls = new ArrayList<>();
            JPanel panel = new JPanel() {
                @Override protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    for (Ball b : balls) b.draw(g);
                }
            };
            panel.setBackground(Color.DARK_GRAY);
            JFrame frame = new JFrame("Три потока — три шарика");
            frame.add(panel);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(500, 420);
            frame.setVisible(true);
            balls.add(new Ball(panel, Color.ORANGE, 60, 30, 40, 3, 2));
            balls.add(new Ball(panel, Color.CYAN, 35, 200, 100, -5, 4));
            balls.add(new Ball(panel, Color.PINK, 20, 100, 250, 7, -6));
            balls.forEach(Thread::start);
        });
    }
}
