/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author User
 */
package coisas; 
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Main {
    public static void main(String[] args) {

        
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("CatalogoPU");
        EntityManager em = emf.createEntityManager();
        
        Curso curso = new Curso();
        curso.setNome("Sistemas para internet");
        curso.setNivel("Tecnologo");
        curso.setCargaHoraria(999);
        curso.setProfessor("Pedro Clarindo");
        curso.setVagas(30);
        curso.setModalidade("Presencial");
        curso.setAtivo(true);

        EntityTransaction tx = em.getTransaction();
        tx.begin();
        em.persist(curso);   // salva o objeto
        tx.commit();         // confirma a transação

        em.close();
        emf.close();

       
    }
}