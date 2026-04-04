import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class AdvancedStopwatch {

    private static long startTime = 0;
    private static long elapsedTime = 0;
    private static boolean running = false;

    private static Timer timer;
    private static JLabel timeLabel;
    private static DefaultListModel<String> lapModel;

    public static void main(String[] args) {

        JFrame frame = new JFrame("Advanced Stopwatch");
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Time Display
        timeLabel = new JLabel("00:00:00.000", SwingConstants.CENTER);
        timeLabel.setFont(new Font("Consolas", Font.BOLD, 32));
        timeLabel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        frame.add(timeLabel, BorderLayout.NORTH);

        // Lap List
        lapModel = new DefaultListModel<>();
        JList<String> lapList = new JList<>(lapModel);
        JScrollPane scrollPane = new JScrollPane(lapList);
        frame.add(scrollPane, BorderLayout.CENTER);

        // Buttons
        JPanel panel = new JPanel(new GridLayout(1, 4, 10, 10));

        JButton startBtn = new JButton("Start");
        JButton stopBtn = new JButton("Stop");
        JButton resetBtn = new JButton("Reset");
        JButton lapBtn = new JButton("Lap");

        panel.add(startBtn);
        panel.add(stopBtn);
        panel.add(resetBtn);
        panel.add(lapBtn);

        frame.add(panel, BorderLayout.SOUTH);

        // Timer updates every 10ms
        timer = new Timer(10, e -> updateTime());

        // Button Actions
        startBtn.addActionListener(e -> {
            if (!running) {
                startTime = System.currentTimeMillis() - elapsedTime;
                timer.start();
                running = true;
            }
        });

        stopBtn.addActionListener(e -> {
            timer.stop();
            elapsedTime = System.currentTimeMillis() - startTime;
            running = false;
        });

        resetBtn.addActionListener(e -> {
            timer.stop();
            running = false;
            elapsedTime = 0;
            timeLabel.setText("00:00:00.000");
            lapModel.clear();
        });

        lapBtn.addActionListener(e -> {
            if (running) {
                lapModel.addElement("Lap " + (lapModel.size() + 1) + ": " + timeLabel.getText());
            }
        });

        frame.setVisible(true);
    }

    private static void updateTime() {
        long current = System.currentTimeMillis();
        long time = current - startTime;

        int hours = (int) (time / 3600000);
        int minutes = (int) (time % 3600000) / 60000;
        int seconds = (int) (time % 60000) / 1000;
        int millis = (int) (time % 1000);

        String formatted = String.format("%02d:%02d:%02d.%03d",
                hours, minutes, seconds, millis);

        timeLabel.setText(formatted);
    }
}
