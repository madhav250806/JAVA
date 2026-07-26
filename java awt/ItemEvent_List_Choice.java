import java.awt.*;
import java.awt.event.*;

class ItemEvent_List_Choice extends Frame implements ItemListener {
    List l;
    Choice c;
    TextArea ta1, ta2;

    ItemEvent_List_Choice() {
        setTitle("ItemEvent - List & Choice");
        setSize(700, 400);
        setLayout(new GridLayout(2, 2));

        l = new List();
        l.add("List1");
        l.add("List2");
        l.add("List3");

        c = new Choice();
        c.add("Choice1");
        c.add("Choice2");
        c.add("Choice3");

        ta1 = new TextArea();
        ta2 = new TextArea();

        add(l);
        add(c);
        add(ta1);
        add(ta2);

        l.addItemListener(this);
        c.addItemListener(this);

        // handle window close
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                dispose();
                System.exit(0);
            }
        });

        // Make frame visible after components are added
        setVisible(true);
    }

    public void itemStateChanged(ItemEvent e) {
        Object src = e.getSource();
        if (src == l) {                    // identity check
            String s = l.getSelectedItem();
            ta1.append("\n" + s);
        } else if (src == c) {
            String s = c.getSelectedItem();
            ta2.append("\n" + s);
        }
    }

    public static void main(String args[]) {
        // Start GUI on AWT event thread
        EventQueue.invokeLater(() -> new ItemEvent_List_Choice());
    }
}
