import java.awt.*;
import javax.swing.JPanel;

/** Шарик, который движется в собственном потоке. */
public class Ball extends Thread {
    private final JPanel panel;
    private final Color color;
    private final int size;
    private volatile int x, y;
    private int dx, dy;

    public Ball(JPanel panel, Color color, int size, int x, int y, int dx, int dy) {
        this.panel = panel; this.color = color; this.size = size;
        this.x = x; this.y = y; this.dx = dx; this.dy = dy;
        setDaemon(true);
    }

    @Override
    public void run() {
        while (!isInterrupted()) {
            if (x + dx < 0 || x + dx > panel.getWidth() - size) dx = -dx;
            if (y + dy < 0 || y + dy > panel.getHeight() - size) dy = -dy;
            x += dx;
            y += dy;
            panel.repaint();
            try { Thread.sleep(20); } catch (InterruptedException e) { return; }
        }
    }

    public void draw(Graphics g) {
        g.setColor(color);
        g.fillOval(x, y, size, size);
    }
}
