import javax.swing.*;
import java.awt.*;
import java.util.Vector;

public class swing_program {
    JFrame j;
    JLabel l1,l2,l4,l5;
    ImageIcon m1;
    JTextField t1,t2;
    JTextArea ta1;
    JComboBox c1;
    Vector color;
    JButton b1,b2;
    JRadioButton r1,r2;
    JCheckBox bc1,bc2,bc3;
    public swing_program(){
        color=new Vector();
        color.add("black");
        color.add("blue");
        color.add("red");
        
        j=new JFrame("first program ");
        j.setSize(300,400);
        j.setVisible(true);
        j.setLayout(null);
        m1=new ImageIcon("image.jpg");
        System.out.println(m1.getIconWidth()+" "+m1.getIconHeight());
        l1=new JLabel("hell yadav sir ",m1,JLabel.LEFT);
        l1.setText("hii");
        System.out.println(l1.getText());
        t1=new JTextField(10);
        ta1=new JTextArea("manav",10,20);
        c1=new JComboBox(color);
        b1=new JButton("click me");
        b1.setVerticalTextPosition(1);
        System.out.println(b1.getText());
        r1=new JRadioButton("on",true);
        r2=new JRadioButton("of");
        bc1=new JCheckBox("java",true);
        bc2=new JCheckBox("cpp");
        bc3=new JCheckBox("python");
        
        c1.setBounds(10,10,100,20);
        ta1.setBounds(10,30,100,200);
        t1.setBounds(10,300,100,100);
        l1.setBounds(10,400,100,20);
        b1.setBounds(10,500,100,50);
        r1.setBounds(10,550,20,20);
        r2.setBounds(10,580,20,20);
        bc1.setBounds(10,600,20,20);
        bc2.setBounds(50,600,20,20);
        bc3.setBounds(100,600,20,20);
        
        j.add(bc1);
        j.add(bc2);
        j.add(bc3);
        
        j.add(c1);
        j.add(ta1);
        j.add(t1);
        j.add(l1);
        j.add(b1);
        j.add(r1);
        j.add(r2);
    }
public static void main(String[] args) {
    new swing_program();
}    
}
