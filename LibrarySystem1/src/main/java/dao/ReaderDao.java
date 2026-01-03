package dao;

import entity.Reader;
import dao.DBUtil;

import java.sql.*;
import java.util.*;

public class ReaderDao {

    // 添加用户
    public static void add(Reader r) throws Exception {
        Connection c = DBUtil.getConnection();
        PreparedStatement p = c.prepareStatement(
                "INSERT INTO reader(username) VALUES(?)");
        p.setString(1, r.getUsername());
        p.executeUpdate();
        p.close();
        c.close();
    }

    // 查询所有用户
    public static List<Reader> findAll() throws Exception {
        List<Reader> list = new ArrayList<>();
        Connection c = DBUtil.getConnection();
        ResultSet r = c.createStatement().executeQuery(
                "SELECT * FROM reader");

        while (r.next()) {
            Reader re = new Reader();
            re.setId(r.getInt("id"));
            re.setUsername(r.getString("username"));
            list.add(re);
        }

        r.close();
        c.close();
        return list;
    }
 // 按用户名查询用户（支持模糊查询）
    public static List<Reader> search(String username) throws Exception {
        List<Reader> list = new ArrayList<>();
        Connection c = DBUtil.getConnection();

        PreparedStatement p = c.prepareStatement(
            "SELECT * FROM reader WHERE username LIKE ?"
        );
        p.setString(1, "%" + username + "%");

        ResultSet r = p.executeQuery();
        while (r.next()) {
            Reader re = new Reader();
            re.setId(r.getInt("id"));
            re.setUsername(r.getString("username"));
            list.add(re);
        }

        r.close();
        p.close();
        c.close();
        return list;
    }
    // ✅ 删除用户（新增）
    public static void deleteById(int id) throws Exception {
        Connection c = DBUtil.getConnection();
        PreparedStatement p = c.prepareStatement(
                "DELETE FROM reader WHERE id=?");
        p.setInt(1, id);
        p.executeUpdate();
        p.close();
        c.close();
    }

}
