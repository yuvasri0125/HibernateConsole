package com.placement.bean;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
@Table(name = "Application")
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "applicationID", nullable = false)
    private int applicationID;

    @Column(name = "studentRegNo", nullable = false)
    private String studentRegNo;

    @Column(name = "companyID", nullable = false)
    private String companyID;

    @Column(name = "appliedDate", nullable = false)
    private Date appliedDate;

    @Column(name = "applicationStatus", nullable = false)
    private String applicationStatus;

    @Column(name = "interviewDate")
    private Date interviewDate;

    @Column(name = "interviewSlot")
    private String interviewSlot;

    @Column(name = "interviewPanel")
    private String interviewPanel;

    @Column(name = "finalOutcome")
    private String finalOutcome;

    // Getters and Setters
    public int getApplicationID() {
        return applicationID;
    }

    public void setApplicationID(int applicationID) {
        this.applicationID = applicationID;
    }

    public String getStudentRegNo() {
        return studentRegNo;
    }

    public void setStudentRegNo(String studentRegNo) {
        this.studentRegNo = studentRegNo;
    }

    public String getCompanyID() {
        return companyID;
    }

    public void setCompanyID(String companyID) {
        this.companyID = companyID;
    }

    public Date getAppliedDate() {
        return appliedDate;
    }

    public void setAppliedDate(Date appliedDate) {
        this.appliedDate = appliedDate;
    }

    public String getApplicationStatus() {
        return applicationStatus;
    }

    public void setApplicationStatus(String applicationStatus) {
        this.applicationStatus = applicationStatus;
    }

    public Date getInterviewDate() {
        return interviewDate;
    }

    public void setInterviewDate(Date interviewDate) {
        this.interviewDate = interviewDate;
    }

    public String getInterviewSlot() {
        return interviewSlot;
    }

    public void setInterviewSlot(String interviewSlot) {
        this.interviewSlot = interviewSlot;
    }

    public String getInterviewPanel() {
        return interviewPanel;
    }

    public void setInterviewPanel(String interviewPanel) {
        this.interviewPanel = interviewPanel;
    }

    public String getFinalOutcome() {
        return finalOutcome;
    }

    public void setFinalOutcome(String finalOutcome) {
        this.finalOutcome = finalOutcome;
    }
}
