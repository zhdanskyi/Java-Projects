package dao;

import database.HibernateUtils;
import model.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class UserDAO {
    private SessionFactory sessionFactory;

    public UserDAO() {
        this.sessionFactory = HibernateUtils.getSessionFactory();
    }

    public void insertUser(User user) {
        Transaction transaction = null;

        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();

            session.persist(user); // Guarda el objeto

            transaction.commit();
            System.out.println("Usuario insertado correctamente.");
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error en la transacción de UserDAO:");
            e.printStackTrace();
        }
    }
}