
import java.awt.*;

public class CircleHongBao extends HongBao {
    public CircleHongBao(int x, int y, int diameter, Color color, int speed, int price, boolean isCollected, String text) {
        super(x, y, diameter, diameter, color, speed, price, isCollected, text);
    }

    @Override
    public void draw(Graphics g) {
        if (isCollected) return;

        // 绘制圆形主体
        g.setColor(color);
        g.fillOval(x, y, width, height);

        // 绘制金色边框
        g.setColor(Color.YELLOW);
        g.drawOval(x, y, width, height);

        // 绘制内部装饰圆
        g.setColor(new Color(255, 200, 0));
        g.drawOval(x + 5, y + 5, width - 10, height - 10);

        // 绘制文字
        drawText(g);
    }

    private void drawText(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("楷体", Font.BOLD, 12));
        FontMetrics fm = g.getFontMetrics();
        int textWidth = fm.stringWidth(text);
        int textX = x + (width - textWidth) / 2;
        int textY = y + height / 2;
        g.drawString(text, textX, textY);

        // 绘制装饰性花纹
        g.setColor(new Color(255, 255, 200, 150));
        g.drawArc(x + 8, y + 8, width - 16, height - 16, 0, 180);
    }

    @Override
    public boolean Check(int x_c, int y_c)
    {
        int centerX = x + width / 2;
        int centerY = y + height / 2;

        int radius = width / 2;
        double distance = Math.sqrt(Math.pow(x_c - centerX, 2) + Math.pow(y_c - centerY, 2));

        return distance <= radius;
    }
}
