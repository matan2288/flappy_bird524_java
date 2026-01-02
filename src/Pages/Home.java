package src.Pages;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import src.Components.Button;

import java.awt.*;

public class Home extends PageSettings {

    public Home() {
        super();
        
        // Add Home-specific components to the panel
        // Create a label
        JLabel label = new JLabel("Home Page!");
        label.setBounds(150, 50, 200, 30); // x, y, width, height
        panel.add(label);

        // Create a button
        JButton button = new JButton("Click Me");
        button.setBounds(150, 100, 100, 30);
        panel.add(button);

        // Add action to button
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                label.setText("Button Clicked!");
            }
        });
    }
}