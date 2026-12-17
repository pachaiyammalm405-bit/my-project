

package in.kce.wad.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import in.kce.wad.model.User;
import in.kce.wad.util.DBUtil;

public class UserDAO {

    // 1. REGISTER USER
    public boolean register(User user) throws SQLException {

        String sql = "INSERT INTO hospital_users "
                + "(username, password, email, patient_name, "
                + "age, ward, doctor, symptoms) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getEmail());
            ps.setString(4, user.getPatientName());
            ps.setInt(5, user.getAge());
            ps.setString(6, user.getWard());
            ps.setString(7, user.getDoctor());
            ps.setString(8, user.getSymptoms());

            int result = ps.executeUpdate();

            return result > 0;
        }
    }

    // 2. LOGIN USER
    public User login(String username, String password)
            throws SQLException {

        String sql = "SELECT * FROM hospital_users "
                + "WHERE username = ? AND password = ?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    User user = new User();

                    user.setId(rs.getInt("id"));
                    user.setUsername(rs.getString("username"));
                    user.setPassword(rs.getString("password"));
                    user.setEmail(rs.getString("email"));
                    user.setPatientName(
                        rs.getString("patient_name"));
                    user.setAge(rs.getInt("age"));
                    user.setWard(rs.getString("ward"));
                    user.setDoctor(rs.getString("doctor"));
                    user.setSymptoms(rs.getString("symptoms"));

                    return user;
                }
            }
        }

        return null;
    }

    // 3. DISPLAY ALL USERS
    public List<User> getAllUsers() throws SQLException {

        List<User> users = new ArrayList<>();

        String sql = "SELECT * FROM hospital_users ORDER BY id";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                User user = new User();

                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setEmail(rs.getString("email"));
                user.setPatientName(
                    rs.getString("patient_name"));
                user.setAge(rs.getInt("age"));
                user.setWard(rs.getString("ward"));
                user.setDoctor(rs.getString("doctor"));
                user.setSymptoms(rs.getString("symptoms"));

                users.add(user);
            }
        }

        return users;
    }

    // 4. FIND USER BY USERNAME
    public User findByUsername(String username)
            throws SQLException {

        String sql = "SELECT * FROM hospital_users "
                + "WHERE username = ?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    User user = new User();

                    user.setId(rs.getInt("id"));
                    user.setUsername(rs.getString("username"));
                    user.setEmail(rs.getString("email"));
                    user.setPatientName(
                        rs.getString("patient_name"));
                    user.setAge(rs.getInt("age"));
                    user.setWard(rs.getString("ward"));
                    user.setDoctor(rs.getString("doctor"));
                    user.setSymptoms(rs.getString("symptoms"));

                    return user;
                }
            }
        }

        return null;
    }
}
