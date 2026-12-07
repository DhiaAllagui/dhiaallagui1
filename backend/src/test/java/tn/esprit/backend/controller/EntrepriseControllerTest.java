package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class EntrepriseControllerTest {

    private final IEntrepriseService service = mock(IEntrepriseService.class);
    private final EntrepriseController controller = new EntrepriseController(service);

    @Test
    void addConvertsDtoToEntity() {
        when(service.addEntreprise(any())).thenAnswer(inv -> inv.getArgument(0));
        Entreprise saved = controller.addEntreprise(new EntrepriseDTO(1L, "Esprit", "Ariana"));
        assertThat(saved.getNom()).isEqualTo("Esprit");
        verify(service).addEntreprise(argThat(e -> e.getId() == 1L));
    }

    @Test
    void updateConvertsDtoToEntity() {
        when(service.updateEntreprise(any())).thenAnswer(inv -> inv.getArgument(0));
        Entreprise saved = controller.updateEntreprise(new EntrepriseDTO(1L, "Esprit", "Ariana"));
        assertThat(saved.getNom()).isEqualTo("Esprit");
        verify(service).updateEntreprise(argThat(e -> e.getId() == 1L));
    }
}
