import java.awt.*;
import java.util.Random;

public class HongBaoFactory {
    private static final Random random = new Random();
    private static final String[] TEXTS = {"福", "發", "財", "吉", "祥"};
    private static final Color[] COLORS = {
            new Color(220, 20, 60),    // 深红
            new Color(255, 0, 0),      // 红色
            new Color(178, 34, 34),    // 砖红
            new Color(255, 69, 0)      // 橙红
    };

    public static HongBao createRandomHongBao(int screenWidth, int screenHeight) {
        int type = random.nextInt(3);
        int x = random.nextInt(screenWidth - 60);
        int y = -60;
        int size = 40 + random.nextInt(30);
        Color color = COLORS[random.nextInt(COLORS.length)];
        int speed = 2 + random.nextInt(20);
        int price = random.nextInt(100);
        String text = TEXTS[random.nextInt(TEXTS.length)];

        switch (type) {
            case 0:
                return new SquareHongBao(x, y, size, color, speed, price, false, text);
            case 1:
                return new CircleHongBao(x, y, size, color, speed, price, false, text);
            case 2:
                return new TriangleHongBao(x, y, size, color, speed, price, false, text);
            default:
                return new SquareHongBao(x, y, size, color, speed, price, false, text);
        }
    }
}
