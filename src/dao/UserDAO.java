package dao;

import config.DBConnection;
import models.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    private final Connection conn = DBConnection.getInstance().getConnection();

    public boolean addUser(User user) {

        String sql = "INSERT INTO users (full_name, username, password, email, role, organization_id, photo) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, user.getFullName());
            ps.setString(2, user.getUsername());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getEmail());
            ps.setString(5, user.getRole());
            ps.setInt(6, user.getOrganizationId());

            ps.setString(7, user.getPhoto());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            return false;
        }
    }

    public List<User> getAllUsers() {

        List<User> list = new ArrayList<>();

        String sql = "SELECT * FROM users";

        try (PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                User u = new User();

                u.setId(rs.getInt("id"));
                u.setFullName(rs.getString("full_name"));
                u.setUsername(rs.getString("username"));
                u.setPassword(rs.getString("password"));
                u.setEmail(rs.getString("email"));
                u.setRole(rs.getString("role"));
                u.setOrganizationId(rs.getInt("organization_id"));
                u.setPhoto(rs.getString("photo"));

                list.add(u);
            }

        } catch (Exception e) {
            return list;
        }

        return list;
    }

    public boolean deleteUser(int id) {

        String sql = "DELETE FROM users WHERE id=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean updateUser(User user) {

        String sql = "UPDATE users SET full_name=?, username=?, password=?, email=?, role=?, organization_id=?, photo=? WHERE id=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, user.getFullName());
            ps.setString(2, user.getUsername());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getEmail());
            ps.setString(5, user.getRole());
            ps.setInt(6, user.getOrganizationId());
            ps.setString(7, user.getPhoto());
            ps.setInt(8, user.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            return false;
        }
    }

    public User login(String username, String password) {

        String sql = "SELECT * FROM users WHERE username=? AND password=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                User u = new User();

                u.setId(rs.getInt("id"));
                u.setFullName(rs.getString("full_name"));
                u.setUsername(rs.getString("username"));
                u.setPassword(rs.getString("password"));
                u.setEmail(rs.getString("email"));
                u.setRole(rs.getString("role"));
                u.setOrganizationId(rs.getInt("organization_id"));
                u.setPhoto(rs.getString("photo"));

                return u;
            }

        } catch (Exception e) {
            return null;
        }

        return null;
    }

    // 🔥 REQUIRED FOR PROJECT
    public boolean isUsernameExists(String username) {
        String sql = "SELECT id FROM users WHERE username=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            return ps.executeQuery().next();
        } catch (Exception e) {
            return false;
        }

    }

    public boolean isEmailExists(String email) {
        String sql = "SELECT id FROM users WHERE email=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            return ps.executeQuery().next();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean changePassword(int userId, String oldPass, String newPass) {

        String sql = "SELECT password FROM users WHERE id=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next() && rs.getString("password").equals(oldPass)) {

                String update = "UPDATE users SET password=? WHERE id=?";
                try (PreparedStatement ps2 = conn.prepareStatement(update)) {

                    ps2.setString(1, newPass);
                    ps2.setInt(2, userId);

                    return ps2.executeUpdate() > 0;
                }
            }

        } catch (Exception e) {
            return false;
        }

        return false;
    }

}
