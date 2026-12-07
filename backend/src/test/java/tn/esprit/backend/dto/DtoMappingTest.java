package tn.esprit.backend.dto;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

class DtoMappingTest {

    @Test
    void entrepriseDtoToEntity() {
        Entreprise e = new EntrepriseDTO(1L, "Esprit", "Ariana").toEntity();
        assertThat(e.getId()).isEqualTo(1L);
        assertThat(e.getNom()).isEqualTo("Esprit");
        assertThat(e.getAdresse()).isEqualTo("Ariana");
    }

    @Test
    void equipeDtoToEntityWithEntreprise() {
        Equipe e = new EquipeDTO(2L, "Dev", "Java", new EquipeDTO.EntrepriseRef(1L)).toEntity();
        assertThat(e.getId()).isEqualTo(2L);
        assertThat(e.getNom()).isEqualTo("Dev");
        assertThat(e.getSpecialite()).isEqualTo("Java");
        assertThat(e.getEntreprise()).isNotNull();
        assertThat(e.getEntreprise().getId()).isEqualTo(1L);
    }

    @Test
    void equipeDtoToEntityWithoutEntreprise() {
        assertThat(new EquipeDTO(null, "Dev", "Java", null).toEntity().getEntreprise()).isNull();
        assertThat(new EquipeDTO(null, "Dev", "Java", new EquipeDTO.EntrepriseRef(null)).toEntity().getEntreprise()).isNull();
    }

    @Test
    void projetDtoToEntity() {
        Projet p = new ProjetDTO(3L, "DevOps").toEntity();
        assertThat(p.getId()).isEqualTo(3L);
        assertThat(p.getSujet()).isEqualTo("DevOps");
    }

    @Test
    void projetDetailleDtoToEntity() {
        LocalDate date = LocalDate.of(2026, 12, 7);
        ProjetDetaille p = new ProjetDetailleDTO(4L, "Pipeline", "Jenkins", 1500.0, date).toEntity();
        assertThat(p.getId()).isEqualTo(4L);
        assertThat(p.getDescription()).isEqualTo("Pipeline");
        assertThat(p.getTechnologie()).isEqualTo("Jenkins");
        assertThat(p.getCoutProvisoire()).isEqualTo(1500.0);
        assertThat(p.getDateDebut()).isEqualTo(date);
    }
}
