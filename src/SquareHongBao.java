

import java.awt.*;

public class SquareHongBao extends HongBao {
    public SquareHongBao(int x, int y, int size, Color color, int speed, int price, boolean isCollected, String text)
    {
        super(x, y, size, size, color, speed, price, isCollected, text);
    }

    @Override
    public void draw(Graphics g)
    {
        if (isCollected) return;

        g.setColor(color);
        g.fillRect(x, y, width, height);

        g.setColor(Color.YELLOW);
        g.drawRect(x, y, width, height);

        g.setColor(new Color(255, 215, 0)); // 金色
        g.drawRect(x + 2, y + 2, width - 4, height - 4);

        drawText(g);
    }

    private void drawText(Graphics g)
    {
        g.setColor(Color.WHITE);
        g.setFont(new Font("宋体", Font.BOLD, 14));
        FontMetrics fm = g.getFontMetrics();
        int textWidth = fm.stringWidth(text);
        int textX = x + (width - textWidth) / 2;
        int textY = y + height / 2 + fm.getAscent() / 3;
        g.drawString(text, textX, textY);

        // 绘制价格（小字）
        g.setFont(new Font("宋体", Font.PLAIN, 10));
        String priceText = "¥" + price;
        int priceWidth = fm.stringWidth(priceText);
        int priceX = x + (width - priceWidth) / 2;
        int priceY = textY + 15;
        g.drawString(priceText, priceX, priceY);
    }

    @Override
    public boolean Check(int x_c, int y_c)
    {
        return (x_c >= x && x_c <= x + width) && (y_c >= y && y_c <= y + height);
    }
}