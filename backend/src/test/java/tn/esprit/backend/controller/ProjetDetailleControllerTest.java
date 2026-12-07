package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ProjetDetailleControllerTest {

    private final IProjetDetailleService service = mock(IProjetDetailleService.class);
    private final ProjetDetailleController controller = new ProjetDetailleController(service);

    @Test
    void addConvertsDtoToEntity() {
        when(service.addProjetDetaille(any())).thenAnswer(inv -> inv.getArgument(0));
        ProjetDetaille saved = controller.addProjetDetaille(new ProjetDetailleDTO(1L, "Pipeline", "Jenkins", 1500.0, null));
        assertThat(saved.getDescription()).isEqualTo("Pipeline");
        verify(service).addProjetDetaille(argThat(e -> e.getId() == 1L));
    }

    @Test
    void updateConvertsDtoToEntity() {
        when(service.updateProjetDetaille(any())).thenAnswer(inv -> inv.getArgument(0));
        ProjetDetaille saved = controller.updateProjetDetaille(new ProjetDetailleDTO(1L, "Pipeline", "Jenkins", 1500.0, null));
        assertThat(saved.getDescription()).isEqualTo("Pipeline");
        verify(service).updateProjetDetaille(argThat(e -> e.getId() == 1L));
    }
}
