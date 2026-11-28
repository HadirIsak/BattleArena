package BattleArena.components;

import javax.swing.*;
import java.awt.*;

public class GameButton extends JButton {

    // Regular text button
    public GameButton(String text) {
        super(text);

        setFont(new Font("Serif", Font.BOLD, 22));
        setForeground(Color.WHITE);
        setBackground(new Color(40, 40, 60));

        setFocusPainted(false);
        setBorderPainted(false);
        setOpaque(true);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    // Image button
    public GameButton(String imagePath, int width, int height) {

        ImageIcon icon = new ImageIcon(
                getClass().getResource(imagePath)
        );

        Image scaledImage = icon.getImage()
                .getScaledInstance(width, height, Image.SCALE_SMOOTH);

        setIcon(new ImageIcon(scaledImage));

        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setOpaque(false);
        setMargin(new Insets(0, 0, 0, 0));

        setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}