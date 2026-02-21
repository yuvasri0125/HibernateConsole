package com.placement.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.placement.bean.Student;
import com.placement.util.HibernateUtil;

public class StudentDAO {

    /* ================= FIND BY ID ================= */

    public Student findStudent(String regNo) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Student.class, regNo);
        }
    }

    /* ================= INSERT ================= */

    public boolean insertStudent(Student student) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();
            session.persist(student);
            tx.commit();

            return true;

        } catch (Exception e) {

            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }

    /* ================= VIEW ALL ================= */

    public List<Student> viewAllStudents() {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            String hql = "FROM Student";
            Query<Student> query = session.createQuery(hql, Student.class);

            return query.list();
        }
    }

    /* ================= UPDATE STATUS ================= */

    public boolean updateStudentStatus(String regNo, String status) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            Student student = session.get(Student.class, regNo);

            if (student != null) {
                student.setStatus(status);
                session.merge(student);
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

    public boolean deleteStudent(String regNo) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            Student student = session.get(Student.class, regNo);

            if (student != null) {
                session.remove(student);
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
