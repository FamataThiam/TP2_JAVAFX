package sn.famata.gestion_librerie.DAO;

import sn.famata.gestion_librerie.Model.Etudiant;
import javax.persistence.EntityManager;

public class EtudiantDAO {
    public void ajoutEtudiant(Etudiant e, EntityManager em){
        em.persist(e);
    }

    // Tu pourrais ajouter une méthode pour trouver un étudiant par ID plus tard
}