import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class bookOprFrame extends JFrame{
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run(){
                bookOprFrame bookOprFrame=new bookOprFrame();
                bookOprFrame.setVisible(true);
            }
        });;
    }

    public bookOprFrame(){
        setTitle("Book Transactions");
        setSize(400,400);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel lblId = new JLabel("ID:");
        lblId.setBounds(50, 20, 50, 25);
        add(lblId);
        JTextField txtId = new JTextField();
        txtId.setBounds(100, 20, 200, 25);
        add(txtId);

        JLabel lblTitle = new JLabel("Title:");
        lblTitle.setBounds(50, 60, 50, 25);
        add(lblTitle);
        JTextField txtTitle = new JTextField();
        txtTitle.setBounds(100, 60, 200, 25);
        add(txtTitle);

        JLabel lblAuthor = new JLabel("Author:");
        lblAuthor.setBounds(50, 100, 50, 25);
        add(lblAuthor);
        JTextField txtAuthor = new JTextField();
        txtAuthor.setBounds(100, 100, 200, 25);
        add(txtAuthor);

        JLabel lblYear = new JLabel("Year:");
        lblYear.setBounds(50, 140, 50, 25);
        add(lblYear);
        JTextField txtYear = new JTextField();
        txtYear.setBounds(100, 140, 200, 25);
        add(txtYear);

        JLabel lblGenre = new JLabel("Genre:");
        lblGenre.setBounds(50, 180, 50, 25);
        add(lblGenre);
        JTextField txtGenre = new JTextField();
        txtGenre.setBounds(100, 180, 200, 25);
        add(txtGenre);

        JButton add = new JButton("Add");
        add.setBounds(50, 230, 120, 40);
        add.setToolTipText("Please fill in all the information!");
        add(add);

        JButton update = new JButton("Update");
        update.setBounds(200, 230, 120, 40);
        update.setToolTipText("Please fill in all the information!");
        add(update);

        JButton delete = new JButton("Delete");
        delete.setBounds(50, 290, 120, 40);
        delete.setToolTipText("Please enter your ID!");
        add(delete);

        JButton show = new JButton("Show");
        show.setBounds(200, 290, 120, 40);
        show.setToolTipText("Please enter your ID!");
        add(show);

        JLabel result=new JLabel(" ");
        result.setBounds(30,330,400,30);

        bookOperation bookOperation=new bookOperation();

        add.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                try{
                    int id=Integer.parseInt(txtId.getText());
                    String title=txtTitle.getText();
                    String author=txtAuthor.getText();
                    int year=Integer.parseInt(txtYear.getText());
                    String genre=txtGenre.getText();

                    Book book=new Book(id, title, author, year, genre);
                    bookOperation.addBook(book);  

                }catch(Exception a){
                    a.printStackTrace();
                }
            }
        });
    
        update.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){

                try{
                    int id=Integer.parseInt(txtId.getText());
                    String title=txtTitle.getText();
                    String author=txtAuthor.getText();
                    int year=Integer.parseInt(txtYear.getText());
                    String genre=txtGenre.getText();

                    Book book=new Book(id, title, author, year, genre);
                    bookOperation.updateBook(book); 

                }catch(Exception a){
                    a.printStackTrace();
                }
            }
        });

        delete.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){

                try{
                    int id=Integer.parseInt(txtId.getText());

                    bookOperation.deleteBook(id);

                }catch(Exception c){
                    c.printStackTrace();
                }
            }
        });

        show.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
            
                result.setText(" ");
                try{
                    int id=Integer.parseInt(txtId.getText());
                    result.setText(bookOperation.showBook(id));
                    result.setBounds(30,330,400,30);
                    add(result);
                    repaint();

                }catch(Exception q){
                    q.printStackTrace();
                }
            }
        });

    }
}
