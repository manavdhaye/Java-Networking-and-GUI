import java.awt.*;
import java.awt.event.*;

public class dialog extends Frame implements ActionListener {
    Button b1;

    public dialog() {
        setLayout(new FlowLayout());
        setSize(300, 400);
        setTitle("dialog");
        setVisible(true);
        b1 = new Button("dialog");
        b1.addActionListener(this);
        add(b1);
    }

    public void actionPerformed(ActionEvent e) {
        Dialog d = new Dialog(this,"dialogbox", false);
        d.setVisible(true);
        d.setSize(300,400);
        d.setTitle("dialog box");
        d.setLayout(new FlowLayout());
        Label l1=new Label("are you 18+ ?");
        Button b2=new Button("ok");
        Button b3=new Button("cancel");
        d.add(l1);
        d.add(b2);
        d.add(b3);        
    };

    public static void main(String[] args) {
        new dialog();
    }
}
