import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.RoundRectangle2D;

/**
 * 一个自包含的聊天气泡面板。
 * 它负责绘制自己的圆角背景，并处理所有聊天逻辑。
 */
public class ChatBubblePanel extends JPanel {

    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;

    public ChatBubblePanel() {
        // 1. 基础设置
        // 关键：面板本身透明，我们自己画背景
        setOpaque(false);
        setLayout(new BorderLayout(5, 5)); // 内部使用BorderLayout
        // 留出内边距，给气泡的圆角和顶部的关闭按钮留出空间
        setBorder(new EmptyBorder(20, 10, 10, 10));

        // --- 2. 顶部面板 (标题和关闭按钮) ---
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false); // 顶部面板也透明

        JLabel titleLabel = new JLabel("与唐老鸭AI对话");
        titleLabel.setFont(new Font("宋体", Font.BOLD, 16));
        titleLabel.setForeground(Color.BLACK); // 标题颜色

        JButton closeButton = new JButton("X"); // 一个简单的关闭按钮
        closeButton.setFont(new Font("Arial", Font.BOLD, 12));
        closeButton.setMargin(new Insets(2, 4, 2, 4)); // 让按钮更紧凑

        // 【核心】点击关闭按钮时，隐藏这个气泡面板
        closeButton.addActionListener(e -> setVisible(false));

        topPanel.add(titleLabel, BorderLayout.CENTER);
        topPanel.add(closeButton, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH); // 顶部面板放在最上面

        // --- 3. 中间聊天记录 (和 AiQaPanel 一样) ---
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("宋体", Font.PLAIN, 14));
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        chatArea.append("你好！我是唐老鸭AI。你有什么问题吗？\n\n");
        JScrollPane scrollPane = new JScrollPane(chatArea);
        add(scrollPane, BorderLayout.CENTER);

        // --- 4. 底部输入面板 (和 AiQaPanel 一样) ---
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setOpaque(false); // 底部面板也透明

        inputField = new JTextField();
        inputField.setFont(new Font("宋体", Font.PLAIN, 14));

        sendButton = new JButton("发送");
        sendButton.setFont(new Font("宋体", Font.PLAIN, 14));

        bottomPanel.add(inputField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);
        add(bottomPanel, BorderLayout.SOUTH);

        // --- 5. 事件监听器 (和 AiQaPanel 一样) ---
        ActionListener sendListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleUserInput();
            }
        };
        sendButton.addActionListener(sendListener);
        inputField.addActionListener(sendListener);
    }

    /**
     * 处理用户输入 (从 AiQaPanel 移动过来)
     */
    private void handleUserInput() {
        String question = inputField.getText().trim();
        if (question.isEmpty()) {
            return; // 不发送空消息
        }
        chatArea.append("你: " + question + "\n");
        inputField.setText("");
        String response = getAiResponse(question);
        chatArea.append("AI: " + response + "\n\n");
        chatArea.setCaretPosition(chatArea.getDocument().getLength());
        inputField.requestFocusInWindow(); // 让输入框重新获得焦点
    }

    /**
     * 简单的AI问答逻辑 (从 AiQaPanel 移动过来)
     */
    private String getAiResponse(String question) {
        // 为了简单匹配，我们都转为小写
        String q = question.toLowerCase();

        if (q.contains("你好") || q.contains("hi") || q.contains("hello")) {
            return "你好呀！很高兴见到你！嘎~";
        } else if (q.contains("你是谁")) {
            return "我是唐老鸭AI，米奇的朋友！";
        } else if (q.contains("米奇")) {
            return "米奇是我的好朋友！";
        } else if (q.contains("红包雨")) {
            return "那是一个很好玩的游戏，快去试试吧！";
        } else if (q.contains("统计代码")) {
            return "那是我的另一个功能，我可以帮你分析代码哦。";
        } else if (q.contains("再见") || q.contains("拜拜")) {
            return "再见啦！祝你有愉快的一天！";
        } else {
            return "嘎... 这个问题我还在学习中，换个问题试试？";
        }
    }

    // --- 6. (核心) 绘制气泡背景 ---
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // 气泡背景色 (半透明的浅灰色)
        g2d.setColor(new Color(240, 240, 240, 220));

        // 绘制圆角矩形
        // getWidth()-1 和 getHeight()-1 确保在边界内
        // 30, 30 是圆角的x和y半径
        g2d.fill(new RoundRectangle2D.Float(0, 0, getWidth() - 1, getHeight() - 1, 30, 30));

        // (可选) 绘制一个灰色的边框
        g2d.setColor(Color.GRAY);
        g2d.draw(new RoundRectangle2D.Float(0, 0, getWidth() - 1, getHeight() - 1, 30, 30));

        g2d.dispose();

        // 必须调用 super.paintComponent(g)
        // 否则子组件(按钮, 文本框等)不会被绘制
        super.paintComponent(g);
    }
}