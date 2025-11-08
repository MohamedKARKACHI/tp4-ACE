package services;

import dao.IDao;
import entities.Equipment;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

import java.util.Date;
import java.util.List;

/**
 * Service class for Equipment entity management
 * Implements CRUD operations and custom queries
 */
public class EquipmentService implements IDao<Equipment> {

    @Override
    public boolean create(Equipment entity) {
        Session session = null;
        Transaction transaction = null;
        boolean success = false;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            session.save(entity);
            transaction.commit();
            success = true;
        } catch (HibernateException e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error creating equipment: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
        }
        return success;
    }

    @Override
    public boolean delete(Equipment entity) {
        Session session = null;
        Transaction transaction = null;
        boolean success = false;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            session.delete(entity);
            transaction.commit();
            success = true;
        } catch (HibernateException e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error deleting equipment: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
        }
        return success;
    }

    @Override
    public boolean update(Equipment entity) {
        Session session = null;
        Transaction transaction = null;
        boolean success = false;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            session.update(entity);
            transaction.commit();
            success = true;
        } catch (HibernateException e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error updating equipment: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
        }
        return success;
    }

    @Override
    public Equipment findById(int id) {
        Session session = null;
        Transaction transaction = null;
        Equipment equipment = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            equipment = session.get(Equipment.class, id);
            transaction.commit();
        } catch (HibernateException e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error finding equipment by ID: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
        }
        return equipment;
    }

    @Override
    public List<Equipment> findAll() {
        Session session = null;
        Transaction transaction = null;
        List<Equipment> equipmentList = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            equipmentList = session.createQuery("FROM Equipment", Equipment.class).list();
            transaction.commit();
        } catch (HibernateException e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error finding all equipment: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
        }
        return equipmentList;
    }

    /**
     * Finds equipment purchased between two dates
     * @param startDate The start date of the range
     * @param endDate The end date of the range
     * @return List of equipment purchased in the date range
     */
    public List<Equipment> findEquipmentByPurchaseDateRange(Date startDate, Date endDate) {
        Session session = null;
        Transaction transaction = null;
        List<Equipment> equipmentList = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            equipmentList = session.getNamedQuery("findEquipmentByPurchaseDateRange")
                    .setParameter("startDate", startDate)
                    .setParameter("endDate", endDate)
                    .list();
            transaction.commit();
        } catch (HibernateException e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error finding equipment by date range: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
        }
        return equipmentList;
    }
}

