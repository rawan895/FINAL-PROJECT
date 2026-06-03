package dao;

import config.DBConnection;
import models.Family;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FamilyDAO {

    private final Connection conn = DBConnection.getInstance().getConnection();

    public boolean addFamily(Family family) {

        String sql = "INSERT INTO families (name, national_id, vulnerability_level) VALUES (?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, family.getName());
            ps.setString(2, family.getNationalId());
            ps.setString(3, family.getVulnerabilityLevel());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }

    }

    public List<Family> getAllFamilies() {

        List<Family> list = new ArrayList<>();

        String sql = "SELECT * FROM families";

        try (PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Family f = new Family();
                f.setId(rs.getInt("id"));
                f.setName(rs.getString("name"));
                f.setNationalId(rs.getString("national_id"));
                f.setVulnerabilityLevel(rs.getString("vulnerability_level"));
                list.add(f);

            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return list;
    }

    public boolean deleteFamily(int id) {

        String sql = "DELETE FROM families WHERE id=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean updateFamily(Family family) {

        String sql = "UPDATE families SET name=?, national_id=?, vulnerability_level=? WHERE id=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, family.getName());
            ps.setString(2, family.getNationalId());
            ps.setString(3, family.getVulnerabilityLevel());
            ps.setInt(4, family.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            return false;
        }
    }

    public boolean isFamilyExists(String nationalId) {

        String sql = "SELECT id FROM families WHERE national_id=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nationalId);
            return ps.executeQuery().next();

        } catch (Exception e) {
            return false;
        }

    }

    public String getVulnerabilityLevel(int familyId) {

        String sql = "SELECT vulnerability_level FROM families WHERE id=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, familyId);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getString(1);
            }

        } catch (Exception e) {
            return "LOW";
        }

        return "LOW";
    }

    public int countFamilies() {
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM families")) {

            rs.next();
            return rs.getInt(1);

        } catch (Exception e) {
            return 0;
        }
    }

    public int getServedFamiliesCount() {
        return getCount("SELECT COUNT(DISTINCT family_id) FROM aid_distribution");
    }

    private int getCount(String sql) {
        try (PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {
            return 0;
        }
        return 0;
    }

}
