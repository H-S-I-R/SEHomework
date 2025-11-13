import javax.swing.*;
import java.awt.*;

public class GameMainFrame extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private int highScore = 0;
    private MainMenuPanel menuPanel; // 已经持有
    private ClosetDialog closetDialog;

    // 【*** 新增 ***】
    // 存储唐老鸭的外观状态
    // 格式: {ClosetID, Hat, Clothes, Glasses}
    // 默认: 0 = 无衣柜, 0 = 无帽子, 0 = 无衣服, 0 = 无墨镜
    private int[] donaldAppearance = {0, 0, 0, 0};

    public static final String MENU_PANEL = "MENU";
    public static final String RED_ENVELOPE_PANEL = "GAME_RED_ENVELOPE";
    public static final String CODE_COUNT_PANEL = "GAME_CODE_COUNT";

    public GameMainFrame() {
        setTitle("米奇不妙屋");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // (构造函数其余部分保持不变)
        this.menuPanel = new MainMenuPanel(this);
        SubGamePanel redEnvelopeGame = new SubGamePanel("红包雨游戏", this);
        SubGamePanel codeCountGame = new SubGamePanel("统计代码量", this);

        mainPanel.add(this.menuPanel, MENU_PANEL);
        mainPanel.add(redEnvelopeGame, RED_ENVELOPE_PANEL);
        mainPanel.add(codeCountGame, CODE_COUNT_PANEL);

        add(mainPanel);
        cardLayout.show(mainPanel, MENU_PANEL);
    }

    // (switchToPanel 保持不变)
    public void switchToPanel(String panelName) {
        cardLayout.show(mainPanel, panelName);
    }

    // (showClosetDialog 保持不变)
    public void showClosetDialog() {
        if (closetDialog == null) {
            closetDialog = new ClosetDialog(this);
        }
        closetDialog.setVisible(true);
    }

    // (setScores 保持不变)
    public void setScores(int newScore) {
        if (newScore > this.highScore) {
            this.highScore = newScore;
            System.out.println("恭喜！新的最高分: " + this.highScore);
            if (menuPanel != null) {
                menuPanel.updateScoreDisplay(this.highScore);
            }
        } else {
            System.out.println("本局得分: " + newScore + " (未超过最高分: " + this.highScore + ")");
        }
    }

    // (getHighScore 保持不变)
    public int getHighScore() {
        return this.highScore;
    }

    // (addScore 保持不变)
    public void addScore(int amount) {
        int newTestScore = this.highScore + amount;
        setScores(newTestScore);
    }

    // 【*** 新增：外观状态的 Setter ***】
    /**
     * 由 ClosetDialog 调用，用于设置唐老鸭的新外观
     * @param appearance 四元组 {closet, hat, clothes, glasses}
     */
    public void setDonaldAppearance(int[] appearance) {
        this.donaldAppearance = appearance;
        System.out.println("外观已更新: " + java.util.Arrays.toString(appearance));

        // 通知主菜单面板更新图片
        if (menuPanel != null) {
            menuPanel.updateDonaldImages();
        }
    }

    // 【*** 新增：外观状态的 Getter ***】
    /**
     * 由 MainMenuPanel 调用，用于获取当前外观
     */
    public int[] getDonaldAppearance() {
        return this.donaldAppearance;
    }

    public static void main(String[] args) {
        // (main 方法保持不变)
        SwingUtilities.invokeLater(() -> {
            GameMainFrame frame = new GameMainFrame();
            frame.setVisible(true);
        });
    }
}