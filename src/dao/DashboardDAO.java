package dao;

import config.DBConnection;
import java.sql.*;

public class DashboardDAO {

    private final Connection conn = DBConnection.getInstance().getConnection();

    public int countUsers() {
        return getCount("SELECT COUNT(*) FROM users");
    }

    public int countOrganizations() {
        return getCount("SELECT COUNT(*) FROM organizations");
    }

    public int countFamilies() {
        return getCount("SELECT COUNT(*) FROM families");
    }

    public int countServedFamilies() {
        return getCount("SELECT COUNT(DISTINCT family_id) FROM aid_distribution");
    }

    public int countNotServedFamilies() {
        return countFamilies() - countServedFamilies();
    }

    private int getCount(String sql) {
        try (PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return 0;
    }

}
