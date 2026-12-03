package fr.demo.taches;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TacheServiceTest {
    @Mock
    TacheRepository repository;

    @InjectMocks
    TacheService service;

    @Test
    void refuseUnTitreVide() {
        assertThrows(IllegalArgumentException.class, () -> service.ajouter(" "));
        verify(repository, never()).save(any());
    }

    @Test
    void enleveLesEspacesAutourDuTitre() {
        when(repository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));

        Tache tache = service.ajouter(" Relire les cours ");
        assertEquals("Relire les cours", tache.getTitre());
    }
}
