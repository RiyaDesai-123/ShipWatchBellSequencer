import javax.swing.*;
import java.awt.*;

public class ShipWatchBellSequencer extends JFrame {
    private String[] watches = {"First Watch (20:00 - 00:00)", "Middle Watch (00:00 - 04:00)", "Morning Watch (04:00 - 08:00)"};
    private JComboBox<String> watchBox;
    private JLabel bellLabel;
    private JLabel statusLabel;

    public ShipWatchBellSequencer() {
        setTitle("Ship Watch Bell Sequencer [Java Swing]");
        setSize(840, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        getContentPane().setBackground(new Color(240, 244, 248));
        setLayout(new BorderLayout());

        buildUI();
        updateSequence();
    }

    private void buildUI() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(240, 244, 248));
        header.setBorder(BorderFactory.createEmptyBorder(16, 20, 10, 20));

        JLabel title = new JLabel("Ship Watch Bell Sequencer");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(new Color(30, 41, 59));

        JLabel subtitle = new JLabel("Select traditional naval watch periods to display preset ship bell strike patterns.");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitle.setForeground(new Color(100, 116, 139));

        JPanel box = new JPanel(new GridLayout(2, 1, 0, 2));
        box.setBackground(new Color(240, 244, 248));
        box.add(title);
        box.add(subtitle);
        header.add(box, BorderLayout.WEST);
        add(header, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(3, 1, 12, 12));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(203, 213, 225), 1),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        watchBox = new JComboBox<>(watches);
        watchBox.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        watchBox.addActionListener(e -> updateSequence());

        JPanel selBox = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        selBox.setBackground(Color.WHITE);
        selBox.add(new JLabel("Select Watch Period:"));
        selBox.add(watchBox);
        panel.add(selBox);

        bellLabel = new JLabel("Bell Pattern: Ding-Ding, Ding-Ding (4 Strikes)", JLabel.CENTER);
        bellLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        bellLabel.setForeground(new Color(30, 41, 59));
        panel.add(bellLabel);

        statusLabel = new JLabel("Status: Ready for watch bell sequence playback.", JLabel.CENTER);
        statusLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        statusLabel.setForeground(new Color(59, 130, 246));
        panel.add(statusLabel);

        add(panel, BorderLayout.CENTER);
    }

    private void updateSequence() {
        int idx = watchBox.getSelectedIndex();
        if (idx == 0) {
            bellLabel.setText("Bell Pattern: Ding-Ding, Ding-Ding (4 Strikes)");
        } else if (idx == 1) {
            bellLabel.setText("Bell Pattern: Ding (1 Strike)");
        } else {
            bellLabel.setText("Bell Pattern: Ding-Ding, Ding (3 Strikes)");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ShipWatchBellSequencer().setVisible(true));
    }
}
