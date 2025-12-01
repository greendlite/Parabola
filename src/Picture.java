import javax.swing.*;
import java.awt.*;

public class Picture implements Runnable {
    public Canvas canvas;

    public Picture(Canvas canvas) {
        this.canvas = canvas;
    }

    public void start() {
        new Thread(this).start();
    }

    @Override
    public void run() {
        Graphics g = canvas.getGraphics(); //получаем доступ к холсту для рисования
        g.setColor(Color.RED);

        double centerX = canvas.getWidth() / 2.0;
        double centerY = canvas.getHeight() / 2.0;

        for (int x = -200; x <= 200; x += 1) {
            double scale = 0.01; // масштаб величины
            double y = x * x * scale; // для каждого x вычисляется y

            double drawX = centerX + x;
            double drawY = centerY + y;

            g.fillOval((int) drawX, (int) drawY, 1, 1);
        }
    }
}
