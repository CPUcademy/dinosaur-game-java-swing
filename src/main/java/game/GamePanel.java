package game;

import game.spirits.factories.SpiritFactory;
import game.spirits.factories.TrexFactory;
import global_utilities.Colors;
import global_utilities.Constants;
import global_utilities.GlobalFunctions;

import javax.swing.*;
import javax.swing.Timer;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.*;
import java.util.List;

import game.spirits.Dinosaur;
import game.spirits.Trex;
import global_utilities.Strings;
import menu.MenuFrame;
import ui_components.RoundedButton;

import static game.GameFunctions.*;

public class GamePanel extends JPanel {
    private final Dinosaur dino;
    private final Set<Integer> pressedKeys = new HashSet<>();
    private final List<Trex> trexes = new ArrayList<>();
    private final Random rand = new Random();
    private final int speed;
    private int score = 0;
    private final Timer spawnTimer;

    public GamePanel(Dinosaur dinosaur, int speed) {
        this.dino = dinosaur;
        this.speed = speed;

        Trex prototypeTrex = new Trex(0, 0, speed); // inicjalizacja prototypu (współrzędne nie mają znaczenia - zostaną ustawione później)
        SpiritFactory factory = new TrexFactory(prototypeTrex); // inicjalizacja fabryki

        setPreferredSize(new Dimension(Constants.GAME_WINDOW_WIDTH, Constants.GAME_WINDOW_HEIGHT));
        setFocusable(true);
        requestFocusInWindow();

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                pressedKeys.add(e.getKeyCode());
            }
            @Override
            public void keyReleased(KeyEvent e) {
                pressedKeys.remove(e.getKeyCode());
            }
        });

        spawnTimer = new Timer(3000, e -> spawnTrex(factory));
        spawnTimer.start();
    }

    private void spawnTrex(SpiritFactory factory) {
        int x, y;
        do {
            x = rand.nextInt(Constants.GAME_WINDOW_WIDTH - Constants.GAME_WINDOW_MARGIN_WIDTH);
            y = rand.nextInt(Constants.GAME_WINDOW_HEIGHT - Constants.GAME_WINDOW_MARGIN_HEIGHT);
        } while (Math.abs(x - dino.getX()) < 50 && Math.abs(y - dino.getY()) < 50);

        Trex newTrex = (Trex) factory.createSpirit(x, y, speed); // użycie createSpirit() - metoda z fabryki, która klonuje prototyp Trexa
        trexes.add(newTrex);
        score++;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(GlobalFunctions.backgroundImage, 0, 0, getWidth(), getHeight(), this);
        g.drawImage(dino.getImage().getImage(), dino.getX(), dino.getY(), this);
        for (Trex trex : trexes)
            g.drawImage(trex.getImage().getImage(), trex.getX(), trex.getY(), this);

        g.setColor(GlobalFunctions.getColor(Colors.White));
        g.setFont(new Font("Arial", Font.BOLD, 20));
        String scoreText = Strings.POINTS + score;
        int textWidth = g.getFontMetrics().stringWidth(scoreText);
        g.drawString(scoreText, getWidth() - textWidth - 10, 30);
    }

    public void update() {
        if (pressedKeys.contains(KeyEvent.VK_UP)) dino.moveUp();
        if (pressedKeys.contains(KeyEvent.VK_DOWN)) dino.moveDown();
        if (pressedKeys.contains(KeyEvent.VK_LEFT)) dino.moveLeft();
        if (pressedKeys.contains(KeyEvent.VK_RIGHT)) dino.moveRight();

        for (Trex trex : trexes) trex.move();
        for (Trex trex : trexes) {
            if (checkCollision(dino, trex)) {
                endGame();
                return;
            }
        }
        repaint();
    }

    private boolean checkCollision(Dinosaur dino, Trex trex) {
        int margin = 5;
        Rectangle dinoRect = new Rectangle(dino.getX() + margin, dino.getY() + margin, dino.getImage().getIconWidth() - margin * 2, dino.getImage().getIconHeight() - margin * 2);
        Rectangle trexRect = new Rectangle(trex.getX() + margin, trex.getY() + margin, trex.getImage().getIconWidth() - margin * 2, trex.getImage().getIconHeight() - margin * 2);
        return dinoRect.intersects(trexRect);
    }

    private void endGame() {
        resetValues(spawnTimer, pressedKeys, trexes);

        JPanel panel = GlobalFunctions.setupContainer();
        JLabel label = GlobalFunctions.setupText(score);
        RoundedButton restartButton = GlobalFunctions.setupButton();
        setupGameOverPanelValues(panel, label, restartButton);
        JDialog dialog = setupGameOverDialog(panel, this);

        restartButton.addActionListener(e -> {
            dialog.dispose();
            JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(this);
            frame.dispose();
            SwingUtilities.invokeLater(MenuFrame::new);
        });
        dialog.setVisible(true);
    }

    @SuppressWarnings("rawtypes")
    private static void resetValues(Timer spawnTimer, Set pressedKeys, List trexes) {
        GameFrame.gameFrameOpened = false;
        if (spawnTimer != null) spawnTimer.stop();
        pressedKeys.clear();
        trexes.clear();
    }
}