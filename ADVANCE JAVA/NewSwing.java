import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.JButton;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class NewSwing implements ActionListener  {

    
public NewSwing() {
    JFrame frame = new JFrame("Class Demo");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setSize(800, 600 );
    JTextField jt = new JTextField();
    jt.setBounds(50, 50, 150, 20);
    frame.add(jt);
    JLabel jl = new JLabel("Hello, Swing!");
    jl.setBounds(150, 50, 100, 30);
    frame.setLocationRelativeTo(null);
    JButton jb = new JButton("Click Me");
    jb.setBounds(50, 100, 80, 30);
    JButton js = new JButton("Click Me");
    js.setBounds(100, 100, 80, 30);
    jb.addActionListener(this);
    
    frame.add(jb);
    frame.add(js);
    frame.add(jl);
    frame.setVisible(true);
}

public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> new NewSwing());
}


@Override
public void actionPerformed(ActionEvent e   ) {
   if (e.getActionCommand().equals("Click Me")){
    System.out.println("Button Clicked");
   }
   else{
    System.out.println("Second Button Clicked");    
   }
   String a= jt.getText();
   System.out.println(a);
   System.out.println(number+10);
}
}


