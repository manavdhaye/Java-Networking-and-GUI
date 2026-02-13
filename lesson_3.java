import java.awt.*;
import java.awt.event.*;


public class lesson_3 extends Frame implements ItemListener, KeyListener, MouseListener,MouseMotionListener,TextListener,WindowListener{
    List lb;
    TextField t1, t2;
    Label l1, l2, l3,l4;

    public lesson_3() {
        setLayout(new FlowLayout());
        lb = new List();
        lb.add("sujay");
        lb.add("kartik");
        lb.add("om");
        lb.add("aniket");
        l1 = new Label("see answer");
        l2 = new Label("key");
        l3 = new Label("mouselisterner bagha");
        l4 = new Label("window lisner");
        t1=new TextField("lllllllllllllllll");
        t2=new TextField();
        t2.setEditable(false);
        t1.addTextListener(this);

        add(lb);
        add(l1);
        add(l2);
        add(l3);
        add(t1);
        add(t2);
        add(l4);
        lb.addItemListener(this);
        // addKeyListener(this);
        this.addMouseListener(this);
        this.addMouseMotionListener(this);
        this.addWindowListener(this);

    }
    public void textValueChanged(TextEvent e){
            t2.setText(t1.getText());
    }

    public void itemStateChanged(ItemEvent e) {
        l1.setText(lb.getSelectedItem());
    }

    public void keyPressed(KeyEvent e) {
        System.out.println("mmmm");
        l2.setText(e.getKeyChar() + "key pressed");
    }

    public void keyReleased(KeyEvent e) {
        l2.setText("key releasd");

    }

    public void keyTyped(KeyEvent e) {
        l2.setText(e.getKeyChar() + "key typed ");

    }

    public void mouseEntered(MouseEvent ee) {
        l3.setText("mouse entered");
    }

    public void mouseReleased(MouseEvent ee) {
        l3.setText("mouse Released");
    }

    public void mouseClicked(MouseEvent ee) {
        l3.setText("mouse clicked");
    }

    public void mouseExited(MouseEvent ee) {
        l3.setText("mouse exited");
    }

    public void mousePressed(MouseEvent ee) {
        l3.setText("mouse pressed");
    }

    public void mouseMoved(MouseEvent e) {
        int x = e.getX();
        int y = e.getY();
        System.out.println(x + "  " + y);
    }

public void mouseDragged(MouseEvent e) {
        int x = e.getX();
        int y = e.getY();
        System.out.println("mousedragged : "+x + "  " + y);
    }
    public void windowActivated(WindowEvent e){
     l4.setText("window activated");                                 
    }
    public void windowDeactivated(WindowEvent e){
        l4.setText("window deactivated");                                 
       }
       public void windowIconified(WindowEvent e){
        l4.setText("window conified");                                 
       }
       public void windowDeiconified(WindowEvent e){
        l4.setText("window deconified");                                 
       }
       public void windowClosed(WindowEvent e){
        l4.setText("window closed");                                 
       }
       public void windowClosing(WindowEvent e){
        l4.setText("window closing");                                 
       }
       public void windowOpened(WindowEvent e){
        l4.setText("window opneds");                                 
       }
/*
    class mouse extends MouseMotionAdpater {

        public void mouseMoved(MouseEvent e) {
            int x = e.getX();
            int y = e.getY();
            System.out.println(x + "  " + y);
        }
    }
 */
    public static void main(String[] args) {
        // Frame f1=new Frame("coep");
        lesson_3 f1 = new lesson_3();
        f1.setVisible(true);
        f1.setSize(300, 400);
    }
}
