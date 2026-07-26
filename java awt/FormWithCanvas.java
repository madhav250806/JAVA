import java.awt.*;
import java.awt.event.*;

public class FormWithCanvas extends Frame implements ActionListener {

    Label nameLabel, emailLabel, countryLabel;
    TextField nameField, emailField;
    Choice countryChoice;
    Button submitButton;
    MyCanvas canvas;

    // Constructor
    public FormWithCanvas() {
        setTitle("AWT Form with Canvas and Choice");
        setSize(400, 300);
        setLayout(new BorderLayout(10, 10));

        // ===== Top Panel (Form Inputs) =====
        Panel formPanel = new Panel(new GridLayout(4, 2, 5, 5));

        nameLabel = new Label("Name:");
        nameField = new TextField(20);

        emailLabel = new Label("Email:");
        emailField = new TextField(20);

        countryLabel = new Label("Country:");
        countryChoice = new Choice();
        countryChoice.add("Select");
        countryChoice.add("USA");
        countryChoice.add("Canada");
        countryChoice.add("UK");
        countryChoice.add("India");

        submitButton = new Button("Submit");
        submitButton.addActionListener(this);

        formPanel.add(nameLabel);
        formPanel.add(nameField);
        formPanel.add(emailLabel);
        formPanel.add(emailField);
        formPanel.add(countryLabel);
        formPanel.add(countryChoice);
        formPanel.add(new Label()); // empty cell
        formPanel.add(submitButton);

        add(formPanel, BorderLayout.NORTH);

        // ===== Center Panel (Canvas) =====
        canvas = new MyCanvas();
        add(canvas, BorderLayout.CENTER);

        // ===== Window Close Handling =====
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                dispose();
            }
        });

        setVisible(true);
    }

    // Custom Canvas class
    class MyCanvas extends Canvas {
        public MyCanvas() {
            setSize(300, 100);
            setBackground(Color.LIGHT_GRAY);
        }

        public void paint(Graphics g) {
            g.setColor(Color.BLUE);
            g.drawString("Canvas Area - You can draw here", 50, 50);
        }
    }

    // Handle form submission
    public void actionPerformed(ActionEvent e) {
        String name = nameField.getText();
        String email = emailField.getText();
        String country = countryChoice.getSelectedItem();

        Dialog d = new Dialog(this, "Submitted", true);
        d.setLayout(new FlowLayout());
        d.add(new Label("Name: " + name));
        d.add(new Label("Email: " + email));
        d.add(new Label("Country: " + country));
        Button ok = new Button("OK");
        ok.addActionListener(ae -> d.setVisible(false));
        d.add(ok);
        d.setSize(250, 150);
        d.setVisible(true);
    }

    // Main method
    public static void main(String[] args) {
        new FormWithCanvas();
    }
}
