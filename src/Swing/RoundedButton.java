package Swing;

import java.awt.*;
import javax.swing.JButton;

public class RoundedButton extends JButton {

    public RoundedButton() {
        setOpaque(false);
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setForeground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(getBackground());

        g2.fillRoundRect(
                0,
                0,
                getWidth(),
                getHeight(),
                getHeight(),
                getHeight());

        g2.dispose();

        setBackground(getBackground());
    super.paintComponent(g);
    }
}