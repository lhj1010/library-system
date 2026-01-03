package dao;

import entity.Book;
import java.sql.*;
import java.util.*;

public class BookDao {

    public static void add(Book b) throws Exception {
        Connection c = DBUtil.getConnection();
        String sql = "INSERT INTO book(isbn,name,author,publisher,location,count) VALUES(?,?,?,?,?,?)";
        PreparedStatement p = c.prepareStatement(sql);
        p.setString(1,b.getIsbn());
        p.setString(2,b.getName());
        p.setString(3,b.getAuthor());
        p.setString(4,b.getPublisher());
        p.setString(5,b.getLocation());
        p.setInt(6,b.getCount());
        p.executeUpdate();
        p.close(); c.close();
    }

    public static List<Book> findAll() throws Exception {
        List<Book> list=new ArrayList<>();
        Connection c=DBUtil.getConnection();
        ResultSet r=c.createStatement().executeQuery("SELECT * FROM book");
        while(r.next()){
            Book b=new Book();
            b.setId(r.getInt("id"));
            b.setIsbn(r.getString("isbn"));
            b.setName(r.getString("name"));
            b.setAuthor(r.getString("author"));
            b.setPublisher(r.getString("publisher"));
            b.setLocation(r.getString("location"));
            b.setCount(r.getInt("count"));
            list.add(b);
        }
        r.close(); c.close();
        return list;
    }

    public static List<Book> search(String name) throws Exception {
        List<Book> list=new ArrayList<>();
        Connection c=DBUtil.getConnection();
        PreparedStatement p=c.prepareStatement("SELECT * FROM book WHERE name LIKE ?");
        p.setString(1,"%"+name+"%");
        ResultSet r=p.executeQuery();
        while(r.next()){
            Book b=new Book();
            b.setId(r.getInt("id"));
            b.setIsbn(r.getString("isbn"));
            b.setName(r.getString("name"));
            b.setAuthor(r.getString("author"));
            b.setPublisher(r.getString("publisher"));
            b.setLocation(r.getString("location"));
            b.setCount(r.getInt("count"));
            list.add(b);
        }
        r.close(); p.close(); c.close();
        return list;
    }

    public static void updateCount(int id,int delta) throws Exception{
        Connection c=DBUtil.getConnection();
        PreparedStatement p=c.prepareStatement("UPDATE book SET count=count+? WHERE id=?");
        p.setInt(1,delta);
        p.setInt(2,id);
        p.executeUpdate();
        p.close(); c.close();
    }
    
 // 根据 ID 删除图书
    public static void deleteById(int id) throws Exception {
        Connection conn = DBUtil.getConnection();
        String sql = "DELETE FROM book WHERE id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        ps.close();
        conn.close();
    }
 // 查询库存
    public static int getCount(int bookId) {
        String sql = "SELECT count FROM book WHERE id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("count");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    // 借书库存 -1
    public static void decrease(int bookId) {
        String sql = "UPDATE book SET count=count-1 WHERE id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 还书库存 +1
    public static void increase(int bookId) {
        String sql = "UPDATE book SET count=count+1 WHERE id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
