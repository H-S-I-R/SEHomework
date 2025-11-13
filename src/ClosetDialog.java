import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.image.BufferedImage;

public class ClosetDialog extends JDialog {

    private GameMainFrame mainFrame;

    // (字段声明保持不变)
    private JButton plainClosetButton, ordinaryClosetButton, advancedClosetButton, luxuryClosetButton;
    private JLabel plainLabel, ordinaryLabel, advancedLabel, luxuryLabel;
    private static final int PLAIN_SCORE = 300;
    private static final int ORDINARY_SCORE = 400;
    private static final int ADVANCED_SCORE = 500;
    private static final int LUXURY_SCORE = 600;
    private static final String PLAIN_PATH = "icons/plain_closet.png";
    private static final String ORDINARY_PATH = "icons/ordinary_closet.png";
    private static final String ADVANCED_PATH = "icons/advanced_closet.png";
    private static final String LUXURY_PATH = "icons/luxury_closet.png";
    private ImageIcon plainScaled, plainHover, plainDark;
    private ImageIcon ordinaryScaled, ordinaryHover, ordinaryDark;
    private ImageIcon advancedScaled, advancedHover, advancedDark;
    private ImageIcon luxuryScaled, luxuryHover, luxuryDark;
    private static final int IMG_WIDTH = 150;
    private static final int IMG_HEIGHT = 150;
    private static final int HOVER_WIDTH = 160;
    private static final int HOVER_HEIGHT = 160;


    // (构造函数, loadAllIcons, initLayout, createClosetDisplay 保持不变)
    public ClosetDialog(GameMainFrame frame) {
        super(frame, "衣柜间", true);
        this.mainFrame = frame;
        loadAllIcons();
        initLayout();
        this.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                updateButtonStates();
            }
        });
        setSize(700, 500);
        setLocationRelativeTo(frame);
    }

    private void loadAllIcons() {
        plainScaled = createScaledIcon(PLAIN_PATH, IMG_WIDTH, IMG_HEIGHT);
        plainHover = createScaledIcon(PLAIN_PATH, HOVER_WIDTH, HOVER_HEIGHT);
        plainDark = createDarkenedIcon(plainScaled);
        ordinaryScaled = createScaledIcon(ORDINARY_PATH, IMG_WIDTH, IMG_HEIGHT);
        ordinaryHover = createScaledIcon(ORDINARY_PATH, HOVER_WIDTH, HOVER_HEIGHT);
        ordinaryDark = createDarkenedIcon(ordinaryScaled);
        advancedScaled = createScaledIcon(ADVANCED_PATH, IMG_WIDTH, IMG_HEIGHT);
        advancedHover = createScaledIcon(ADVANCED_PATH, HOVER_WIDTH, HOVER_HEIGHT);
        advancedDark = createDarkenedIcon(advancedScaled);
        luxuryScaled = createScaledIcon(LUXURY_PATH, IMG_WIDTH, IMG_HEIGHT);
        luxuryHover = createScaledIcon(LUXURY_PATH, HOVER_WIDTH, HOVER_HEIGHT);
        luxuryDark = createDarkenedIcon(luxuryScaled);
    }

    private void initLayout() {
        JPanel contentPanel = new JPanel(new BorderLayout(10, 10)) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon bgIcon = new ImageIcon("icons/mickey.jpg");
                Image bgImage = bgIcon.getImage();
                g.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this);
            }
        };
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JPanel closetGridPanel = new JPanel(new GridLayout(2, 2, 30, 30));
        closetGridPanel.setOpaque(false);
        plainClosetButton = new JButton();
        plainLabel = new JLabel();
        JPanel plainPanel = createClosetDisplay(plainClosetButton, plainLabel);
        plainClosetButton.addActionListener(e -> showDressingOptions("简陋衣柜"));
        ordinaryClosetButton = new JButton();
        ordinaryLabel = new JLabel();
        JPanel ordinaryPanel = createClosetDisplay(ordinaryClosetButton, ordinaryLabel);
        ordinaryClosetButton.addActionListener(e -> showDressingOptions("普通衣柜"));
        advancedClosetButton = new JButton();
        advancedLabel = new JLabel();
        JPanel advancedPanel = createClosetDisplay(advancedClosetButton, advancedLabel);
        advancedClosetButton.addActionListener(e -> showDressingOptions("高级衣柜"));
        luxuryClosetButton = new JButton();
        luxuryLabel = new JLabel();
        JPanel luxuryPanel = createClosetDisplay(luxuryClosetButton, luxuryLabel);
        luxuryClosetButton.addActionListener(e -> showDressingOptions("豪华衣柜"));
        closetGridPanel.add(plainPanel);
        closetGridPanel.add(ordinaryPanel);
        closetGridPanel.add(advancedPanel);
        closetGridPanel.add(luxuryPanel);
        contentPanel.add(closetGridPanel, BorderLayout.CENTER);
        JButton backButton = new JButton("返回主菜单");
        backButton.setFont(new Font("宋体", Font.PLAIN, 16));
        backButton.addActionListener(e -> setVisible(false));
        JPanel southPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        southPanel.setOpaque(false);
        southPanel.add(backButton);
        contentPanel.add(southPanel, BorderLayout.SOUTH);
        setContentPane(contentPanel);
    }

    private JPanel createClosetDisplay(JButton button, JLabel label) {
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        button.setOpaque(false);
        label.setFont(new Font("宋体", Font.BOLD, 14));
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setForeground(Color.WHITE);
        JPanel panel = new JPanel(new BorderLayout(0, 5));
        panel.add(button, BorderLayout.CENTER);
        panel.add(label, BorderLayout.SOUTH);
        panel.setOpaque(false);
        return panel;
    }

    // (updateButtonStates 和 updateSingleButton 保持不变)
    private void updateButtonStates() {
        int currentScores = mainFrame.getHighScore();
        updateSingleButton(plainClosetButton, plainLabel, "简陋衣柜", PLAIN_SCORE, currentScores,
                plainScaled, plainHover, plainDark);
        updateSingleButton(ordinaryClosetButton, ordinaryLabel, "普通衣柜", ORDINARY_SCORE, currentScores,
                ordinaryScaled, ordinaryHover, ordinaryDark);
        updateSingleButton(advancedClosetButton, advancedLabel, "高级衣柜", ADVANCED_SCORE, currentScores,
                advancedScaled, advancedHover, advancedDark);
        updateSingleButton(luxuryClosetButton, luxuryLabel, "豪华衣柜", LUXURY_SCORE, currentScores,
                luxuryScaled, luxuryHover, luxuryDark);
    }

    private void updateSingleButton(JButton button, JLabel label, String name, int unlockScore, int currentScores,
                                    ImageIcon scaledIcon, ImageIcon hoverIcon, ImageIcon darkIcon) {
        String labelText = String.format("<html><center>%s<br>解锁分数: %d</center></html>", name, unlockScore);
        label.setText(labelText);
        if (currentScores >= unlockScore) {
            button.setEnabled(true);
            button.setIcon(scaledIcon);
            button.setRolloverIcon(hoverIcon);
            label.setForeground(Color.WHITE);
        } else {
            button.setEnabled(false);
            button.setIcon(darkIcon);
            button.setRolloverIcon(null);
            label.setForeground(Color.GRAY);
        }
    }


    // 【*** 核心修改 ***】
    /**
     * 显示一个带有多选框的换装面板
     * @param closetName 衣柜名称
     */
    private void showDressingOptions(String closetName) {

        // 1. 获取当前的外观状态，以便设置多选框的默认值
        int[] currentAppearance = mainFrame.getDonaldAppearance();

        // 2. 创建自定义面板和多选框
        JPanel optionsPanel = new JPanel(new GridLayout(3, 1, 5, 5));
        optionsPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JCheckBox hatBox = new JCheckBox("戴帽子 (Hat)");
        // 只有当衣柜ID匹配时，才加载之前的选择
        if (currentAppearance[0] == getClosetId(closetName)) {
            hatBox.setSelected(currentAppearance[1] == 1);
        }

        JCheckBox clothesBox = new JCheckBox("换衣服 (Clothes)");
        if (currentAppearance[0] == getClosetId(closetName)) {
            clothesBox.setSelected(currentAppearance[2] == 1);
        }

        JCheckBox glassesBox = new JCheckBox("戴墨镜 (Glasses)");
        if (currentAppearance[0] == getClosetId(closetName)) {
            glassesBox.setSelected(currentAppearance[3] == 1);
        }

        optionsPanel.add(hatBox);
        optionsPanel.add(clothesBox);
        optionsPanel.add(glassesBox);

        // 3. 显示 JOptionPane
        int result = JOptionPane.showConfirmDialog(
                this,
                optionsPanel,
                String.format("你打开了【%s】", closetName),
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        // 4. 如果用户点击 "OK"
        if (result == JOptionPane.OK_OPTION) {
            // 5. 构建四元组
            int[] newAppearance = new int[4];

            // 元素 0: 衣柜 ID
            newAppearance[0] = getClosetId(closetName);

            // 元素 1: 戴帽子
            newAppearance[1] = hatBox.isSelected() ? 1 : 0;

            // 元素 2: 换衣服
            newAppearance[2] = clothesBox.isSelected() ? 1 : 0;

            // 元素 3: 戴墨镜
            newAppearance[3] = glassesBox.isSelected() ? 1 : 0;

            // 6. 将四元组传递给 GameMainFrame
            mainFrame.setDonaldAppearance(newAppearance);

            // 7. 关闭衣柜对话框
            setVisible(false);
        }
    }

    /**
     * 辅助方法：将衣柜名称映射到 ID
     */
    private int getClosetId(String closetName) {
        switch (closetName) {
            case "简陋衣柜": return 1;
            case "普通衣柜": return 2;
            case "高级衣柜": return 3;
            case "豪华衣柜": return 4;
            default: return 0;
        }
    }

    // --- 图像处理辅助方法 --- (保持不变)
    private ImageIcon createScaledIcon(String path, int width, int height) {
        ImageIcon originalIcon = new ImageIcon(path);
        if (originalIcon.getIconWidth() == -1) {
            System.err.println("错误: 无法加载衣柜图片: " + path);
            return new ImageIcon(new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB));
        }
        Image scaledImage = originalIcon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(scaledImage);
    }

    private ImageIcon createDarkenedIcon(ImageIcon icon) {
        if (icon == null || icon.getIconWidth() == -1) { return icon; }
        int w = icon.getIconWidth();
        int h = icon.getIconHeight();
        BufferedImage bimg = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = bimg.createGraphics();
        g2.drawImage(icon.getImage(), 0, 0, null);
        g2.setColor(new Color(0, 0, 0, 100));
        g2.fillRect(0, 0, w, h);
        g2.dispose();
        return new ImageIcon(bimg);
    }
}