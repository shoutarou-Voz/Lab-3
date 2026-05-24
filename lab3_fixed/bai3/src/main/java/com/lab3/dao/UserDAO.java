package com.lab3.dao;

import com.lab3.model.User;
import com.lab3.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

    /**
     * Kiểm tra đăng nhập.
     * Lưu ý: thực tế nên hash password (BCrypt), ở đây để đơn giản theo DB mẫu.
     */
    public User login(String username, String password) throws SQLException {
        String sql = "SELECT id, username, full_name, role FROM users "
                   + "WHERE username = ? AND password = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new User(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("full_name"),
                        rs.getString("role")
                    );
                }
            }
        }
        return null; // không tìm thấy => sai thông tin
    }
}
