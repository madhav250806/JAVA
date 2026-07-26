import java.awt.*;

public class MyFrame extends Frame {
    public MyFrame() {
        setTitle("My Frame Window");
        setSize(400, 300);
        setVisible(true);
    }

    public static void main(String[] args) {
        new MyFrame();

        System.out.println("Hello world");
    }
}
