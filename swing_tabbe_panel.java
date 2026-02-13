
import javax.swing.*;
import java.awt.*;

// /*<applet code=swing_tabbe_panel.class width="300" height="500"></applet>*/
public class swing_tabbe_panel extends JFrame {
    public swing_tabbe_panel() {

        setLayout(new FlowLayout());
        setVisible(true);
        setSize(300, 400);
        JTabbedPane tab = new JTabbedPane();
        tab.addTab("checkbox", new checkbox1());
        tab.addTab("button", new button1());
        tab.addTab("label", new label1());
        add(tab);

    }
    class checkbox1 extends Panel {
        public checkbox1() {
            JCheckBox l1 = new JCheckBox("asach");
            JCheckBox l2 = new JCheckBox("baki sag");
            add(l1);
            add(l2);
        }
    }
    
    class button1 extends Panel {
        public button1() {
            JButton l1 = new JButton("chal mag");
            JButton l2 = new JButton("by jl");
            add(l1);
            add(l2);
        }
    }
    
    class label1 extends Panel {
        public label1() {
            JLabel l1 = new JLabel("ye mag");
            JLabel l2 = new JLabel("by md");
            add(l1);
            add(l2);
        }
    
    }
    
    public static void main(String[] args) {
        swing_tabbe_panel obj= new swing_tabbe_panel();
    }
}

