

import java.awt.*;

public class Player {
    private int x, y; // 角色中心坐标
    private int size; // 角色大小（直径）
    private Color color;
    private int speed;

    public Player(int x, int y, int size, Color color, int speed) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.color = color;
        this.speed = speed;
    }

    public void draw(Graphics g) {
        // 绘制角色主体
        g.setColor(color);
        g.fillOval(x - size/2, y - size/2, size, size);

        // 绘制角色轮廓
        g.setColor(Color.WHITE);
        g.drawOval(x - size/2, y - size/2, size, size);

        // 绘制角色眼睛
        g.setColor(Color.WHITE);
        g.fillOval(x - size/4, y - size/6, size/6, size/6);
        g.fillOval(x + size/8, y - size/6, size/6, size/6);

        // 绘制嘴巴
        g.setColor(Color.WHITE);
        g.drawArc(x - size/4, y, size/2, size/3, 0, -180);
    }

    // 移动方法
    public void moveLeft() {
        x = Math.max(size/2, x - speed);
    }

    public void moveRight(int screenWidth) {
        x = Math.min(screenWidth - size/2, x + speed);
    }

    public void moveUp() {
        y = Math.max(size/2, y - speed);
    }

    public void moveDown(int screenHeight) {
        y = Math.min(screenHeight - size/2, y + speed);
    }

    // 获取角色中心坐标
    public int getCenterX() { return x; }
    public int getCenterY() { return y; }

    // 获取角色半径（用于碰撞检测）
    public int getRadius() { return size / 2; }

    // 获取角色边界（用于屏幕边界检测）
    public int getLeft() { return x - size/2; }
    public int getRight() { return x + size/2; }
    public int getTop() { return y - size/2; }
    public int getBottom() { return y + size/2; }
}