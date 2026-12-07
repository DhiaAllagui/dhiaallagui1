package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ProjetControllerTest {

    private final IProjetService service = mock(IProjetService.class);
    private final ProjetController controller = new ProjetController(service);

    @Test
    void addConvertsDtoToEntity() {
        when(service.addProjet(any())).thenAnswer(inv -> inv.getArgument(0));
        Projet saved = controller.addProjet(new ProjetDTO(1L, "DevOps"));
        assertThat(saved.getSujet()).isEqualTo("DevOps");
        verify(service).addProjet(argThat(e -> e.getId() == 1L));
    }

    @Test
    void updateConvertsDtoToEntity() {
        when(service.updateProjet(any())).thenAnswer(inv -> inv.getArgument(0));
        Projet saved = controller.updateProjet(new ProjetDTO(1L, "DevOps"));
        assertThat(saved.getSujet()).isEqualTo("DevOps");
        verify(service).updateProjet(argThat(e -> e.getId() == 1L));
    }
}
