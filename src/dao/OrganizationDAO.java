package dao;

import config.DBConnection;
import models.Organization;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrganizationDAO {

    private final Connection conn = DBConnection.getInstance().getConnection();

    public boolean addOrganization(Organization org) {

        String sql = "INSERT INTO organizations (name, type, contact_info) VALUES (?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, org.getName());
            ps.setString(2, org.getType());
            ps.setString(3, org.getContactInfo());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            return false;
        }
    }

    public List<Organization> getAllOrganizations() {

        List<Organization> list = new ArrayList<>();

        String sql = "SELECT * FROM organizations";

        try (PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Organization o = new Organization();
                o.setId(rs.getInt("id"));
                o.setName(rs.getString("name"));
                o.setType(rs.getString("type"));

                o.setContactInfo(rs.getString("contact_info"));
                list.add(o);
            }

        } catch (Exception e) {
            return list;
        }

        return list;
    }

    public boolean updateOrganization(Organization org) {

        String sql = "UPDATE organizations SET name=?, type=?, contact_info=? WHERE id=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, org.getName());
            ps.setString(2, org.getType());
            ps.setString(3, org.getContactInfo());
            ps.setInt(4, org.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            return false;
        }
    }

    public boolean deleteOrganization(int id) {

        String sql = "DELETE FROM organizations WHERE id=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            return false;
        }
    }

}
