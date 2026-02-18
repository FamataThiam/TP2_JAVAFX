package sn.famata.gestion_librerie.DAO;

import sn.famata.gestion_librerie.Model.Livre;

import javax.persistence.EntityManager;

public class LivreDAO {
    public void ajoutLivre(Livre l, EntityManager em){
        //EntityManager em= FactoryJPA.getManager();
        // em.getTransaction().begin();
        em.persist(l);
        // em.getTransaction().commit();
    }
}
