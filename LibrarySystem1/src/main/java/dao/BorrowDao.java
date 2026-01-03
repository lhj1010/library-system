package dao;

import entity.Borrow;
import dao.DBUtil;

import java.sql.*;
import java.util.*;

public class BorrowDao {

    // 借书
    public static void borrow(int bookId, int readerId) throws Exception {
        Connection c = DBUtil.getConnection();
        PreparedStatement p = c.prepareStatement(
            "INSERT INTO borrow(book_id, reader_id, borrow_date) VALUES(?,?,CURDATE())"
        );
        p.setInt(1, bookId);
        p.setInt(2, readerId);
        p.executeUpdate();
        p.close();
        c.close();
    }

    // 还书
    public static void returnBook(int borrowId) throws Exception {
        Connection c = DBUtil.getConnection();
        PreparedStatement p = c.prepareStatement(
            "UPDATE borrow SET return_date=CURDATE() WHERE id=?"
        );
        p.setInt(1, borrowId);
        p.executeUpdate();
        p.close();
        c.close();
    }

    // 查询所有借阅记录
    public static List<Borrow> findAll() throws Exception {
        List<Borrow> list = new ArrayList<>();
        Connection c = DBUtil.getConnection();
        ResultSet r = c.createStatement().executeQuery("SELECT * FROM borrow");
        while (r.next()) {
            Borrow b = new Borrow();
            b.setId(r.getInt("id"));
            b.setBookId(r.getInt("book_id"));
            b.setReaderId(r.getInt("reader_id"));
            b.setBorrowDate(r.getString("borrow_date"));
            b.setReturnDate(r.getString("return_date"));
            list.add(b);
        }
        r.close();
        c.close();
        return list;
    }
 // 综合统计（按图书）
    public static List<String[]> statsSummary() throws Exception {

        List<String[]> list = new ArrayList<>();
        Connection c = DBUtil.getConnection();

        String sql =
            "SELECT b.name AS bookName, " +
            "COUNT(br.id) AS total, " +
            "SUM(CASE WHEN br.return_date IS NOT NULL THEN 1 ELSE 0 END) AS returned, " +
            "SUM(CASE WHEN br.return_date IS NULL THEN 1 ELSE 0 END) AS unreturned " +
            "FROM borrow br " +
            "JOIN book b ON br.book_id = b.id " +
            "GROUP BY b.name";

        ResultSet rs = c.createStatement().executeQuery(sql);

        while (rs.next()) {
            list.add(new String[]{
                rs.getString("bookName"),
                rs.getString("total"),
                rs.getString("returned"),
                rs.getString("unreturned")
            });
        }

        rs.close();
        c.close();
        return list;
    }

}
