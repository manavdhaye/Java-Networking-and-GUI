
import java.awt.*;

public class practice extends Frame {
    Button b1,b2,b3,b4,b5,b6;
    public practice()
    {
        setLayout(new GridLayout(2,3,2,3));
        b1 = new Button("First");
        b2 = new Button("Second");
        b3 = new Button("third");
        b4 = new Button("fourth");
        b5 = new Button("Fifth");
        b6 = new Button("Sixth");
        add(b1);
        add(b2);
        add(b3);
        add(b4);
        add(b5);
        add(b6);
        setVisible(true);
        setBounds(100,100,700,700);

    }
    public static void main(String[] args) {
        new practice();
    }
}


