/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Swing;

/**
 *
 * @author Lawrenze
 */

import java.awt.*;
import javax.swing.JLabel;
public class LessShadowLabel extends JLabel{
    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D) g;

        g2.setFont(getFont());

        FontMetrics fm = g2.getFontMetrics();

        // Shadow
        g2.setColor(new Color(0, 0, 0, 80));
        g2.drawString(
                getText(),
                5,
                fm.getAscent() + 1);

        // Main text
        g2.setColor(getForeground());
        g2.drawString(
                getText(),
                0,
                fm.getAscent());

    }
}
