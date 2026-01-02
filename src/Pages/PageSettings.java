package src.Pages;

import javax.swing.*;
import java.awt.*;

public class PageSettings {
    JFrame frame;
    Container main_container;
    JPanel panel;
    private int width = 800;
    private int height = 1000;

    protected void WindowSettings() {
        frame = new JFrame("Flappy Bird");
        frame.setSize(width, height);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    // Constructor - automatically called when subclass is created
    public PageSettings() {
        // Ensure frame is created first
        if (frame == null) {
            WindowSettings();
        }
        
        // Create and setup the panel
        this.panel = new JPanel();
        this.panel.setLayout(null);
        
        // Add default text to the panel
        JLabel label = new JLabel("Welcome to Flappy Bird!");
        label.setBounds(50, 20, 300, 30);
        this.panel.add(label);
        
        this.main_container = frame.getContentPane();
        this.main_container.add(panel);
    }

    public void runApp() {
        if (frame == null) {
            WindowSettings();
        }
        this.frame.setVisible(true);
    }

    public void closeApp() {
        this.frame.setVisible(false);
    }
}