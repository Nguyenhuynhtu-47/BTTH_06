package vn.iotstar.dao.Impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;
import vn.iotstar.dao.UserDao;
import vn.iotstar.entity.User;
import vn.iotstar.utils.JpaUtils;
import java.util.List;

import org.mindrot.jbcrypt.BCrypt; // cần thêm thư viện bcrypt

public class UserDaoImpl implements UserDao {

	@Override
	public User findByUsernameAndPassword(String username, String password) {
	    EntityManager em = JpaUtils.getEntityManager();
	    try {
	        String jpql = "SELECT u FROM User u WHERE u.username = :username";
	        TypedQuery<User> query = em.createQuery(jpql, User.class);
	        query.setParameter("username", username);

	        List<User> list = query.getResultList();
	        if (list.isEmpty()) {
	            return null; // Không tìm thấy username
	        }

	        User user = list.get(0);
	        String storedPass = user.getPassword();

	        // Nếu mật khẩu trong DB đã hash bằng BCrypt
	        if (storedPass != null && storedPass.startsWith("$2a$")) {
	            if (!BCrypt.checkpw(password, storedPass)) {
	                return null; // Sai mật khẩu
	            }
	        } else {
	            // Plain text (chỉ dùng để test, KHÔNG dùng production)
	            if (!password.equals(storedPass)) {
	                return null; // Sai mật khẩu
	            }
	        }

	        return user;
	    } catch (Exception e) {
	        e.printStackTrace();
	        return null;
	    } finally {
	        em.close();
	    }
	}

    @Override
    public User findByEmail(String email) {
        if (email == null) return null;
        EntityManager em = JpaUtils.getEntityManager();
        try {
            String jpql = "SELECT u FROM User u WHERE u.email = :email";
            TypedQuery<User> query = em.createQuery(jpql, User.class);
            query.setParameter("email", email);
            List<User> list = query.getResultList();
            return list.isEmpty() ? null : list.get(0);
        } catch (Exception e) {
            return null;
        } finally {
            em.close();
        }
    }

    @Override
    public void save(User user) {
        if (user == null) return;
        // Hash password trước khi lưu
        user.setPassword(BCrypt.hashpw(user.getPassword(), BCrypt.gensalt()));

        EntityManager em = JpaUtils.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(user);
            tx.commit();
        } catch (Exception e) {
            tx.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
}
