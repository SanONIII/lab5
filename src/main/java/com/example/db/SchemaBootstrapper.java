package com.example.db;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class SchemaBootstrapper {
    public static void bootstrap() {
        try {
            EntityManagerFactory emf = Persistence.createEntityManagerFactory("lab5PU");
            emf.close();
        } catch (Exception e) {
            System.err.println("Ошибка при генерации схемы: " + e.getMessage());
        }
    }
}
