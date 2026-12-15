package SqlTest;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SqlTest {

    public static void main(String[] args) {
        String url = "jdbc:mariadb://localhost:3306/lesson1?sslMode=disable";
        String user = "root";
        String password = "";   // XAMPPの初期状態は空

        try (Connection con = DriverManager.getConnection(url, user, password)) {
            System.out.println("接続できました");

         // 保存(INSERT)
            String insertSql = "INSERT INTO unload_record (company, driver, order_no, start_time, finish_time, comment_text) VALUES (?, ?, ?, ?, ?, ?)";
            try (PreparedStatement ps = con.prepareStatement(insertSql)) {
                ps.setString(1, "山田運送");                        // company
                ps.setString(2, "山田 太郎");                       // driver
                ps.setString(3, "ORD-001");                        // order_no
                ps.setTime(4, java.sql.Time.valueOf("09:30:00"));  // start_time
                ps.setTime(5, java.sql.Time.valueOf("10:15:00"));  // finish_time
                ps.setString(6, "JDBCのテストです");                  // comment_text
                ps.executeUpdate();
            }

         // 取得(SELECT)
            String selectSql = "SELECT * FROM unload_record";
            try (PreparedStatement ps = con.prepareStatement(selectSql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    System.out.println(rs.getInt("id") + " / "
                            + rs.getString("company") + " / "
                            + rs.getString("driver") + " / "
                            + rs.getString("order_no") + " / "
                            + rs.getTime("start_time") + " / "
                            + rs.getTime("finish_time") + " / "
                            + rs.getString("comment_text") + " / "
                            + rs.getTimestamp("created_at"));
                
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}