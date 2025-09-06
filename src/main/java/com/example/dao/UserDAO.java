package com.example.dao;

import com.example.model.User;
import jakarta.persistence.*;

public class UserDAO {
    private final EntityManagerFactory emf;
    private User currentUser;

    public UserDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public boolean register(String username, String passwordHash) {
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<Long> query = em.createQuery(
                    "SELECT COUNT(u) FROM User u WHERE u.username = :username", Long.class
            );
            query.setParameter("username", username);
            if (query.getSingleResult() > 0) return false;

            EntityTransaction tx = em.getTransaction();
            tx.begin();
            em.persist(new User(username, passwordHash));
            tx.commit();
            return true;
        } finally {
            em.close();
        }
    }

    public User login(String username, String passwordHash) {
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<User> query = em.createQuery(
                    "SELECT u FROM User u WHERE u.username = :username", User.class
            );
            query.setParameter("username", username);
            User user = query.getSingleResult();
            if (user.getPasswordHash().equals(passwordHash)) {
                this.currentUser = user;
                return user;
            }
            return null;
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }

    public void logout() {
        this.currentUser = null;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public boolean isLoggedIn() {
        return currentUser != null;
    }
}
