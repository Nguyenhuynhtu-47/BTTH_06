package vn.iotstar.utils;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JpaUtils {
    private static final EntityManagerFactory emf;

    static {
        emf = Persistence.createEntityManagerFactory("dataSource");
    }

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
}
