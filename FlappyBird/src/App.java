import javax.swing.*;
import java.awt.*;

public class App {

    private JFrame frame;
    private CardLayout cardLayout;
    private JPanel mainPanel;

    private Logic logic;
    private View view;
    private MainMenu menuPanel;

    public App(){
        frame = new JFrame("Flappy Bird");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(360, 640);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        menuPanel = new MainMenu(this);

        logic = new Logic();
        logic.setApp(this);
        view = new View(logic);
        logic.setView(view);

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 5));
        topPanel.setBackground(Color.white);

        JLabel scoreLabel = new JLabel("Score : 0");
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 20));

        JLabel highScoreLabel = new JLabel("Highest : 0");
        highScoreLabel.setFont(new Font("Arial", Font.BOLD, 20));

        topPanel.add(scoreLabel);
        topPanel.add(highScoreLabel);

//        view.setScoreLabel(scoreLabel);
        logic.setScoreLabel(scoreLabel);
        logic.setHighScoreLabel(highScoreLabel);

        JPanel gamePanel = new JPanel(new BorderLayout());
        gamePanel.add(topPanel, BorderLayout.NORTH);
        gamePanel.add(view, BorderLayout.CENTER);

        mainPanel.add(menuPanel, "Menu");
        mainPanel.add(gamePanel, "Game");

        frame.add(mainPanel);
        frame.setVisible(true);
    }

    public void showMainMenu(){

        cardLayout.show(mainPanel, "Menu");

    }

    public void showGame(){
        cardLayout.show(mainPanel, "Game");
        view.requestFocusInWindow();
    }

    public static void main(String[] args){
        new App();
    }
}
