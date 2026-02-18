package sn.famata.gestion_librerie.Service;

import sn.famata.gestion_librerie.Model.Emprunt;
import sn.famata.gestion_librerie.Model.Livre;
import sn.famata.gestion_librerie.config.FactoryJPA;
import javax.persistence.EntityManager;
import java.util.List;

public class EmpruntService {

    // --- EXISTANT ---
    public boolean isLivreDisponible(int idLivre) {
        EntityManager em = FactoryJPA.getManager();
        try {
            Long count = em.createQuery(
                            "SELECT COUNT(e) FROM Emprunt e WHERE e.livre.idLivre = :idLivre AND e.dateRetour > CURRENT_DATE",
                            Long.class)
                    .setParameter("idLivre", idLivre)
                    .getSingleResult();
            return count == 0;
        } finally {
            em.close();
        }
    }

    public void enregistrer(Emprunt emp) throws Exception {
        if (!isLivreDisponible(emp.getLivre().getIdLivre())) {
            throw new Exception("Désolé, ce livre est déjà emprunté !");
        }

        EntityManager em = FactoryJPA.getManager();
        try {
            em.getTransaction().begin();
            em.persist(emp);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw e;
        } finally { em.close(); }
    }

    // --- NOUVELLE FONCTION : SUPPRESSION ---
    public void supprimer(int id) {
        EntityManager em = FactoryJPA.getManager();
        try {
            em.getTransaction().begin();
            // On cherche l'objet en base pour qu'il soit "géré" (managed) par l'EntityManager
            Emprunt emprunt = em.find(Emprunt.class, id);
            if (emprunt != null) {
                em.remove(emprunt);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    // --- EXISTANT ---
    public List<Livre> getLivresDisponibles() {
        EntityManager em = FactoryJPA.getManager();
        try {
            return em.createQuery(
                    "SELECT l FROM Livre l WHERE l.idLivre NOT IN " +
                            "(SELECT e.livre.idLivre FROM Emprunt e WHERE e.dateRetour > CURRENT_DATE)",
                    Livre.class).getResultList();
        } finally { em.close(); }
    }

    public List<Emprunt> getAllEmprunts() {
        EntityManager em = FactoryJPA.getManager();
        try {
            return em.createQuery("SELECT e FROM Emprunt e JOIN FETCH e.etudiant JOIN FETCH e.livre", Emprunt.class).getResultList();
        } finally { em.close(); }
    }
}