package com.placement.service;

import java.util.Date;
import java.util.List;

import com.placement.bean.Application;
import com.placement.bean.Company;
import com.placement.bean.Student;
import com.placement.dao.ApplicationDAO;
import com.placement.dao.CompanyDAO;
import com.placement.dao.StudentDAO;
import com.placement.util.EligibilityViolationException;
import com.placement.util.ValidationException;

public class PlacementService {

    private StudentDAO studentDAO = new StudentDAO();
    private CompanyDAO companyDAO = new CompanyDAO();
    private ApplicationDAO applicationDAO = new ApplicationDAO();

    /* ================= STUDENT SERVICES ================= */

    public boolean registerNewStudent(Student student) throws ValidationException {

        validateStudent(student);

        if (studentDAO.findStudent(student.getStudentRegNo()) != null) {
            throw new ValidationException("Student already exists");
        }

        return studentDAO.insertStudent(student);
    }

    public Student viewStudent(String studentRegNo) {
        return studentDAO.findStudent(studentRegNo);
    }

    public List<Student> viewAllStudents() {
        return studentDAO.viewAllStudents();
    }

    public boolean updateStudentStatus(String studentRegNo, String status) {

        if (studentRegNo == null || status == null) {
            return false;
        }

        return studentDAO.updateStudentStatus(studentRegNo, status);
    }

    /* ================= COMPANY SERVICES ================= */

    public boolean registerCompanyDrive(Company company) throws ValidationException {

        validateCompany(company);

        if (companyDAO.findCompany(company.getCompanyID()) != null) {
            throw new ValidationException("Company already exists");
        }

        return companyDAO.insertCompany(company);
    }

    public Company viewCompany(String companyID) {
        return companyDAO.findCompany(companyID);
    }

    public List<Company> viewAllCompanies() {
        return companyDAO.viewAllCompanies();
    }

    public List<Company> viewOpenCompanies() {
        return companyDAO.viewOpenCompanies();
    }

    /* ================= APPLICATION SERVICES ================= */

    public boolean applyForCompany(String studentRegNo,
            String companyID,
            Date appliedDate)
throws ValidationException, EligibilityViolationException {

if (studentRegNo == null || companyID == null || appliedDate == null) {
throw new ValidationException("Invalid application details");
}

Student student = studentDAO.findStudent(studentRegNo);
if (student == null)
throw new ValidationException("Student not found");

Company company = companyDAO.findCompany(companyID);
if (company == null)
throw new ValidationException("Company not found");

if (student.getCgpa().compareTo(company.getMinimumCgpa()) < 0) {
throw new EligibilityViolationException("CGPA criteria not met");
}

if (applicationDAO.findExistingApplication(studentRegNo, companyID) != null) {
throw new ValidationException("Already applied for this company");
}

Application application = new Application();

// ❌ REMOVE ID SETTING
application.setStudentRegNo(studentRegNo);
application.setCompanyID(companyID);
application.setAppliedDate(appliedDate);
application.setApplicationStatus("APPLIED");

return applicationDAO.insertApplication(application);
}

    public boolean scheduleInterview(int applicationID,
                                     Date interviewDate,
                                     String interviewSlot,
                                     String panel)
            throws ValidationException {

        if (interviewDate == null || interviewSlot == null || panel == null) {
            throw new ValidationException("Invalid interview details");
        }

        Application application = applicationDAO.findApplication(applicationID);

        if (application == null)
            throw new ValidationException("Application not found");

        List<Application> conflicts =
                applicationDAO.findInterviewConflicts(
                        application.getStudentRegNo(),
                        interviewDate,
                        interviewSlot);

        if (conflicts != null && !conflicts.isEmpty())
            throw new ValidationException("Interview slot conflict");

        return applicationDAO.updateApplicationInterview(
                applicationID,
                interviewDate,
                interviewSlot,
                panel,
                "INTERVIEW_SCHEDULED");
    }

    public boolean updateFinalOutcome(int applicationID,
                                      String finalOutcome)
            throws ValidationException {

        if (finalOutcome == null) {
            throw new ValidationException("Invalid outcome");
        }

        Application application = applicationDAO.findApplication(applicationID);

        if (application == null)
            throw new ValidationException("Application not found");

        String newStatus;

        switch (finalOutcome.toUpperCase()) {
            case "SELECTED":
                newStatus = "SELECTED";
                break;
            case "REJECTED":
                newStatus = "REJECTED";
                break;
            default:
                newStatus = "WAITLIST";
        }

        return applicationDAO.updateApplicationOutcome(
                applicationID,
                finalOutcome,
                newStatus);
    }

    public List<Application> viewActiveApplicationsForStudent(String studentRegNo) {
        return applicationDAO.findActiveApplicationsForStudent(studentRegNo);
    }

    public List<Application> viewActiveApplicationsForCompany(String companyID) {
        return applicationDAO.findActiveApplicationsForCompany(companyID);
    }

    /* ================= PRIVATE VALIDATION METHODS ================= */

    private void validateStudent(Student student) throws ValidationException {

        if (student == null ||
                student.getStudentRegNo() == null ||
                student.getFullName() == null ||
                student.getBranch() == null ||
                student.getCgpa() == null) {

            throw new ValidationException("Student details missing");
        }
    }

    private void validateCompany(Company company) throws ValidationException {

        if (company == null ||
                company.getCompanyID() == null ||
                company.getCompanyName() == null ||
                company.getMinimumCgpa() == null) {

            throw new ValidationException("Company details missing");
        }
    }
}
