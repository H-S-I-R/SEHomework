import java.awt.*;

public class HongBao {
    protected int x, y;
    protected int width, height;
    protected Color color;
    protected int speed;
    protected int price;
    protected boolean isCollected;
    protected String text;

    public HongBao(int x, int y, int width, int height, Color color, int speed, int price, boolean isCollected, String text)
    {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = color;
        this.speed = speed;
        this.price = price;
        this.isCollected = isCollected;
        this.text = text;
    }

    public void draw(Graphics g) {}

    public boolean Check(int check_x, int check_y)
    {
        return false;
    }

    public void fall()
    {
        if (!isCollected)
        {
            y += speed;
        }
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getPrice() { return price; }
    public boolean isCollected() { return isCollected; }
    public void setCollected(boolean collected) { this.isCollected = collected; }
    public String getText() { return text; }
}
