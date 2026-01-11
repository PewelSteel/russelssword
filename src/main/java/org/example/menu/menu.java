package org.example.menu;

import org.example.visuals.Background;
import javax.swing.*;
import java.awt.*;
import org.example.game.GameLoader;
import org.example.game.GameState;
import org.example.combat.character;

public class menu extends JFrame {

    public menu() {
        setTitle("Russel's Sword");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(960, 540);
        setResizable(false);

        JPanel background = new JPanel() {
            private Image img = new ImageIcon(getClass().getResource("/images/menu.png")).getImage();

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(img, 0, 0, 960, 540, this);
            }
        };
        background.setLayout(new GridBagLayout());
        setContentPane(background);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.setLayout(new GridLayout(3, 1, 10, 10));

        JButton newGameBtn = createMenuButton("New Game");
        JButton continueBtn = createMenuButton("Continue");
        JButton exitBtn = createMenuButton("Exit");

        buttonPanel.add(newGameBtn);
        buttonPanel.add(continueBtn);
        buttonPanel.add(exitBtn);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(150, 0, 0, 0);
        background.add(buttonPanel, gbc);

        setLocationRelativeTo(null);
        setVisible(true);

        // Exit
        exitBtn.addActionListener(e -> System.exit(0));

        // New Game
        newGameBtn.addActionListener(e -> {
            SwingUtilities.invokeLater(() -> {
                JFrame gameFrame = new JFrame("Russel's Adventure");
                gameFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

                Background bg = new Background();
                gameFrame.add(bg);
                gameFrame.pack();
                gameFrame.setResizable(false);
                gameFrame.setLocationRelativeTo(null);
                gameFrame.setVisible(true);

                dispose();
            });
        });

        // Continue
        continueBtn.addActionListener(e -> {
            try {
                int userId = 1;

                GameState state = new GameState(userId);
                state.russel = new character();
                GameLoader loader = new GameLoader();


                JOptionPane.showMessageDialog(
                        this,
                        "Loaded progress:\n" +
                                "Zone: " + state.zoneData.getName() + "\n" +
                                "Difficulty: " + state.zoneData.getDifficulty() + "\n" +
                                "Abilities: " + state.russel.get_abilities(),
                        "Continue Game",
                        JOptionPane.INFORMATION_MESSAGE
                );

                SwingUtilities.invokeLater(() -> {
                    JFrame gameFrame = new JFrame("Russel's Adventure");
                    gameFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

                    Background bg = new Background();
                    gameFrame.add(bg);

                    gameFrame.pack();
                    gameFrame.setResizable(false);
                    gameFrame.setLocationRelativeTo(null);
                    gameFrame.setVisible(true);

                    dispose();
                });

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Failed to load progress!");
            }
        });
    }

    private JButton createMenuButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Monospaced", Font.BOLD, 22));
        btn.setFocusPainted(false);

        Color baseBG = new Color(21, 41, 64);
        Color hoverBG = new Color(31, 61, 94);
        Color borderColor = new Color(179, 179, 24);

        btn.setForeground(borderColor);
        btn.setBackground(baseBG);

        btn.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(borderColor, 4),
                        BorderFactory.createEmptyBorder(10, 20, 10, 20)
                )
        );

        btn.setOpaque(true);
        btn.setContentAreaFilled(true);
        btn.setRolloverEnabled(false);
        btn.setFocusPainted(false);

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(hoverBG);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(baseBG);
            }

            @Override
            public void mousePressed(java.awt.event.MouseEvent e) {
                btn.setBackground(hoverBG);
            }

            @Override
            public void mouseReleased(java.awt.event.MouseEvent e) {
                btn.setBackground(baseBG);
            }
        });

        return btn;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(menu::new);
    }
}