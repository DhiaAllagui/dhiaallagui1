package tn.esprit.backend.dto;

import tn.esprit.backend.entity.Entreprise;

/** Data sent by the client to create or update an Entreprise. */
public record EntrepriseDTO(Long id, String nom, String adresse) {

    public Entreprise toEntity() {
        Entreprise entreprise = new Entreprise();
        entreprise.setId(id);
        entreprise.setNom(nom);
        entreprise.setAdresse(adresse);
        return entreprise;
    }
}
