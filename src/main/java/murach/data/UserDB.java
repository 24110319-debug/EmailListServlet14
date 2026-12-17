package murach.data;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;
import murach.business.User;

public class UserDB {

    private static String lastError = null;

    public static String getLastError() {
        return lastError;
    }

    public static User selectUser(String email) {
        lastError = null;
        EntityManager em = DBUtil.getEmFactory().createEntityManager();

        try {
            TypedQuery<User> query = em.createQuery(
                    "SELECT u FROM User u WHERE u.email = :email",
                    User.class);

            query.setParameter("email", email);

            return query.getResultStream()
                    .findFirst()
                    .orElse(null);

        } catch (Exception e) {
            lastError = e.getMessage();
            System.out.println(e);
            return null;
        } finally {
            em.close();
        }
    }

    public static boolean emailExists(String email) {
        return selectUser(email) != null;
    }

    public static int insert(User user) {
        lastError = null;

        EntityManager em = DBUtil.getEmFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();

        try {
            transaction.begin();

            em.persist(user);

            transaction.commit();
            return 1;

        } catch (Exception e) {
            lastError = e.getMessage();
            System.out.println(e);

            if (transaction.isActive()) {
                transaction.rollback();
            }

            return 0;
        } finally {
            em.close();
        }
    }

    public static boolean update(User user) {
        lastError = null;

        EntityManager em = DBUtil.getEmFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();

        try {
            transaction.begin();

            em.merge(user);

            transaction.commit();
            return true;

        } catch (Exception e) {
            lastError = e.getMessage();
            System.out.println(e);

            if (transaction.isActive()) {
                transaction.rollback();
            }

            return false;
        } finally {
            em.close();
        }
    }

    public static boolean delete(User user) {
        lastError = null;

        EntityManager em = DBUtil.getEmFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();

        try {
            transaction.begin();

            em.remove(em.merge(user));

            transaction.commit();
            return true;

        } catch (Exception e) {
            lastError = e.getMessage();
            System.out.println(e);

            if (transaction.isActive()) {
                transaction.rollback();
            }

            return false;
        } finally {
            em.close();
        }
    }
}