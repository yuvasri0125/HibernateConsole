package com.placement.bean;

import java.math.BigDecimal;
import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Table(name = "Company")
public class Company {

    @Id
    @Column(name = "companyID", nullable = false)
    private String companyID;

    @Column(name = "companyName", nullable = false)
    private String companyName;

    @Column(name = "jobRole", nullable = false)
    private String jobRole;

    @Column(name = "ctcLpa", nullable = false)
    private BigDecimal ctcLpa;

    @Column(name = "eligibleBranches", nullable = false)
    private String eligibleBranches;

    @Column(name = "minimumCgpa", nullable = false)
    private BigDecimal minimumCgpa;

    @Temporal(TemporalType.DATE)
    @Column(name = "driveDate", nullable = false)
    private Date driveDate;

    @Column(name = "status", nullable = false)
    private String status;

    // Getters and Setters

    public String getCompanyID() {
        return companyID;
    }

    public void setCompanyID(String companyID) {
        this.companyID = companyID;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getJobRole() {
        return jobRole;
    }

    public void setJobRole(String jobRole) {
        this.jobRole = jobRole;
    }

    public BigDecimal getCtcLpa() {
        return ctcLpa;
    }

    public void setCtcLpa(BigDecimal ctcLpa) {
        this.ctcLpa = ctcLpa;
    }

    public String getEligibleBranches() {
        return eligibleBranches;
    }

    public void setEligibleBranches(String eligibleBranches) {
        this.eligibleBranches = eligibleBranches;
    }

    public BigDecimal getMinimumCgpa() {
        return minimumCgpa;
    }

    public void setMinimumCgpa(BigDecimal minimumCgpa) {
        this.minimumCgpa = minimumCgpa;
    }

    public Date getDriveDate() {
        return driveDate;
    }

    public void setDriveDate(Date driveDate) {
        this.driveDate = driveDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
