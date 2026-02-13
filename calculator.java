import java.awt.*;

public class calculator extends Frame {
    Button one, two, three, four, five, six, seven, eight, nine, zero, dot, add, sub, mul, divide, eqauls;
    TextField txt;
    Label l1, l2, l3;

    public calculator() {
        setLayout(new GridLayout(5, 4));
        setVisible(true);
        setBounds(200, 200, 450, 500);
        setBackground(Color.WHITE);
        Font f = new Font("Ariel", Font.BOLD, 15);
        txt = new TextField();
        add(txt);
        l1 = new Label();
        l2 = new Label();
        l3 = new Label();
        add(l1);
        add(l2);
        add(l3);
        one = new Button("1");
        one.setBackground(Color.BLACK);
        one.setForeground(Color.WHITE);
        one.setFont(f);
        two = new Button("2");
        two.setBackground(Color.BLACK);
        two.setForeground(Color.WHITE);
        two.setFont(f);
        three = new Button("3");
        three.setBackground(Color.BLACK);
        three.setForeground(Color.WHITE);
        three.setFont(f);
        four = new Button("4");
        four.setBackground(Color.BLACK);
        four.setForeground(Color.WHITE);
        four.setFont(f);
        five = new Button("5");
        five.setBackground(Color.BLACK);
        five.setForeground(Color.WHITE);
        five.setFont(f);
        six = new Button("6");
        six.setBackground(Color.BLACK);
        six.setForeground(Color.WHITE);
        six.setFont(f);
        seven = new Button("7");
        seven.setBackground(Color.BLACK);
        seven.setForeground(Color.WHITE);
        seven.setFont(f);
        eight = new Button("8");
        eight.setBackground(Color.BLACK);
        eight.setForeground(Color.WHITE);
        eight.setFont(f);
        nine = new Button("9");
        nine.setBackground(Color.BLACK);
        nine.setForeground(Color.WHITE);
        nine.setFont(f);
        zero = new Button("0");
        zero.setBackground(Color.BLACK);
        zero.setForeground(Color.WHITE);
        zero.setFont(f);
        add = new Button("+");
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        add.setFont(f);
        sub = new Button("-");
        sub.setBackground(Color.BLACK);
        sub.setForeground(Color.WHITE);
        sub.setFont(f);
        mul = new Button("*");
        mul.setBackground(Color.BLACK);
        mul.setForeground(Color.WHITE);
        mul.setFont(f);
        divide = new Button("/");
        divide.setBackground(Color.BLACK);
        divide.setForeground(Color.WHITE);
        divide.setFont(f);
        eqauls = new Button("=");
        eqauls.setBackground(Color.BLUE);
        eqauls.setForeground(Color.WHITE);
        eqauls.setFont(f);
        dot = new Button(".");
        dot.setBackground(Color.BLACK);
        dot.setForeground(Color.WHITE);
        dot.setFont(f);
        add(seven);
        add(eight);
        add(nine);
        add(divide);
        add(four);
        add(five);
        add(six);
        add(mul);
        add(one);
        add(two);
        add(three);
        add(sub);
        add(dot);
        add(zero);
        add(add);
        add(eqauls);

    }

    public static void main(String[] args) {
        new calculator();
    }

}
