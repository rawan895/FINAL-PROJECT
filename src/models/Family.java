package models;

public class Family {

    private int id;
    private String name;
    private String nationalId;
    private String vulnerabilityLevel;

    public Family() {
    }

    public Family(int id, String name, String nationalId, String vulnerabilityLevel) {
        this.id = id;
        this.name = name;
        this.nationalId = nationalId;
        this.vulnerabilityLevel = vulnerabilityLevel;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNationalId() {
        return nationalId;
    }

    public void setNationalId(String nationalId) {
        this.nationalId = nationalId;
    }

    public String getVulnerabilityLevel() {
        return vulnerabilityLevel;
    }

    public void setVulnerabilityLevel(String vulnerabilityLevel) {
        this.vulnerabilityLevel = vulnerabilityLevel;
    }
}
