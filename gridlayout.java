
import java.awt.*;

public class gridlayout extends Frame {
    Button b1,b2,b3,b4,b5,b6;

    gridlayout(){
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
    }

    public static void main(String[] args) {

    }
}
