import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.List;

public class CombatFrame extends JFrame {
    private Player player;
    private Enemy enemy;

    private JLabel playerLabel;
    private JLabel playerImage;
    private JLabel EnemyImage;
    private ImageIcon iconP;
    private ImageIcon iconE;
    private JLabel enemyLabel;
    private JLabel intentLabel;
    private JLabel energyLabel;
    private JPanel handPanel;
    private JButton endTurnButton;

    private boolean playerTurn = true;

    public CombatFrame() {
        this.player = new Player();
        this.enemy = new Enemy();
        enemy.decideNextIntent();

        setTitle("Mini Slay the Spire");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Top info
        JPanel topPanel = new JPanel(new GridLayout(2, 2));
        playerLabel = new JLabel();
        enemyLabel = new JLabel();
        intentLabel = new JLabel();
        energyLabel = new JLabel();
        topPanel.add(playerLabel);
        topPanel.add(enemyLabel);
        topPanel.add(intentLabel);
        topPanel.add(energyLabel);
        add(topPanel, BorderLayout.NORTH);

        // Hand panel
        handPanel = new JPanel();
        add(handPanel, BorderLayout.CENTER);

        // Bottom: end turn 
        endTurnButton = new JButton("Fine turno");
        endTurnButton.addActionListener(e -> endPlayerTurn());
        add(endTurnButton, BorderLayout.SOUTH);


        // Player image
        // Pannello laterale sinistro
        File imgPlayer = new File("C:\\Users\\joele\\OneDrive\\Desktop\\Slay the spire\\src\\IronClade.jpg");
        iconP = new ImageIcon(imgPlayer.getAbsolutePath());
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));

        // Spaziatore sopra
        leftPanel.add(Box.createVerticalGlue());

        // Immagine giocatore
        playerImage = new JLabel(iconP);
        playerImage.setAlignmentX(Component.LEFT_ALIGNMENT);
        leftPanel.add(playerImage);

        // Spaziatore sotto
        leftPanel.add(Box.createVerticalGlue());

        // Aggiungi il pannello a sinistra
        add(leftPanel, BorderLayout.WEST);


        // Pannello laterale destro
        File imgEnemy = new File("C:\\Users\\joele\\OneDrive\\Desktop\\Slay the spire\\src\\Enemy.jpg");
        iconE = new ImageIcon(imgEnemy.getAbsolutePath());
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));

        // Spaziatore sopra
        rightPanel.add(Box.createVerticalGlue());

        // Immagine nemico
        EnemyImage = new JLabel(iconE);
        EnemyImage.setAlignmentX(Component.RIGHT_ALIGNMENT);
        rightPanel.add(EnemyImage);

        // Spaziatore sotto
        rightPanel.add(Box.createVerticalGlue());
        add(rightPanel, BorderLayout.EAST);


        startPlayerTurn();  
        setVisible(true);
    }

    private void startPlayerTurn() {
        playerTurn = true;
        player.startTurn();
        refreshUI();
    }

    private void endPlayerTurn() {
        if (!playerTurn) return;
        playerTurn = false;
        player.endTurn();
        enemyTurn();
    }

    private void enemyTurn() {
        enemy.act(player);
        checkEnd();
        if (!player.isDead() && !enemy.isDead()) {
            startPlayerTurn();
        }
    }

    private void refreshUI() {
        playerLabel.setText("Giocatore - HP: " + player.getHp() + " Block: " + player.getBlock());
        enemyLabel.setText("Nemico - HP: " + enemy.getHp() + " Block: " + enemy.getBlock());
        intentLabel.setText("Intent nemico: " + enemy.getNextIntent());
        energyLabel.setText("Energia: " + player.getEnergy());

        handPanel.removeAll();
        List<Card> hand = player.getHand();
        for (int i = 0; i < hand.size(); i++) {
            Card c = hand.get(i);
            JButton btn = new JButton(c.getName() + " (" + c.getCost() + ")");
            int index = i;
            btn.addActionListener(e -> {
                if (!playerTurn) return;
                boolean played = player.playCard(index, enemy);
                if (played) {
                    refreshUI();
                    checkEnd();
                }
            });
            handPanel.add(btn);
        }

        handPanel.revalidate();
        handPanel.repaint();
    }

    private void checkEnd() {
        if (enemy.isDead()) {
            JOptionPane.showMessageDialog(this, "Hai vinto!");
            System.exit(0);
        }
        if (player.isDead()) {
            JOptionPane.showMessageDialog(this, "Sei morto...");
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CombatFrame::new);
    }
}
