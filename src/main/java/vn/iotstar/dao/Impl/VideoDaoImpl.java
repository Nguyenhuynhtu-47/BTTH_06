package vn.iotstar.dao.Impl;

import java.util.List;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import vn.iotstar.configs.JPAConfig;
import vn.iotstar.dao.VideoDao;
import vn.iotstar.entity.Video;

public class VideoDaoImpl implements VideoDao {

    @Override
    public void insert(Video video) {
        EntityManager em = JPAConfig.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(video);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    @Override
    public void update(Video video) {
        EntityManager em = JPAConfig.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(video);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    @Override
    public void delete(int videoId) {
        EntityManager em = JPAConfig.getEntityManager();
        try {
            em.getTransaction().begin();
            Video video = em.find(Video.class, videoId);
            if (video != null) em.remove(video);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    @Override
    public Video findById(int videoId) {
        EntityManager em = JPAConfig.getEntityManager();
        return em.find(Video.class, videoId);
    }

    @Override
    public List<Video> findAll() {
        EntityManager em = JPAConfig.getEntityManager();
        TypedQuery<Video> query = em.createQuery("SELECT v FROM Video v", Video.class);
        return query.getResultList();
    }

    @Override
    public List<Video> findByTitle(String keyword) {
        EntityManager em = JPAConfig.getEntityManager();
        TypedQuery<Video> query = em.createQuery(
            "SELECT v FROM Video v WHERE v.title LIKE :keyword", Video.class);
        query.setParameter("keyword", "%" + keyword + "%");
        return query.getResultList();
    }
}
