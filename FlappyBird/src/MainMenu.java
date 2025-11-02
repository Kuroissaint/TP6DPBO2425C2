import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainMenu extends JPanel {
    JButton startButton;
    JButton exitButton;

    public MainMenu(App app) {
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(360, 240));
        setBackground(Color.green);

        JLabel titleLabel = new JLabel("FLAPPY BIRD", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 36));
        titleLabel.setForeground(Color.BLACK);
        add(titleLabel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(200, 80, 200, 80));

        JButton startButton = new JButton("Mulai Game");
        JButton exitButton = new JButton("Keluar");

        startButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                app.showGame();
            }
        });

        exitButton.addActionListener(e -> System.exit(0));
        buttonPanel.add(startButton);
        buttonPanel.add(exitButton);
        add(buttonPanel, BorderLayout.CENTER);
    }
}
