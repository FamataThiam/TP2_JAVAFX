package sn.famata.gestion_librerie.Model;

import lombok.Data;
import lombok.ToString;

import javax.persistence.*;
import java.util.List;

@Data
@Entity
public class Livre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idLivre;

    private String isbn;
    private String titre;
    private String auteur;
    private boolean disponibilite=true;

    @OneToMany(mappedBy = "livre", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @ToString.Exclude
    private List<Emprunt> empruntList;


}
