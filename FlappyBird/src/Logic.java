import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;

public class Logic implements ActionListener, KeyListener {
    int frameWidth = 360; int frameHeight = 640;

    int playerStartPosX = frameWidth / 2;
    int playerStartPosY = frameHeight / 2;
    int playerWidth = 34;
    int playerHeight = 24;

    int pipeStartPosX = frameWidth;
    int pipeStartPosY = 0;
    int pipeWidth = 64;
    int pipeHeight = 512;

    View view;
    Image birdImage;
    Player player;

    Image lowerPipeImage;
    Image upperPipeImage;
    ArrayList<Pipe> pipes;

    Timer gameLoop;
    Timer pipesCooldown;
    int gravity = 1;

    int pipeVelocityX = -2;

    private App app;

    private int score = 0;
    private int highScore = 0;

    private boolean gameOver = false;
    private boolean gameStarted = false;

    private JLabel scoreLabel;
    private JLabel highScoreLabel;

    public Logic(){
        birdImage = new ImageIcon(getClass().getResource("assets/bird.png")).getImage();
        player = new Player(playerStartPosX, playerStartPosY, playerWidth, playerHeight, birdImage);

        lowerPipeImage = new ImageIcon(getClass().getResource("assets/lowerPipe.png")).getImage();
        upperPipeImage = new ImageIcon(getClass().getResource("assets/upperPipe.png")).getImage();
        pipes = new ArrayList<Pipe>();

        pipesCooldown = new Timer(1500, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                placePipes();
            }
        });
//        pipesCooldown.start();

        gameLoop = new Timer(1000/60, this);
        gameLoop.start();
    }

    public void setApp(App app) {
        this.app = app;
    }

    public void setView(View view){
        this.view = view;
    }

    public void setScoreLabel(JLabel scoreLabel){
        this.scoreLabel = scoreLabel;
    }

    public void setHighScoreLabel(JLabel highScoreLabel){
        this.highScoreLabel = highScoreLabel;
    }

    public Player getPlayer(){
        return player;
    }

    public  ArrayList<Pipe> getPipes() {
        return pipes;
    }


    public boolean isGameOver() {
        return gameOver;
    }

    public boolean isGameStarted() {
        return gameStarted;
    }

    public void placePipes(){
        int randomPosY = (int) (pipeStartPosY - pipeHeight / 4 - Math.random() * (pipeHeight / 2));

        int openingSpace = frameHeight / 4;

        Pipe upperPipe = new Pipe(pipeStartPosX, randomPosY, pipeWidth, pipeHeight, upperPipeImage);
        pipes.add(upperPipe);

        Pipe lowerPipe = new Pipe(pipeStartPosX, (randomPosY + openingSpace + pipeHeight), pipeWidth, pipeHeight, lowerPipeImage);
        pipes.add(lowerPipe);

    }

    public void move(){
        player.setVelocityY((player.getVelocityY() + gravity));
        player.setPosY(player.getPosY() + player.getVelocityY());
        player.setPosY(Math.max(player.getPosY(), 0));

        for (int i = 0; i < pipes.size(); i++){
            Pipe pipe = pipes.get(i);
            pipe.setPosX(pipe.getPosX() + pipeVelocityX);
        }
    }
    @Override
    public void actionPerformed(ActionEvent e){

        if (!gameStarted) {
            // Belum mulai, jangan gerakin apapun
            return;
        }

        move();
        if (view != null){
            view.repaint();
        }

        for (Pipe pipe : pipes) {
            if (player.getBounds().intersects(pipe.getBounds())) {
                gameOver = true;
            }
            if (!pipe.isPassed() && pipe.getPosX() + pipe.getWidth() < player.getPosX()) {
                pipe.setPassed(true);
                if (pipe.getPosY() < 0){
                    increaseScore();
                }

            }

        }

        if (player.getPosY() + player.getHeight() >= view.getHeight()) {
            gameOver = true;
        }

        if (gameOver) {
            stopGame();
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {}
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE){
            if (!gameStarted) {
                gameStarted = true;
                pipesCooldown.start(); // mulai spawn pipa
            }
            player.setVelocityY(-10);
        }
        if (e.getKeyCode() == KeyEvent.VK_R && gameOver) {
            restartGame();
        }
        if (e.getKeyCode() == KeyEvent.VK_M) {
            if (app != null){
                app.showMainMenu();
            }

        }
    }
    public void keyReleased(KeyEvent e) {}

    public int getHighScore() {
        return highScore;
    }

    public int getScore() {
        return score;
    }

    public void increaseScore() {
        score++;
        if (score > highScore) {
            highScore = score;
        }

        if (scoreLabel != null){
            scoreLabel.setText("Score: " + score);
        }

        if (highScoreLabel != null){
            highScoreLabel.setText(("Highest: " + highScore));
        }
    }

    private void stopGame() {
        pipesCooldown.stop();
        gameLoop.stop();
        player.setVelocityY(0);
    }

    private void restartGame() {
        // Reset player ke posisi awal
        player.setPosX(playerStartPosX);
        player.setPosY(playerStartPosY);
        player.setVelocityY(0);

        // Hapus semua pipa
        pipes.clear();

        // Reset skor
        score = 0;

        // Reset state
        gameOver = false;

        // Mulai lagi timer
        pipesCooldown.restart();
        gameLoop.restart();

        if (scoreLabel != null){
            scoreLabel.setText("Score: " + score);
        }
    }
}