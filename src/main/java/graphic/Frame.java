package graphic;

import javax.swing.*;
import java.awt.*;

public class Frame extends JFrame {
    public Frame() {
        this.setTitle("Dinozaury");
        this.add(new MyPanel());
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setVisible(true);
    }
}