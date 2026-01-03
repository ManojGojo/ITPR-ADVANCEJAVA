import javax.swing.JFrame;
import javax.swing.SwingUtilities;
public class ClassDemo {
public ClassDemo() {
    JFrame frame = new JFrame("Class Demo");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setSize(400, 300);
    frame.setLocationRelativeTo(null);
    frame.setVisible(true);
}

 public static void main(String[] args) {
    SwingUtilities.invokeLater(new Runnable() {
        @Override
        public void run() {
            new ClassDemo();
        }
    });
}
}