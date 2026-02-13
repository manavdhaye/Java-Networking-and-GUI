import java.awt.*;
import java.awt.event.*;

class fisrtframe extends Frame implements ActionListener,ItemListener{
  Button b1;
  Label l1, l2, l3, l4, l5,l6;
  TextField t1, t2, t3;
  Checkbox c1, c2, c3, c4, c5,c6,c7;
  CheckboxGroup r1;
  Choice ch1;
  public fisrtframe() {
    setLayout(null);
    setBackground(Color.cyan);
    l1 = new Label("enter a name     : ");
    l2 = new Label("enter a password : ");
    
    l3 = new Label("enter a email    : ");
    t1 = new TextField();
    t2 = new TextField("password please",20);
    t2.setEchoChar('*');
    t2.setEditable(true);
    t3 = new TextField();
    b1 = new Button("Submit");

    l5 = new Label("apply for branch");
    c1 = new Checkbox("co");
    c2 = new Checkbox("civil");
    c3 = new Checkbox("mec");
    c6 = new Checkbox("Ele");
    c7 = new Checkbox("Elctronic");

    r1 = new CheckboxGroup();
    l4 = new Label("Gender");
    c4 = new Checkbox("male", false, r1);
    c5 = new Checkbox("female", false, r1);
    
    l6= new Label("choice collage");
    ch1=new Choice();
    ch1.add("Goverment Polytechic yavatmal");
    ch1.add("Goverment Polytechic amaravati");
    ch1.add("Goverment Polytechic pune");
    ch1.add("Goverment Polytechic washim");
    ch1.add("Goverment Polytechic murtizapur");

    l1.setBounds(100, 100, 100, 20);
    l2.setBounds(100, 150, 100, 20);
    l3.setBounds(100, 200, 100, 20);
    t1.setBounds(200, 100, 100, 20);
    t2.setBounds(200, 150, 100, 20);
    t3.setBounds(200, 200, 100, 20);
    b1.setBounds(150, 250, 100, 20);
    c4.setBounds(150, 300, 50, 20);
    c5.setBounds(200, 300, 50, 20);
    l4.setBounds(100, 300, 50, 20);
    l5.setBounds(100, 340, 100, 20);
    c1.setBounds(200, 340, 50, 20);
    c2.setBounds(250, 340, 50, 20);
    c3.setBounds(200, 380, 50, 20);
    c6.setBounds(250, 380, 50, 20);
    c7.setBounds(230, 410, 50, 20);
    l6.setBounds(400, 100, 100, 20);
    ch1.setBounds(500, 100, 200,20);
    b1.setBackground(Color.red);
    add(l1);
    add(l2);
    add(l3);
    add(t1);
    add(t2);
    add(t3);
    add(b1);
    add(c4);
    add(c5);
    add(l4);
    add(c1);
    add(c2);
    add(c3);
    add(c6);
    add(c7);
    add(l5);
    add(l6);
    add(ch1);
    b1.addActionListener(this);
    c1.addItemListener(this);
    c2.addItemListener(this);
    c3.addItemListener(this);
    c6.addItemListener(this);
    c7.addItemListener(this);
    c4.addItemListener(this);
    c5.addItemListener(this);
    ch1.addItemListener(this);
    ch1.select(3);
  }

  public void actionPerformed(ActionEvent e) {
    if (e.getSource() == b1) {
      System.out.println(t1.getText());
      System.out.println(t2.getText());
      System.out.println(t3.getText());
      System.out.println(c4.getState());
      System.out.println(c1.getState());
      System.out.println(c2.getState());
      System.out.println(c3.getState());
      System.out.println(c6.getState());
      System.out.println(c7.getLabel());
      System.out.println(ch1.getSelectedItem());
      System.out.println(ch1.getSelectedIndex());
      System.out.println(ch1.getItemCount());
      System.out.println(ch1.getItem(0));
      ch1.select(3);
      System.out.println(t2.getEchoChar());
      System.out.println(t2.echoCharIsSet());
      System.out.println(t2.isEditable());
      
      
  
     // System.out.println(c4.getSelectedCheckbox());
      //System.out.println();
    }
  }
public void itemStateChanged(ItemEvent e)
{
  //if(e.getSource() ==r1)
    {
      //System.out.println(e.getState());
      //System.out.println(e.getLabel());
    }
    //if(e.getSource() ==r1)
    {
      //System.out.println(e.getState());
      //System.out.println(e.getLabel());
    }
  
}
  public static void main(String args[]) {
    fisrtframe obj = new fisrtframe();
    obj.setVisible(true);
    obj.setSize(300, 400);
    obj.setTitle("lavdya");
  }
}