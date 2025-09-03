import java.awt.*;
import javax.swing.*;

class MyJComponent extends JComponent {
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g); // Always call super first

        Graphics2D g2d = (Graphics2D) g;

        // Rectangle
        g2d.setColor(Color.BLUE);
        g2d.fillRect(10, 10, 100, 50);

        // Oval
        g2d.setColor(Color.RED);
        g2d.fillOval(130, 10, 100, 50);

        // Line
        g2d.setColor(Color.GREEN);
        g2d.drawLine(10, 80, 240, 80);

        // Rounded rectangle
        g2d.setColor(Color.MAGENTA);
        g2d.fillRoundRect(10, 100, 100, 50, 20, 20);

        // Arc
        g2d.setColor(Color.ORANGE);
        g2d.fillArc(130, 100, 100, 50, 0, 180);

        // Polygon (triangle)
        int[] xPoints = {10, 30, 50};
        int[] yPoints = {180, 160, 180};
        g2d.setColor(Color.CYAN);
        g2d.fillPolygon(xPoints, yPoints, xPoints.length);
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(400, 400);
    }
}

public class MyJFrame1 extends JFrame {
    public MyJFrame1() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        add(new MyJComponent()); // Add custom component
        pack();                  // Resize window to fit preferred size
        setLocationRelativeTo(null); // Center on screen
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MyJFrame1());
    }
}
