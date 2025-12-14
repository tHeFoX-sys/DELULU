import javax.swing.*;
import java.awt.*;

public class delusional extends JFrame {

    static final int WIDTH = 800;
    static final int HEIGHT = 650;

    JLabel label = new JLabel("DELULU");
    JPanel panel = new JPanel();

    ImageIcon icon = new ImageIcon("icon\\woman.png");

    JLabel woman = new JLabel(icon);

    delusional(){

        woman.setBounds(140,200,500,500);

        label.setFont( new Font("verdana",Font.PLAIN,45));
        label.setForeground(new Color(253,255,245));

        panel.setBounds(0,0,800,120);
        panel.setBackground(new Color(102,2,60));
        panel.add(label);

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("DELULU");
        this.setSize(new Dimension(WIDTH,HEIGHT));
        this.getContentPane().setBackground(new Color(102,2,60));
        this.setLayout(null);
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        this.add(panel);
        this.add(woman);
        this.setVisible(true);
    }

}
