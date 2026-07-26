import java.awt.*;

public class GridBagLayoutDemo extends Frame {

    public GridBagLayoutDemo() {
        setTitle("GridBagLayout Demo");
        setSize(400, 300);
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        // Top Label
        Label lbl = new Label("Resize the Window and Study GridBagLayout");
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 3;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        add(lbl, gbc);

        // Left TextArea
        TextArea ta1 = new TextArea("Text Area");
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.gridheight = 2;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        add(ta1, gbc);

        // Right TextArea
        TextArea ta2 = new TextArea("Text Area");
        gbc.gridx = 2;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.gridheight = 2;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        add(ta2, gbc);

        // TextField at bottom right
        TextField tf = new TextField("TextField");
        gbc.gridx = 2;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.weightx = 1.0;
        gbc.weighty = 0.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        add(tf, gbc);

        // Cancel Button
        Button btnCancel = new Button("Cancel");
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        gbc.weightx = 0.5;
        gbc.fill = GridBagConstraints.NONE;
        add(btnCancel, gbc);

        // OK Button
        Button btnOk = new Button("OK");
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.weightx = 0.5;
        add(btnOk, gbc);

        // Window closing event
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent e) {
                System.exit(0);
            }
        });
    }

    public static void main(String[] args) {
        GridBagLayoutDemo g = new GridBagLayoutDemo();
        g.setVisible(true);
    }
}
