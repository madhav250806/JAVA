package 

import java.awt.*;
import java.awt.event.*;

public class SimpleForm extends Frame implements ActionListener {

    // Declare components
    Label nameLabel, emailLabel;
    TextField nameField, emailField;
    Button submitButton;

    // Constructor
    public SimpleForm() {
        // Set frame title
        setTitle("Simple AWT Form");

        // Set layout
        setLayout(new GridLayout(3, 2, 10, 10)); // 3 rows, 2 columns

        // Initialize components
        nameLabel = new Label("Name:");
        nameField = new TextField(20);

        emailLabel = new Label("Email:");
        emailField = new TextField(20);

        submitButton = new Button("Submit");

        // Add components to the Frame
        add(nameLabel);
        add(nameField);

        add(emailLabel);
        add(emailField);

        add(new Label()); // empty cell for layout
        add(submitButton);

        // Add action listener
        submitButton.addActionListener(this);

        // Frame settings
        setSize(300, 150);
        setVisible(true);

        // Close window on exit
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                dispose();
            }
        });
    }

    // Handle button click
    public void actionPerformed(ActionEvent e) {
        String name = nameField.getText();
        String email = emailField.getText();

        // Show input data in a dialog
        Dialog d = new Dialog(this, "Submitted", true);
        d.setLayout(new FlowLayout());
        d.add(new Label("Name: " + name));
        d.add(new Label("Email: " + email));
        Button ok = new Button("OK");
        ok.addActionListener(ae -> d.setVisible(false));
        d.add(ok);
        d.setSize(250, 120);
        d.setVisible(true);
    }

    // Main method
    public static void main(String[] args) {
        new SimpleForm();
    }
}
