import java.awt.*;
import java.awt.event.*;

public class gridbaglayout extends Frame {
    Button b1,b2,b3,b4;
    GridBagConstraints gc;
    public gridbaglayout(){
        setVisible(true);
        setSize(300,400);
        setTitle("gridbag");
        
        b1=new Button("first");
        b2=new Button("SECOND");
        b3=new Button("THIRD");
        b4=new Button("FORTH");
        
        GridBagLayout g1=new GridBagLayout();
        setLayout(g1);
        gc=new GridBagConstraints();
        gc.anchor=GridBagConstraints.NORTH;
        gc.fill=GridBagConstraints.HORIZONTAL;
        gc.gridx=0;
        gc.gridy=0;
        //gc.gridwidth=2;
        add(b1,gc);
        gc.gridx=0;
        gc.gridy=1;
        add(b2,gc);
        gc.gridx=1;
        gc.gridy=0;
        add(b3,gc);
        gc.gridx=1;
        gc.gridy=1;
        add(b4,gc);
        gc.gridx=0;
        gc.gridy=2;
        gc.gridwidth=2;
        gc.gridheight=2;
        gc.ipadx=20;
        gc.ipady=20;
        add(new Button("five"),gc);
        
    }
    public static void main(String[] args) {
        new gridbaglayout();
    }
    
}
