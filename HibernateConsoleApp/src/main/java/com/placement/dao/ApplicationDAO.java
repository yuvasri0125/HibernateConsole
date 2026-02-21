package com.placement.dao;

import java.util.Date;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.placement.bean.Application;
import com.placement.util.HibernateUtil;

public class ApplicationDAO {

    /* ================= SAVE ================= */

    public boolean insertApplication(Application app) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(app);
            tx.commit();
            return true;

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }

    /* ================= FIND BY ID ================= */

    public Application findApplication(int applicationID) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Application.class, applicationID);
        }
    }

    /* ================= UPDATE INTERVIEW ================= */

    public boolean updateApplicationInterview(int applicationID,
                                              Date interviewDate,
                                              String interviewSlot,
                                              String panel,
                                              String status) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            Application app = session.get(Application.class, applicationID);

            if (app != null) {
                app.setInterviewDate(interviewDate);
                app.setInterviewSlot(interviewSlot);
                app.setInterviewPanel(panel);
                app.setApplicationStatus(status);
                session.merge(app);
            }

            tx.commit();
            return true;

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }

    /* ================= UPDATE OUTCOME ================= */

    public boolean updateApplicationOutcome(int applicationID,
                                            String finalOutcome,
                                            String newStatus) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            Application app = session.get(Application.class, applicationID);

            if (app != null) {
                app.setFinalOutcome(finalOutcome);
                app.setApplicationStatus(newStatus);
                session.merge(app);
            }

            tx.commit();
            return true;

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }

    /* ================= CHECK EXISTING APPLICATION ================= */

    public Application findExistingApplication(String studentRegNo,
                                               String companyID) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            String hql = "FROM Application WHERE studentRegNo = :regNo AND companyID = :cid";

            Query<Application> query =
                    session.createQuery(hql, Application.class);

            query.setParameter("regNo", studentRegNo);
            query.setParameter("cid", companyID);

            return query.uniqueResult();
        }
    }

    /* ================= INTERVIEW CONFLICT CHECK ================= */

    public List<Application> findInterviewConflicts(String studentRegNo,
                                                    Date interviewDate,
                                                    String interviewSlot) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            String hql = "FROM Application WHERE studentRegNo = :regNo "
                    + "AND interviewDate = :date "
                    + "AND interviewSlot = :slot";

            Query<Application> query =
                    session.createQuery(hql, Application.class);

            query.setParameter("regNo", studentRegNo);
            query.setParameter("date", interviewDate);
            query.setParameter("slot", interviewSlot);

            return query.list();
        }
    }

    /* ================= ACTIVE APPLICATIONS FOR STUDENT ================= */

    public List<Application> findActiveApplicationsForStudent(String studentRegNo) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            String hql = "FROM Application WHERE studentRegNo = :regNo "
                    + "AND applicationStatus IN ('APPLIED','INTERVIEW_SCHEDULED')";

            Query<Application> query =
                    session.createQuery(hql, Application.class);

            query.setParameter("regNo", studentRegNo);

            return query.list();
        }
    }

    /* ================= ACTIVE APPLICATIONS FOR COMPANY ================= */

    public List<Application> findActiveApplicationsForCompany(String companyID) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            String hql = "FROM Application WHERE companyID = :cid "
                    + "AND applicationStatus IN ('APPLIED','INTERVIEW_SCHEDULED')";

            Query<Application> query =
                    session.createQuery(hql, Application.class);

            query.setParameter("cid", companyID);

            return query.list();
        }
    }
}
