package com.placement.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.placement.bean.Company;
import com.placement.util.HibernateUtil;

public class CompanyDAO {

    /* ================= FIND BY ID ================= */

    public Company findCompany(String companyID) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Company.class, companyID);
        }
    }

    /* ================= VIEW ALL ================= */

    public List<Company> viewAllCompanies() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            String hql = "FROM Company";
            Query<Company> query = session.createQuery(hql, Company.class);

            return query.list();
        }
    }

    /* ================= VIEW OPEN COMPANIES ================= */

    public List<Company> viewOpenCompanies() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            String hql = "FROM Company WHERE status = 'OPEN'";
            Query<Company> query = session.createQuery(hql, Company.class);

            return query.list();
        }
    }

    /* ================= INSERT ================= */

    public boolean insertCompany(Company company) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();
            session.persist(company);
            tx.commit();

            return true;

        } catch (Exception e) {

            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }

    /* ================= UPDATE STATUS ================= */

    public boolean updateCompanyStatus(String companyID, String status) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            Company company = session.get(Company.class, companyID);

            if (company != null) {
                company.setStatus(status);
                session.merge(company);
            }

            tx.commit();
            return true;

        } catch (Exception e) {

            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }

    /* ================= DELETE ================= */

    public boolean deleteCompany(String companyID) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            Company company = session.get(Company.class, companyID);

            if (company != null) {
                session.remove(company);
            }

            tx.commit();
            return true;

        } catch (Exception e) {

            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }
}
