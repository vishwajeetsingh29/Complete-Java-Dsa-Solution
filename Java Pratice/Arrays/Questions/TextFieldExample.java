package Arrays.Questions;

  
import java.awt.*;

public class TextFieldExample {
    public static void main(String[] args) {
        Frame f = new Frame("TextField Example");
        TextField tf = new TextField("Type here");
        tf.setBounds(80, 100, 150, 30);
        f.add(tf);
        f.setSize(300, 200);
        f.setLayout(null);
        f.setVisible(true);
    }
}
