package com.placement.app;

import java.math.BigDecimal;

import com.placement.bean.Company;
import com.placement.bean.Student;
import com.placement.service.PlacementService;
import com.placement.util.EligibilityViolationException;
import com.placement.util.ValidationException;

public class PlacementMain {

    private static PlacementService service = new PlacementService();

    public static void main(String[] args) {

        System.out.println("=== Campus Placement Management Console (Hibernate) ===");

        try {

            Student s = new Student();
            s.setStudentRegNo("21CSE050");
            s.setFullName("Meenakshi Rao");
            s.setBranch("CSE");
            s.setCurrentSemester(7);
            s.setCgpa(new BigDecimal("8.75"));
            s.setEmail("21cse050@college.edu");
            s.setMobile("9998887771");
            s.setStatus("ACTIVE");

            boolean studentOk = service.registerNewStudent(s);
            System.out.println(studentOk ? "STUDENT REGISTERED"
                    : "STUDENT REGISTRATION FAILED");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {

            Company c = new Company();
            c.setCompanyID("CMP010");
            c.setCompanyName("CodeCraft Labs Pvt Ltd");
            c.setJobRole("Software Engineer - Trainee");
            c.setCtcLpa(new BigDecimal("6.00"));
            c.setEligibleBranches("CSE,IT");
            c.setMinimumCgpa(new BigDecimal("7.50"));
            c.setDriveDate(new java.sql.Date(System.currentTimeMillis()));
            c.setStatus("OPEN");

            boolean companyOk = service.registerCompanyDrive(c);
            System.out.println(companyOk ? "COMPANY REGISTERED"
                    : "COMPANY REGISTRATION FAILED");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {

            boolean appOk = service.applyForCompany(
                    "21CSE050",
                    "CMP010",
                    new java.sql.Date(System.currentTimeMillis())
            );

            System.out.println(appOk ? "APPLICATION SUBMITTED"
                    : "APPLICATION FAILED");

        } catch (EligibilityViolationException e) {
            System.out.println("Eligibility Error: " + e.getMessage());
        } catch (ValidationException e) {
            System.out.println("Validation Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        System.out.println("=== Process Completed ===");
    }
}
