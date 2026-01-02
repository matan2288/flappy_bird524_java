
package src.Components;

import javax.swing.*;

public class Label {
    public JLabel newLabel;

    public Label(String txt) {
        newLabel = new JLabel(txt);
        newLabel.setBounds(150, 100, 100, 30);
    }

}