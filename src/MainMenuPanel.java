import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import java.io.File;
import java.io.IOException;
import java.awt.image.BufferedImage;

public class MainMenuPanel extends JPanel {

    private GameMainFrame mainFrame;
    private JLabel scoreLabel;

    // 【*** 新增：将组件提升为类成员 ***】
    private JButton donaldButton;
    private JLabel duck1, duck2, duck3;
    private ChatBubblePanel chatBubble;

    // 【*** 新增：常量 ***】
    private static final int DONALD_WIDTH = 200;
    private static final int DONALD_HEIGHT = 200;
    private static final int DUCK_SIZE = 80;
    private static final int DUCK_Y = 440;

    public MainMenuPanel(GameMainFrame frame) {
        this.mainFrame = frame;
        setLayout(null);

        // --- 最高分显示 ---
        scoreLabel = new JLabel();
        scoreLabel.setFont(new Font("宋体", Font.BOLD, 24));
        scoreLabel.setForeground(Color.YELLOW);
        scoreLabel.setBounds(20, 20, 300, 30);
        updateScoreDisplay(mainFrame.getHighScore());
        add(scoreLabel);

        // --- 唐老鸭按钮 ---
        // 【*** 修改 ***】
        // 1. 创建按钮
        this.donaldButton = new JButton();
        // 2. 设置样式和事件
        donaldButton.setBorderPainted(false);
        donaldButton.setContentAreaFilled(false);
        donaldButton.setFocusPainted(false);
        donaldButton.setOpaque(false);
        donaldButton.setBounds(300, 200, DONALD_WIDTH, DONALD_HEIGHT);
        donaldButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showGameOptions();
            }
        });
        add(donaldButton);

        // --- 换装按钮 ---
        // (这部分代码保持不变)
        ImageIcon originalClosetOffIcon = new ImageIcon("icons/closet_off.png");
        ImageIcon originalClosetOnIcon = new ImageIcon("icons/closet_on.png");
        if (originalClosetOffIcon.getIconWidth() == -1 || originalClosetOnIcon.getIconWidth() == -1) {
            JOptionPane.showMessageDialog(frame, "警告: 'icons/closet_...' 图片加载失败！\n换装按钮将不可用。", "图片错误", JOptionPane.WARNING_MESSAGE);
        } else {
            int closetWidth = 250;
            int closetHeight = 250;
            Image scaledClosetOff = originalClosetOffIcon.getImage().getScaledInstance(closetWidth, closetHeight, Image.SCALE_SMOOTH);
            ImageIcon closetOffIcon = new ImageIcon(scaledClosetOff);
            Image scaledClosetOn = originalClosetOnIcon.getImage().getScaledInstance(closetWidth, closetHeight, Image.SCALE_SMOOTH);
            ImageIcon closetOnIcon = new ImageIcon(scaledClosetOn);
            JButton closetButton = new JButton(closetOffIcon);
            closetButton.setRolloverIcon(closetOnIcon);
            closetButton.setBorderPainted(false);
            closetButton.setContentAreaFilled(false);
            closetButton.setFocusPainted(false);
            closetButton.setOpaque(false);
            closetButton.setBounds(30, 175, closetWidth, closetHeight);
            closetButton.addActionListener(e ->
                    mainFrame.showClosetDialog()
            );
            add(closetButton);
        }

        // --- 退出按钮 ---
        // (这部分代码保持不变)
        JButton exitButton = new JButton("退出");
        exitButton.setFont(new Font("宋体", Font.PLAIN, 16));
        exitButton.setBounds(680, 520, 100, 30);
        exitButton.addActionListener(e -> System.exit(0));
        add(exitButton);

        // --- 三只小鸭子 ---
        // 【*** 修改 ***】
        // 只创建 JLabel
        this.duck1 = new JLabel();
        this.duck1.setBounds(100, DUCK_Y, DUCK_SIZE, DUCK_SIZE);
        add(this.duck1);

        this.duck2 = new JLabel();
        this.duck2.setBounds(300, DUCK_Y, DUCK_SIZE, DUCK_SIZE);
        add(this.duck2);

        this.duck3 = new JLabel();
        this.duck3.setBounds(500, DUCK_Y, DUCK_SIZE, DUCK_SIZE);
        add(this.duck3);

        // --- AI 聊天气泡 ---
        chatBubble = new ChatBubblePanel();
        chatBubble.setBounds(480, 50, 300, 400);
        chatBubble.setVisible(false);
        add(chatBubble);

        // 【*** 关键修复 ***】
        // 在构造函数末尾调用一次，此时 duck1, duck2, duck3 都已初始化
        updateDonaldImages();
    }

    // (updateScoreDisplay 保持不变)
    public void updateScoreDisplay(int newHighScore) {
        scoreLabel.setText("最高分数: " + newHighScore);
    }

    // 【*** 新增：动态更新图片的核心方法 ***】
    public void updateDonaldImages() {
        // 1. 从 MainFrame 获取当前外观
        int[] appearance = mainFrame.getDonaldAppearance();

        // 2. 根据外观构建图片路径
        String donaldPath = getImagePath("donald", appearance);
        String duck1Path = getImagePath("duck1", appearance);
        String duck2Path = getImagePath("duck2", appearance);
        String duck3Path = getImagePath("duck3", appearance);

        // 3. 加载并设置新图标 (使用带回退的加载方法)
        ImageIcon donaldIcon = createScaledIcon(donaldPath, DONALD_WIDTH, DONALD_HEIGHT, "icons/donald.png");
        this.donaldButton.setIcon(donaldIcon);

        ImageIcon duck1Icon = createScaledIcon(duck1Path, DUCK_SIZE, DUCK_SIZE, "icons/duck1.png");
        this.duck1.setIcon(duck1Icon); // <--- 此时 this.duck1 不是 null

        ImageIcon duck2Icon = createScaledIcon(duck2Path, DUCK_SIZE, DUCK_SIZE, "icons/duck2.png");
        this.duck2.setIcon(duck2Icon);

        ImageIcon duck3Icon = createScaledIcon(duck3Path, DUCK_SIZE, DUCK_SIZE, "icons/duck3.png");
        this.duck3.setIcon(duck3Icon);

        // 4. 重绘
        this.repaint();
    }

    // 【*** 新增：图片路径生成器 ***】
    /**
     * 根据四元组生成图片路径
     * @param baseName "donald", "duck1", "duck2", "duck3"
     * @param appearance 四元组
     * @return 最终的图片路径, e.g., "icons/donald_4101.png"
     */
    private String getImagePath(String baseName, int[] appearance) {
        // 如果衣柜ID是0 (默认状态)，则返回基础图片
        if (appearance[0] == 0) {
            return "icons/" + baseName + ".png";
        }

        // 否则, 构建组合路径
        // 格式: icons/baseName_C H C G.png
        // 例如: icons/donald_4101.png
        return String.format("icons/%s_%d%d%d%d.png",
                baseName,
                appearance[0], // Closet ID
                appearance[1], // Hat
                appearance[2], // Clothes
                appearance[3]  // Glasses
        );
    }

    // 【*** 新增：健壮的图片加载器 ***】
    /**
     * 创建一个缩放后的 ImageIcon，如果路径无效，则使用回退路径
     * @param path 尝试加载的路径
     * @param width 目标宽度
     * @param height 目标高度
     * @param fallbackPath 如果主路径失败，加载这个路径
     * @return 一个 ImageIcon
     */
    private ImageIcon createScaledIcon(String path, int width, int height, String fallbackPath) {
        ImageIcon originalIcon = new ImageIcon(path);

        // 检查图片是否加载失败
        if (originalIcon.getIconWidth() == -1) {
            System.err.println("警告: 无法加载图片 '" + path + "'. 正在使用回退图片 '" + fallbackPath + "'");
            originalIcon = new ImageIcon(fallbackPath);

            // 如果回退图片也失败了
            if (originalIcon.getIconWidth() == -1) {
                System.err.println("致命错误: 回退图片 '" + fallbackPath + "' 也无法加载！");
                // 返回一个空白图片
                return new ImageIcon(new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB));
            }
        }

        Image scaledImage = originalIcon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(scaledImage);
    }

    // --- 游戏选项面板 ---
    // (这部分代码保持不变)
    private void showGameOptions() {
        String[] options = {"红包雨", "统计代码量", "AI问答"};
        int choice = JOptionPane.showOptionDialog(
                mainFrame, "你想玩什么？", "游戏选项",
                JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
                null, options, options[0]);

        switch (choice) {
            case 0: mainFrame.switchToPanel(GameMainFrame.RED_ENVELOPE_PANEL); break;
            case 1: mainFrame.switchToPanel(GameMainFrame.CODE_COUNT_PANEL); break;
            case 2:
                chatBubble.setVisible(true);
                setComponentZOrder(chatBubble, 0);
                repaint();
                break;
            default: break;
        }
    }

    // --- 绘制背景 ---
    // (这部分代码保持不变)
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        ImageIcon bgIcon = new ImageIcon("icons/mickey.jpg");
        Image bgImage = bgIcon.getImage();
        g.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this);
    }
}