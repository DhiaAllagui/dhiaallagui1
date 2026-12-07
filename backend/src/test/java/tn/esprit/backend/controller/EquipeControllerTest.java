package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class EquipeControllerTest {

    private final IEquipeService service = mock(IEquipeService.class);
    private final EquipeController controller = new EquipeController(service);

    @Test
    void addConvertsDtoToEntity() {
        when(service.addEquipe(any())).thenAnswer(inv -> inv.getArgument(0));
        Equipe saved = controller.addEquipe(new EquipeDTO(1L, "Dev", "Java", null));
        assertThat(saved.getNom()).isEqualTo("Dev");
        verify(service).addEquipe(argThat(e -> e.getId() == 1L));
    }

    @Test
    void updateConvertsDtoToEntity() {
        when(service.updateEquipe(any())).thenAnswer(inv -> inv.getArgument(0));
        Equipe saved = controller.updateEquipe(new EquipeDTO(1L, "Dev", "Java", null));
        assertThat(saved.getNom()).isEqualTo("Dev");
        verify(service).updateEquipe(argThat(e -> e.getId() == 1L));
    }
}
