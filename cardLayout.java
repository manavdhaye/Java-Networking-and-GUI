import java.awt.*;
import java.awt.event.*;

public class cardLayout extends Frame implements ActionListener {
    Button b1,b2,b3,b4;
    CardLayout c;
    public cardLayout(){
        c=new CardLayout();
        setVisible(true);
        setSize(300,400);
        setTitle("cardlayout");
        setLayout(c);
        b1=new Button("first");
        b2=new Button("second");
        b3=new Button("third");
        b4=new Button("fourth");
        add(b1,"one");
        add(b2,"two");
        add(b3,"three");
        add(b4,"fourth");
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
           
    }
    public void actionPerformed(ActionEvent e)
    {     if(b4==e.getSource()){
          c.previous(this);
    }
          c.next(this);
    }

    public static void main(String[] args) {
        new cardLayout();
    }
}
