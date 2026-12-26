package lab3;
import java.awt.*;
import java.awt.event.*;

public class calculator {
    public static void main(String[] args) {
        Frame f = new Frame("Calculator");
        f.setSize(400, 400);
        f.setVisible(true);
        f.setLayout(new FlowLayout());
        
        Button b1 = new Button("num1: ");
        TextField t1 = new TextField(10);

        f.add(b1);
        f.add(t1);
        Button b2 = new Button("num2: ");
        TextField t2 = new TextField(10);

        f.add(b2);
        f.add(t2);

        Button b3 = new Button("Result");
        f.add(b3);
                Label l1 = new Label("Result: ");
        f.add(l1);

        b3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            int a = Integer.parseInt(t1.getText());
            int b = Integer.parseInt(t2.getText());
            int sum = a + b;
            l1.setText("Result: " + sum);
            }
           
        });



       
    
    }
}
