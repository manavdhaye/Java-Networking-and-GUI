import javax.swing.*;
import java.awt.*;

public class scrollbar extends JFrame {
    JScrollPane s;

    public scrollbar() {
        setLayout(new BorderLayout());
        setSize(300, 400);
        setVisible(true);

         JPanel p = new JPanel();
         p.setLayout(new GridLayout(10,10));
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                p.add(new JButton("Button" + i * j));
            }
        } 
        
        //TextArea p=new TextArea(10,30);
        int v=ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED;
        int h=ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED;
        s = new JScrollPane(p,v,h);
        add(s, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        scrollbar l = new scrollbar();
    }
}
