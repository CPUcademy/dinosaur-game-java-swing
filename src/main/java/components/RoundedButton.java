package components;

import utilities.Colors;
import utilities.GlobalFunctions;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class RoundedButton extends JButton {
    private boolean hovered;
    private final int centerX;
    private final int centerY;

    public RoundedButton(String label, int x, int y) {
        super(label);
        this.setBounds(x, y, 200, 50);
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        this.setBackground(GlobalFunctions.getColor(Colors.Green));
        this.setForeground(Color.WHITE);

        hovered = false;
        centerX = x + 100;
        centerY = y + 25;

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
        g.setColor(hovered ? GlobalFunctions.getColor(Colors.DarkGreen) : getBackground());
        g.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);

        g.setColor(getForeground());
        FontMetrics fm = g.getFontMetrics();
        int x = (getWidth() - fm.stringWidth(getText())) / 2;
        int y = (getHeight() + fm.getHeight()) / 2 - fm.getDescent();
        g.drawString(getText(), x, y);

        super.paintComponent(g);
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
