import javax.swing.*;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class mainFrame extends JFrame {
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                mainFrame mainFrame = new mainFrame();
                mainFrame.setVisible(true);
            }
        });
    }

    public mainFrame() {
        setTitle("Library Management System"); 
        setSize(400, 400); 
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JButton bookOpr = new JButton("Book Transactions");
        bookOpr.setBounds(100, 100, 200, 50);
        add(bookOpr);

        bookOpr.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                bookOprFrame bookOprFrame=new bookOprFrame();
                bookOprFrame.setVisible(true);
            }
        });
    }
}