
import java.sql.*;

import javax.swing.JOptionPane;

public class bookOperation extends DB{

    public void addBook(Book book){

        String sql="INSERT INTO book (id, title, author, year, genre) VALUES(?, ?, ?, ?, ?); ";

        try{
            PreparedStatement ps=connect().prepareStatement(sql);
            ps.setInt(1, book.getId());
            ps.setString(2, book.getTitle());
            ps.setString(3, book.getAuthor());
            ps.setInt(4, book.getYear());
            ps.setString(5, book.getGenre());

            ps.executeUpdate();
            ps.close();

            JOptionPane.showMessageDialog(null, "Saved");
            
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, e);
            e.printStackTrace();
        }
    }

    public void updateBook(Book book){

        String sql="UPDATE book  set title=?, author=?, year=?, genre=? where id=?";

        try{
            PreparedStatement ps=connect().prepareStatement(sql);
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setInt(3, book.getYear());
            ps.setString(4, book.getGenre());
            ps.setInt(5, book.getId());

            ps.executeUpdate();
            ps.close();

            JOptionPane.showMessageDialog(null, "Updated");
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, e);
            e.printStackTrace();
        }
    }

    public void deleteBook(int id){

        String sql="delete from book where id=?";

        try{
            PreparedStatement ps=connect().prepareStatement(sql);
            ps.setInt(1, id);

            ps.executeUpdate();
            ps.close();

            JOptionPane.showMessageDialog(null, "Deleted");
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, e);
            e.printStackTrace();
        }
    }
  
    public String showBook(int id){
        String result="";
        String sql="select * from book where id=?";

        try{
            PreparedStatement ps=connect().prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs=ps.executeQuery();

            if(rs.next()){
                result = rs.getInt("id") +
                     " , " + rs.getString("title") +
                     " , " + rs.getString("author") +
                     " , " + rs.getInt("year") +
                     " , " + rs.getString("genre");
            }else{
                result="Book Not Found";
            }
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, e);
            e.printStackTrace();
        }
        return result;
    } 
}
