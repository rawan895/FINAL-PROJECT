package dao;

import config.DBConnection;
import models.AidDistribution;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AidDAO {

    private Connection conn;

    public AidDAO() {
        conn = DBConnection.getInstance().getConnection();
    }

    public boolean isDuplicateAid(int familyId, String aidType) {

        String sql = "SELECT distribution_date FROM aid_distribution "
                + "WHERE family_id=? AND aid_type=? "
                + "ORDER BY distribution_date DESC LIMIT 1";

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, familyId);
            ps.setString(2, aidType);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                LocalDate lastDate = rs.getDate(1).toLocalDate();
                return !lastDate.plusDays(30).isBefore(LocalDate.now());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean addAid(int familyId, int orgId, int coordinatorId,
            String aidType, LocalDate date,
            String vulnerabilityLevel) {

        if ((vulnerabilityLevel.equalsIgnoreCase("MEDIUM")
                || vulnerabilityLevel.equalsIgnoreCase("LOW"))
                && isDuplicateAid(familyId, aidType)) {
            return false;
        }

        String sql = "INSERT INTO aid_distribution "
                + "(family_id, organization_id, coordinator_id, aid_type, distribution_date) "
                + "VALUES (?, ?, ?, ?, ?)";

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, familyId);
            ps.setInt(2, orgId);
            ps.setInt(3, coordinatorId);
            ps.setString(4, aidType);
            ps.setDate(5, Date.valueOf(date));

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public List<AidDistribution> getAllDistributions() {
        List<AidDistribution> list = new ArrayList<>();

        String sql = "SELECT * FROM aid_distribution";

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                AidDistribution a = new AidDistribution();
                a.setId(rs.getInt("id"));
                a.setFamilyId(rs.getInt("family_id"));
                a.setOrganizationId(rs.getInt("organization_id"));
                a.setCoordinatorId(rs.getInt("coordinator_id"));
                a.setAidType(rs.getString("aid_type"));
                a.setDistributionDate(rs.getDate("distribution_date").toLocalDate());
                list.add(a);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

}
