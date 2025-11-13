

import java.awt.*;

public class TriangleHongBao extends HongBao {
    private int[] xPoints = new int[3];
    private int[] yPoints = new int[3];

    public TriangleHongBao(int x, int y, int size, Color color, int speed, int price, boolean isCollected, String text)
    {
        super(x, y, size, size, color, speed, price, isCollected, text);
        updatePoints();
    }

    private void updatePoints()
    {
        xPoints[0] = x + width / 2;
        yPoints[0] = y;
        xPoints[1] = x + width;
        yPoints[1] = y + height;
        xPoints[2] = x;
        yPoints[2] = y + height;
    }

    @Override
    public void draw(Graphics g)
    {
        if (isCollected) return;

        updatePoints();

        // 绘制三角形主体
        g.setColor(color);
        g.fillPolygon(xPoints, yPoints, 3);

        // 绘制金色边框
        g.setColor(Color.YELLOW);
        g.drawPolygon(xPoints, yPoints, 3);

        // 绘制内部装饰线
        g.setColor(new Color(255, 220, 0));
        g.drawLine(xPoints[0], yPoints[0] + 5, xPoints[0], yPoints[0] + height / 2);
        g.drawLine(xPoints[1] - 5, yPoints[1] - 5, xPoints[0], yPoints[0] + height / 2);
        g.drawLine(xPoints[2] + 5, yPoints[2] - 5, xPoints[0], yPoints[0] + height / 2);

        // 绘制文字
        drawText(g);
    }

    private void drawText(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("黑体", Font.BOLD, 11));
        FontMetrics fm = g.getFontMetrics();
        int textWidth = fm.stringWidth(text);
        int textX = x + (width - textWidth) / 2;
        int textY = y + height / 2 + 5;
        g.drawString(text, textX, textY);
    }

    @Override
    public boolean Check(int x_c, int y_c) {
        updatePoints();
        Polygon triangle = new Polygon(xPoints, yPoints, 3);
        return triangle.contains(x_c, y_c);
    }
}
