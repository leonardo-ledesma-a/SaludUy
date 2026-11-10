package logica;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;


import java.util.List;

public class PruebaTablas {

    public static void main(String[] args) {

        EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("SaludUyPU");

        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();


        em.getTransaction().commit();
        List<?> tablas = em.createNativeQuery(
            "SELECT TABLE_NAME FROM INFORMATION_SCHEMA.TABLES " +
            "WHERE TABLE_SCHEMA = 'PUBLIC' " +
            "AND TABLE_TYPE = 'BASE TABLE' " +
            "ORDER BY TABLE_NAME"
        ).getResultList();

        System.out.println("TABLAS CREADAS:");
        for (Object tabla : tablas) {
            System.out.println(tabla);
        }
        List<?> claves = em.createNativeQuery(
        	    "SELECT TABLE_NAME, COLUMN_NAME, CONSTRAINT_NAME " +
        	    "FROM INFORMATION_SCHEMA.KEY_COLUMN_USAGE " +
        	    "WHERE TABLE_SCHEMA = 'PUBLIC' " +
        	    "ORDER BY TABLE_NAME, CONSTRAINT_NAME"
        	).getResultList();

        	for (Object fila : claves) {
        	    System.out.println(java.util.Arrays.toString((Object[]) fila));
        	}
        em.close();
        emf.close();
    }

}