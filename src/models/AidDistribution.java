
package models;

import java.time.LocalDate;

public class AidDistribution {
    private int id;
    private int familyId;
    private int organizationId;
    private int coordinatorId;
    private String aidType;
    private LocalDate distributionDate;

    public AidDistribution() {}

    public AidDistribution(int id, int familyId, int organizationId,
                           int coordinatorId, String aidType, LocalDate distributionDate) {
        this.id = id;
        this.familyId = familyId;
        this.organizationId = organizationId;
        this.coordinatorId = coordinatorId;
        this.aidType = aidType;
        this.distributionDate = distributionDate;
    }
 public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getFamilyId() {
        return familyId;
    }

    public void setFamilyId(int familyId) {
        this.familyId = familyId;
    }

    public int getOrganizationId() {
        return organizationId;
    }

    public void setOrganizationId(int organizationId) {
        this.organizationId = organizationId;
    }
    public int getCoordinatorId() {
        return coordinatorId;
    }

    public void setCoordinatorId(int coordinatorId) {
        this.coordinatorId = coordinatorId;
    }

    public String getAidType() {
        return aidType;
    }

    public void setAidType(String aidType) {
        this.aidType = aidType;
    }

    public LocalDate getDistributionDate() {
        return distributionDate;
    }

    public void setDistributionDate(LocalDate distributionDate) {
        this.distributionDate = distributionDate;
    }
}
