import java.awt.*;
import java.awt.event.*;

public class ShapeDrawer extends Frame implements ActionListener {

    // Buttons
    Button circleBtn, rectBtn, ovalBtn;
    // Canvas to draw shapes
    MyCanvas canvas;

    // Store current shape to draw
    String currentShape = "";

    public ShapeDrawer() {
        setTitle("Shape Drawer");
        setSize(500, 400);
        setLayout(new BorderLayout());

        // Top Panel with buttons
        Panel topPanel = new Panel();
        circleBtn = new Button("Circle");
        rectBtn = new Button("Rectangle");
        ovalBtn = new Button("Oval");

        topPanel.add(circleBtn);
        topPanel.add(rectBtn);
        topPanel.add(ovalBtn);

        add(topPanel, BorderLayout.NORTH);

        // Canvas in center
        canvas = new MyCanvas();
        add(canvas, BorderLayout.CENTER);

        // Button Listeners
        circleBtn.addActionListener(this);
        rectBtn.addActionListener(this);
        ovalBtn.addActionListener(this);

        // Window close
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    // Handle button click
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == circleBtn) {
            currentShape = "circle";
        } else if (e.getSource() == rectBtn) {
            currentShape = "rectangle";
        } else if (e.getSource() == ovalBtn) {
            currentShape = "oval";
        }
        canvas.repaint();  // Trigger canvas repaint
    }

    // Inner class for custom canvas
    class MyCanvas extends Canvas {
        public MyCanvas() {
            setBackground(Color.WHITE);
        }

        public void paint(Graphics g) {
            g.setColor(Color.BLUE);
            switch (currentShape) {
                case "circle":
                    g.drawOval(150, 100, 100, 100);  // circle: width = height
                    break;
                case "rectangle":
                    g.drawRect(130, 100, 140, 100);
                    break;
                case "oval":
                    g.drawOval(130, 100, 160, 100);  // oval: width > height
                    break;
                default:
                    g.setColor(Color.GRAY);
                    g.drawString("Click a button to draw a shape", 140, 80);
                    break;
            }
        }
    }

    // Main method
    public static void main(String[] args) {
        new ShapeDrawer();
    }
}
