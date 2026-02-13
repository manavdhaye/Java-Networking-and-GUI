import java.awt.*;
import java.awt.event.*;

public class borderlayout extends Frame {
    
    Button b1[]=new Button[13];

    public borderlayout() {
        /*
         * Button b1 = new Button("first");
         * Button b2 = new Button("second");
         * Button b3 = new Button("third");
         * Button b4 = new Button("fourth");
         * Button b5 = new Button("fifth");
         * 
         * setLayout(new BorderLayout());
         * 
         * add(b1,BorderLayout.NORTH);
         * add(b2,BorderLayout.SOUTH);
         * add(b3,BorderLayout.WEST);
         * add(b4,BorderLayout.EAST);
         * add(b5,BorderLayout.CENTER);
         */
/* 
        setLayout(new GridLayout(4, 3, 20, 30));

        for (int i = 1; i <= 12; i++) {
            if (i == 10) {
                b1[i] = new Button("*");

            } else if (i == 11) {
                b1[i] = new Button("0");
            } else if (i == 12) {
                b1[i] = new Button("#");
            } else {
               String s=Integer.toString(i);
               b1[i] = new Button(s);
            }
        }

        for ( int i = 1; i <= 12; i++) {
           add(b1[i]);
        }
        //add(b1[1]);
        */
        MenuBar mb=new MenuBar();
        Menu m1=new Menu("File");
        Menu m2=new Menu("Edit");
        Menu m3=new Menu("Format");
        Menu m4=new Menu("open");
         
        MenuItem mm1=new MenuItem("save");
        MenuItem mm2=new MenuItem("save as");
        MenuItem mm3=new MenuItem("new");
        MenuItem mm4=new MenuItem("cut");
        MenuItem mm5=new MenuItem("copy");
        MenuItem mm6=new MenuItem("paste");
        MenuItem mm7=new MenuItem("file 1");
        MenuItem mm8=new MenuItem("file 2");
        CheckboxMenuItem cmil=new CheckboxMenuItem("manav",true);

        mb.add(m1);
        mb.add(m2);
        mb.add(m3);
        m3.add(cmil);
        m1.add(mm1);
        m1.add(mm2);
        m1.add(mm3);
        m2.add(mm4);
        m2.add(mm5);
        m2.add(m4);
        
        m2.add(mm6);
        m4.add(mm7);
        m4.add(mm8);
        setMenuBar(mb);
    }

    public static void main(String[] args) {
        borderlayout obj = new borderlayout();
        obj.setVisible(true);
        obj.setSize(300, 400);
        obj.setTitle("lavdya");
    }
}