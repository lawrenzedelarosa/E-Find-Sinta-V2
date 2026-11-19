/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Swing;

/**
 *
 * @author Lawrenze
 */


import javax.swing.*;
import java.awt.*;

public class RoundedPanel extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 =
                (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(new Color(0, 0, 0, 20));

g2.fillRoundRect(
        4,
        4,
        getWidth() - 4,
        getHeight() - 4,
        25,
        25);
g2.setColor(Color.WHITE);

g2.fillRoundRect(
        0,
        0,
        getWidth() - 4,
        getHeight() - 4,
        25,
        25);
        

        super.paintComponent(g);
    }

    public RoundedPanel() {
        setOpaque(false);
    }
}