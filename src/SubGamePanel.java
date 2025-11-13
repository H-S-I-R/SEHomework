import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// 导入 HongBaoGame 包中的所有相关类

public class SubGamePanel extends JPanel {

    private GameMainFrame mainFrame;
    private String title;
    private HongBaoGame hongBaoGame;

    public SubGamePanel(String gameTitle, GameMainFrame frame) {
        this.mainFrame = frame;
        this.title = gameTitle;

        // 使用 BorderLayout
        setLayout(new BorderLayout());

        // --- 顶部面板（包含标题和后退按钮）---
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(240, 240, 240)); // 给个背景色

        // 标题
        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("宋体", Font.BOLD, 32));
        topPanel.add(titleLabel, BorderLayout.CENTER);

        // 后退按钮
        JButton backButton = new JButton("返回主菜单");
        backButton.setFont(new Font("宋体", Font.PLAIN, 16));
        backButton.addActionListener(e -> {
            // 停止游戏
            if (hongBaoGame != null) {
                hongBaoGame.stopGame();
            }
            // 切换回主菜单
            mainFrame.switchToPanel(GameMainFrame.MENU_PANEL);
        });

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.setOpaque(false); // 透明
        buttonPanel.add(backButton);
        topPanel.add(buttonPanel, BorderLayout.WEST);

        add(topPanel, BorderLayout.NORTH);

        // --- 根据游戏标题加载不同的游戏内容 ---
        if ("红包雨游戏".equals(gameTitle)) {
            loadHongBaoGame();
        } else if ("统计代码量".equals(gameTitle)) {
            loadCodeCountGame();
        }
    }

    /**
     * 加载红包雨游戏
     */
    private void loadHongBaoGame() {
        // 【*** 核心 bug 修复 ***】
        // 之前: new HongBaoGame(this) <- 错误, this 是 SubGamePanel
        // 修正: new HongBaoGame(this.mainFrame) <- 正确, 传递 GameMainFrame
        hongBaoGame = new HongBaoGame(this.mainFrame);

        // 控制按钮面板
        JPanel controlPanel = new JPanel();
        controlPanel.setBackground(new Color(220, 220, 220)); // 给个背景色
        JButton startButton = new JButton("开始游戏");
        JButton resetButton = new JButton("重新开始");

        startButton.addActionListener(e -> {
            hongBaoGame.startGame();
            hongBaoGame.requestFocusInWindow(); // 开始游戏时请求焦点
        });

        resetButton.addActionListener(e -> {
            hongBaoGame.resetGame();
            hongBaoGame.requestFocusInWindow(); // 重置游戏时请求焦点
        });

        controlPanel.add(startButton);
        controlPanel.add(resetButton);

        // 主游戏面板
        JPanel gameContainer = new JPanel(new BorderLayout());
        gameContainer.add(hongBaoGame, BorderLayout.CENTER);
        gameContainer.add(controlPanel, BorderLayout.SOUTH);

        add(gameContainer, BorderLayout.CENTER);

        // 确保游戏能够接收键盘事件
        hongBaoGame.setFocusable(true);

        // 添加鼠标监听器，点击游戏区域时自动获取焦点
        hongBaoGame.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                hongBaoGame.requestFocusInWindow();
            }
        });
    }

    /**
     * 加载统计代码量游戏
     */
    private void loadCodeCountGame() {
        JPanel codeCountPanel = new JPanel(new BorderLayout());

        JLabel infoLabel = new JLabel("统计代码量功能", SwingConstants.CENTER);
        infoLabel.setFont(new Font("宋体", Font.PLAIN, 24));
        codeCountPanel.add(infoLabel, BorderLayout.CENTER);

        // 添加启动外部程序的按钮
        JButton startButton = new JButton("启动代码统计工具");
        startButton.setFont(new Font("宋体", Font.PLAIN, 16));
        startButton.addActionListener(e -> startCodeAnalyzer());

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(startButton);
        codeCountPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(codeCountPanel, BorderLayout.CENTER);
    }

    /**
     * 启动代码统计工具
     */
    private void startCodeAnalyzer() {
        try {
            java.io.File exeFile = new java.io.File("tools/code_analyzer_gui.exe");
            if (!exeFile.exists()) {
                exeFile = new java.io.File("code_analyzer_gui.exe");
            }
            if (exeFile.exists() && !exeFile.isDirectory()) {
                ProcessBuilder pb = new ProcessBuilder(exeFile.getAbsolutePath());
                pb.directory(exeFile.getParentFile());
                pb.start();
            } else {
                JOptionPane.showMessageDialog(mainFrame,
                        "未找到 'code_analyzer_gui.exe'。\n" +
                                "请确保它位于程序根目录, 或 'tools' 文件夹中。",
                        "启动失败",
                        JOptionPane.ERROR_MESSAGE);
            }
        } catch (java.io.IOException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(mainFrame,
                    "启动 'code_analyzer_gui.exe' 时发生错误。\n" +
                            "错误信息: " + ex.getMessage(),
                    "启动失败",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * 当面板显示时自动请求焦点
     */
    @Override
    public void addNotify() {
        super.addNotify();
        if (hongBaoGame != null) {
            // 使用 SwingUtilities.invokeLater 确保在EDT中执行
            SwingUtilities.invokeLater(() -> {
                hongBaoGame.requestFocusInWindow();
            });
        }
    }

    /**
     * 当面板变为可见时自动请求焦点
     */
    @Override
    public void setVisible(boolean visible) {
        super.setVisible(visible);
        if (visible && hongBaoGame != null) {
            SwingUtilities.invokeLater(() -> {
                hongBaoGame.requestFocusInWindow();
            });
        }
    }
}