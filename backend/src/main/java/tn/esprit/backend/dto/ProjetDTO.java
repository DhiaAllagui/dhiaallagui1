package tn.esprit.backend.dto;

import tn.esprit.backend.entity.Projet;

/** Data sent by the client to create or update a Projet. */
public record ProjetDTO(Long id, String sujet) {

    public Projet toEntity() {
        Projet projet = new Projet();
        projet.setId(id);
        projet.setSujet(sujet);
        return projet;
    }
}
