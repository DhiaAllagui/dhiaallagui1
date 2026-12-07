package tn.esprit.backend.dto;

import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;

/** Data sent by the client to create or update an Equipe. */
public record EquipeDTO(Long id, String nom, String specialite, EntrepriseRef entreprise) {

    /** Reference to an existing Entreprise, by id only. */
    public record EntrepriseRef(Long id) {
    }

    public Equipe toEntity() {
        Equipe equipe = new Equipe();
        equipe.setId(id);
        equipe.setNom(nom);
        equipe.setSpecialite(specialite);
        if (entreprise != null && entreprise.id() != null) {
            Entreprise ref = new Entreprise();
            ref.setId(entreprise.id());
            equipe.setEntreprise(ref);
        }
        return equipe;
    }
}
