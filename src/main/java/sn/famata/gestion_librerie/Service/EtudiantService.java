package sn.famata.gestion_librerie.Service;

import sn.famata.gestion_librerie.DAO.EtudiantDAO;
import sn.famata.gestion_librerie.Model.Etudiant;
import sn.famata.gestion_librerie.config.FactoryJPA;

import javax.persistence.EntityManager;
import java.util.List;

public class EtudiantService {

    private final EtudiantDAO EDAO;

    public EtudiantService(EtudiantDAO dao) {
        this.EDAO = dao;
    }

    public void ajout(Etudiant etudiant) {
        EntityManager em = FactoryJPA.getManager();
        try {
            em.getTransaction().begin();

            // 1. Persister l'étudiant pour obtenir l'ID (Auto-increment)
            EDAO.ajoutEtudiant(etudiant, em);

            // 2. Générer le matricule : NOM + 2 lettres Prenom + ID
            String nom = etudiant.getNom().trim().toUpperCase();
            String prenom = etudiant.getPrenom().trim();
            String deuxLettres = (prenom.length() >= 2)
                    ? prenom.substring(0, 2).toUpperCase()
                    : prenom.toUpperCase();

            String matriculeGenere = nom + deuxLettres + etudiant.getIdEtudiant();
            etudiant.setMatricule(matriculeGenere);

            // 3. Mettre à jour l'entité avec son matricule
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public void modifier(Etudiant etudiant) {
        EntityManager em = FactoryJPA.getManager();
        try {
            em.getTransaction().begin();
            // Recalcul du matricule au cas où le nom ou prénom ont changé
            String nom = etudiant.getNom().trim().toUpperCase();
            String prenom = etudiant.getPrenom().trim();
            String deuxLettres = (prenom.length() >= 2) ? prenom.substring(0, 2).toUpperCase() : prenom.toUpperCase();
            etudiant.setMatricule(nom + deuxLettres + etudiant.getIdEtudiant());

            em.merge(etudiant);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public void supprimer(int id) {
        EntityManager em = FactoryJPA.getManager();
        try {
            em.getTransaction().begin();
            Etudiant e = em.find(Etudiant.class, id);
            if (e != null) {
                em.remove(e);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public List<Etudiant> getAllEtudiants() {
        EntityManager em = FactoryJPA.getManager();
        try {
            return em.createQuery("SELECT e FROM Etudiant e", Etudiant.class).getResultList();
        } finally {
            em.close();
        }
    }
}