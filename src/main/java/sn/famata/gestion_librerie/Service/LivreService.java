package sn.famata.gestion_librerie.Service;

import sn.famata.gestion_librerie.DAO.LivreDAO;
import sn.famata.gestion_librerie.Model.Livre;
import sn.famata.gestion_librerie.config.FactoryJPA;

import javax.persistence.EntityManager;
import java.util.List;

public class LivreService {
    private final LivreDAO Ldao;
    public LivreService(LivreDAO dao) { this.Ldao = dao; }

    public void ajout(Livre livre){
        EntityManager em = FactoryJPA.getManager();
        try {
            em.getTransaction().begin();
            Ldao.ajoutLivre(livre, em);
            em.getTransaction().commit();
        } catch (Exception e){
            em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public List<Livre> getAllLivres() {
        EntityManager em = FactoryJPA.getManager();
        List<Livre> livres;
        try {
            livres = em.createQuery("SELECT l FROM Livre l", Livre.class).getResultList();
        } finally {
            em.close();
        }
        return livres;
    }


}

