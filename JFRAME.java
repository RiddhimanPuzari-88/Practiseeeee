import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.Timer;


public class JFRAME {
    public static void main(String[] args) {
        JFrame frame = new JFrame("my first JFrame");
        JLabel label = new JLabel("helloooo");
        
        frame.add(label);
        frame.setSize(300,500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
    
}
