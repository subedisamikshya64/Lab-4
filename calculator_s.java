
package lab4;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class calculator_s{
    public static void main(String[] args) {
        JFrame f = new JFrame("Calculator");
        f.setSize(400, 400);
        f.setVisible(true);
        f.setLayout(new FlowLayout());
        
        JButton b1 = new JButton("num1: ");
        JTextField t1 = new JTextField(10);

        f.add(b1);
        f.add(t1);

        JButton b2 = new JButton("num2: ");
        JTextField t2 = new JTextField(10);

        f.add(b2);
        f.add(t2);

        JButton b3 = new JButton("Add");
        f.add(b3);

        JLabel l1 = new JLabel("Result: ");
        f.add(l1);

        b3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int a = Integer.parseInt(t1.getText());
                int b = Integer.parseInt(t2.getText());
                int sum = a + b;
                l1.setText("Result: " + sum);
            }
        });

        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}
