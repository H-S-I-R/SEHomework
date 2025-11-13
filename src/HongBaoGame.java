import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class HongBaoGame extends JPanel implements ActionListener, KeyListener {
    private List<HongBao> hongBaos;
    private Player player;
    private Timer gameTimer;      // 游戏逻辑计时器
    private Timer countdownTimer; // 30秒倒计时计时器
    private int score;

    // 【*** 修改 ***】
    // 尺寸改回 800x500，以适应 SubGamePanel 的布局
    // (800x600 的总高度 - topPanel - controlPanel)
    private int screenWidth = 800;
    private int screenHeight = 500;
    private Random random;
    private int timeLeft = 30; // 30秒倒计时

    // 键盘状态
    private boolean leftPressed = false;
    private boolean rightPressed = false;
    private boolean upPressed = false;
    private boolean downPressed = false;

    // 【*** 新增 ***】
    private GameMainFrame mainFrame; // 仍然需要主窗口引用来传递分数

    // 【*** 修改 ***】 构造函数接收 GameMainFrame
    public HongBaoGame(GameMainFrame frame) {
        this.mainFrame = frame;

        // 【*** 修改 ***】 尺寸设置回 800x500
        setPreferredSize(new Dimension(screenWidth, screenHeight));
        setBackground(new Color(10, 10, 50));

        // 【*** 修改 ***】
        // 移除 setLayout(null)
        // 移除 JButton backButton 的所有代码

        // 初始化
        hongBaos = new ArrayList<>();
        player = new Player(screenWidth / 2, screenHeight - 100, 40, Color.BLUE, 10);
        gameTimer = new Timer(16, this); // 约60FPS
        countdownTimer = new Timer(1000, new CountdownListener()); // 1秒一次
        random = new Random();
        score = 0;

        // 添加监听器
        addKeyListener(this);
        setFocusable(true);
    }

    /**
     * 开始游戏
     */
    public void startGame() {
        // 【*** 修改 ***】 每次开始时都重置游戏
        // 这允许 SubGamePanel 的 "Start" 按钮能重复使用
        resetGame();

        if (gameTimer != null && !gameTimer.isRunning()) {
            gameTimer.start();
        }
        if (countdownTimer != null && !countdownTimer.isRunning()) {
            countdownTimer.start();
        }
        // 【*** 新增 ***】 确保焦点
        requestFocusInWindow();
    }

    /**
     * 停止游戏
     */
    public void stopGame() {
        if (gameTimer != null) {
            gameTimer.stop();
        }
        if (countdownTimer != null) {
            countdownTimer.stop();
        }
    }

    /**
     * 重置游戏
     */
    public void resetGame() {
        stopGame();
        hongBaos.clear();
        player = new Player(screenWidth / 2, screenHeight - 100, 40, Color.BLUE, 10);
        score = 0;
        timeLeft = 30; // 重置倒计时

        // 【*** 修改 ***】 移除 backButton.setVisible(false);

        // 重置按键状态
        leftPressed = false;
        rightPressed = false;
        upPressed = false;
        downPressed = false;

        repaint();
    }

    // (getTimeLeft, isGameOver, getScore 保持不变)
    public int getTimeLeft() { return timeLeft; }
    public boolean isGameOver() { return timeLeft <= 0; }
    public int getScore() { return score; }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        drawBackground(g2d);
        for (HongBao hongBao : hongBaos) {
            hongBao.draw(g2d);
        }
        player.draw(g2d);
        drawUI(g2d);

        if (isGameOver()) {
            drawGameOver(g2d);
        }
    }

    private void drawBackground(Graphics2D g2d) {
        // (保持不变)
        GradientPaint gradient = new GradientPaint(0, 0, new Color(10, 10, 50),
                0, screenHeight, new Color(30, 30, 80));
        g2d.setPaint(gradient);
        g2d.fillRect(0, 0, screenWidth, screenHeight);
        g2d.setColor(Color.WHITE);
        for (int i = 0; i < 100; i++) {
            int x = random.nextInt(screenWidth);
            int y = random.nextInt(screenHeight);
            int size = random.nextInt(2) + 1;
            g2d.fillOval(x, y, size, size);
        }
    }

    private void drawUI(Graphics2D g2d) {
        // (保持不变, 但调整了提示Y坐标以适应500px高度)
        g2d.setColor(Color.YELLOW);
        g2d.setFont(new Font("宋体", Font.BOLD, 24));
        g2d.drawString("得分: " + score, 20, 40);

        g2d.setColor(timeLeft <= 5 ? Color.RED : Color.GREEN);
        g2d.drawString("时间: " + timeLeft + "秒", 20, 70);

        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("宋体", Font.PLAIN, 14));
        g2d.drawString("使用方向键 (或WASD) 移动角色收集红包", 20, screenHeight - 30); // 适配500px高度

        int collectedCount = (int) hongBaos.stream().filter(HongBao::isCollected).count();
        g2d.drawString("已收集: " + collectedCount + "/" + hongBaos.size(), screenWidth - 150, 40);
    }

    private void drawGameOver(Graphics2D g2d) {
        // (保持不变)
        g2d.setColor(new Color(0, 0, 0, 180));
        g2d.fillRect(0, 0, screenWidth, screenHeight);

        g2d.setColor(Color.YELLOW);
        g2d.setFont(new Font("宋体", Font.BOLD, 48));
        String gameOverText = "游戏结束!";
        FontMetrics fm = g2d.getFontMetrics();
        int x = (screenWidth - fm.stringWidth(gameOverText)) / 2;
        int y = screenHeight / 2 - 50;
        g2d.drawString(gameOverText, x, y);

        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("宋体", Font.BOLD, 36));
        String scoreText = "最终得分: " + score;
        fm = g2d.getFontMetrics();
        x = (screenWidth - fm.stringWidth(scoreText)) / 2;
        y = screenHeight / 2 + 20;
        g2d.drawString(scoreText, x, y);

        // 【*** 修改 ***】 提示信息
        g2d.setFont(new Font("宋体", Font.PLAIN, 18));
        String hintText = "分数已保存！点击'返回主菜单'或'重新开始'";
        fm = g2d.getFontMetrics();
        x = (screenWidth - fm.stringWidth(hintText)) / 2;
        y = screenHeight / 2 + 70;
        g2d.drawString(hintText, x, y);
    }

    // (actionPerformed 保持不变)
    @Override
    public void actionPerformed(ActionEvent e) {
        if (isGameOver()) {
            return;
        }
        handlePlayerMovement();
        if (random.nextDouble() < 0.05) {
            hongBaos.add(HongBaoFactory.createRandomHongBao(screenWidth, screenHeight));
        }
        List<HongBao> toRemove = new ArrayList<>();
        for (HongBao hongBao : hongBaos) {
            if (!hongBao.isCollected()) {
                hongBao.fall();
                if (hongBao.Check(player.getCenterX(), player.getCenterY())) {
                    hongBao.setCollected(true);
                    score += hongBao.getPrice();
                    System.out.println("收集了 " + hongBao.getClass().getSimpleName() +
                            " [" + hongBao.getText() + "] 获得 " + hongBao.getPrice() + " 分");
                }
                if (hongBao.getY() > screenHeight) {
                    toRemove.add(hongBao);
                }
            }
        }
        hongBaos.removeAll(toRemove);
        repaint();
    }

    // (handlePlayerMovement 保持不变)
    private void handlePlayerMovement() {
        if (leftPressed) player.moveLeft();
        if (rightPressed) player.moveRight(screenWidth);
        if (upPressed) player.moveUp();
        if (downPressed) player.moveDown(screenHeight);
    }

    // (keyPressed, keyReleased, keyTyped 保持不变)
    @Override
    public void keyPressed(KeyEvent e) {
        if (isGameOver()) return;
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT: case KeyEvent.VK_A: leftPressed = true; break;
            case KeyEvent.VK_RIGHT: case KeyEvent.VK_D: rightPressed = true; break;
            case KeyEvent.VK_UP: case KeyEvent.VK_W: upPressed = true; break;
            case KeyEvent.VK_DOWN: case KeyEvent.VK_S: downPressed = true; break;
        }
    }
    @Override
    public void keyReleased(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT: case KeyEvent.VK_A: leftPressed = false; break;
            case KeyEvent.VK_RIGHT: case KeyEvent.VK_D: rightPressed = false; break;
            case KeyEvent.VK_UP: case KeyEvent.VK_W: upPressed = false; break;
            case KeyEvent.VK_DOWN: case KeyEvent.VK_S: downPressed = false; break;
        }
    }
    @Override public void keyTyped(KeyEvent e) {}

    /**
     * 倒计时监听器
     */
    private class CountdownListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            timeLeft--;
            if (timeLeft <= 0) {
                countdownTimer.stop();
                gameTimer.stop();

                // 【*** 关键修改：传递分数 ***】
                if (mainFrame != null) {
                    mainFrame.setScores(score); // 把本局得分传递给主窗口
                }

                // 【*** 修改 ***】 移除 backButton.setVisible(true);

                repaint(); // 重绘显示游戏结束画面
                System.out.println("游戏结束！最终得分: " + score);
            }
        }
    }
}