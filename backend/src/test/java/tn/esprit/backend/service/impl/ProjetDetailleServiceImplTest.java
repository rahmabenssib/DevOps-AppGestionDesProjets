
package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock
    private ProjetDetailleRepository projetDetailleRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetDetailleServiceImpl projetDetailleService;

    // Test 1 : Affectation réussie
    @Test
    void assignProjetDetailleToProjetSuccess() {

        ProjetDetaille detaille = mock(ProjetDetaille.class);
        Projet projet = mock(Projet.class);

        when(projetDetailleRepository.findById(1L))
                .thenReturn(Optional.of(detaille));

        when(projetRepository.findById(2L))
                .thenReturn(Optional.of(projet));

        when(projetDetailleRepository.save(detaille))
                .thenReturn(detaille);

        ProjetDetaille result =
                projetDetailleService.assignProjetDetailleToProjet(1L, 2L);

        verify(detaille).setProjet(projet);
        verify(projetDetailleRepository).save(detaille);

        assertSame(detaille, result);
    }

    // Test 2 : Projet détaillé introuvable
    @Test
    void assignProjetDetailleToProjetDetailleNotFound() {

        when(projetDetailleRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> projetDetailleService
                        .assignProjetDetailleToProjet(1L, 2L));

        verify(projetDetailleRepository, never()).save(any());
    }

    // Test 3 : Projet introuvable
    @Test
    void assignProjetDetailleToProjetProjetNotFound() {

        ProjetDetaille detaille = mock(ProjetDetaille.class);

        when(projetDetailleRepository.findById(1L))
                .thenReturn(Optional.of(detaille));

        when(projetRepository.findById(2L))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> projetDetailleService
                        .assignProjetDetailleToProjet(1L, 2L));

        verify(projetDetailleRepository, never()).save(any());
    }
}
