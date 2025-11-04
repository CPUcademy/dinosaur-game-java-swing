package ui_components;

import global_utilities.Colors;
import global_utilities.GlobalFunctions;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class RoundedButton extends JButton {
    private boolean hovered;

    public RoundedButton(String label, int x, int y) {
        super(label);
        this.setBounds(x, y, 200, 50);
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        this.setBackground(GlobalFunctions.getColor(Colors.Green));
        this.setForeground(GlobalFunctions.getColor(Colors.White));
        hovered = false;

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                hovered = true;
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                hovered = false;
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(hovered ? GlobalFunctions.getColor(Colors.DarkGreen) : getBackground());
        g.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);

        g.setColor(getForeground());
        FontMetrics fm = g.getFontMetrics();
        int x = (getWidth() - fm.stringWidth(getText())) / 2;
        int y = (getHeight() + fm.getHeight()) / 2 - fm.getDescent();
        g.drawString(getText(), x, y);
    }

    @Override
    public void setBackground(Color color) {
        super.setBackground(color);
    }

    @Override
    public void setForeground(Color color) {
        super.setForeground(color);
    }
}
