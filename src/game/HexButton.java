package game;

import java.awt.*;
import java.awt.Polygon;
import javax.swing.*;

public class HexButton extends JButton {

    public HexButton() {
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setOpaque(false); // MUSI BYĆ FALSE! Inaczej będą brzydkie prostokąty
    }

    @Override
    protected void paintComponent(Graphics g) {
        int w = getWidth();
        int h = getHeight();

        // 1. Tworzymy kształt heksagonu
        Polygon hex = new Polygon();
        hex.addPoint(w / 2, 0);
        hex.addPoint(w, h / 4);
        hex.addPoint(w, h * 3 / 4);
        hex.addPoint(w / 2, h);
        hex.addPoint(0, h * 3 / 4);
        hex.addPoint(0, h / 4);

        // 2. Wypełniamy heksagon kolorem tła pobranym z GameWindow
        g.setColor(getBackground());
        g.fillPolygon(hex);

        // 3. Rysujemy czarną ramkę dookoła heksagonu
        g.setColor(Color.BLACK);
        g.drawPolygon(hex);

        // 4. Rysujemy literę gatunku na wierzchu
        super.paintComponent(g);
    }
}