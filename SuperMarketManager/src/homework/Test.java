package homework;


	import javax.swing.*;
	import java.awt.*;
	import java.util.Random;

	public class Test {
	    // 温馨提示文本库
	    private static final String[] TIPS = {
	            "保持好心情", "多喝水哦~", "早点休息", "保持微笑呀",
	            "愿所有烦恼都消失", "好好爱自己", "今天过得开心嘛", "别熬夜",
	            "明天都要元气满满呀","记得吃水果","天冷了，多穿衣服","梦想成真"
	            
	    };
	    // 颜色库（RGB值）
	    private static final Color[] COLORS = {
	            new Color(144, 238, 144), new Color(238, 230, 133),
	            new Color(219, 112, 147), new Color(173, 216, 230)
	    };
	    private static final Random RANDOM = new Random();

	    public static void main(String[] args) {
	        // 循环创建多个窗口
	        for (int i = 0; i < 78; i++) {
	            createTipWindow();
	        }
	    }

	    private static void createTipWindow() {
	        // 1. 创建窗口
	        JFrame frame = new JFrame("温馨提示");
	        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // 关闭时释放资源
	        frame.setUndecorated(true); // 去除窗口边框（可选，更贴近示例风格）
	        frame.setAlwaysOnTop(true); // 窗口置顶

	        // 2. 随机设置窗口大小、位置
	        int width = 200 + RANDOM.nextInt(100);
	        int height = 100 + RANDOM.nextInt(50);
	        frame.setSize(width, height);
	        int x = RANDOM.nextInt(800);
	        int y = RANDOM.nextInt(500);
	        frame.setLocation(x, y);

	        // 3. 随机选择提示文本和背景色
	        String tip = TIPS[RANDOM.nextInt(TIPS.length)];
	        Color bgColor = COLORS[RANDOM.nextInt(COLORS.length)];

	        // 4. 添加文本标签
	        JLabel label = new JLabel(tip, SwingConstants.CENTER);
	        label.setFont(new Font("微软雅黑", Font.PLAIN, 16));
	        label.setOpaque(true);
	        label.setBackground(bgColor);
	        label.setForeground(Color.BLACK);
	        label.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
	        frame.add(label);

	        // 5. 显示窗口
	        frame.setVisible(true);

	        // 6. 可选：设置窗口自动关闭（比如3秒后关闭）
	        Timer timer = new Timer(5000, e -> frame.dispose());
	        timer.setRepeats(false);
	        timer.start();

	        // 可选：窗口缓动移动效果（简单示例）
	        new Thread(() -> {
	            for (int i = 0; i < 50; i++) {
	                try {
	                    Thread.sleep(20);
	                } catch (InterruptedException ex) {
	                    ex.printStackTrace();
	                }
	                frame.setLocation(
	                        frame.getX() + RANDOM.nextInt(3) - 1,
	                        frame.getY() + RANDOM.nextInt(3) - 1
	                );
	            }
	        }).start();
	    }
	}

