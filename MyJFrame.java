import javax.swing.JFrame;
public class MyJFrame extends JFrame {
public MyJFrame() {
setTitle("My JFrame");
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
setSize(400, 300);
setVisible(true);
}
public static void main(String[] args){
new MyJFrame();
}
}