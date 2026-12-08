
package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.ArrayList;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EquipeServiceImplTest {

    private EquipeRepository equipeRepository;
    private EntrepriseRepository entrepriseRepository;
    private ProjetRepository projetRepository;

    private EquipeServiceImpl equipeService;

    @BeforeEach
    void setUp() {
        equipeRepository = mock(EquipeRepository.class);
        entrepriseRepository = mock(EntrepriseRepository.class);
        projetRepository = mock(ProjetRepository.class);

        equipeService = new EquipeServiceImpl(
                equipeRepository,
                entrepriseRepository,
                projetRepository
        );
    }

    @Test
    void assignEquipeToEntreprise_Success() {
        Equipe equipe = new Equipe();
        Entreprise entreprise = new Entreprise();

        when(equipeRepository.findById(1L))
                .thenReturn(Optional.of(equipe));

        when(entrepriseRepository.findById(2L))
                .thenReturn(Optional.of(entreprise));

        when(equipeRepository.save(equipe))
                .thenReturn(equipe);

        Equipe result = equipeService.assignEquipeToEntreprise(1L, 2L);

        assertNotNull(result);
        assertEquals(entreprise, result.getEntreprise());
        verify(equipeRepository).save(equipe);
    }

    @Test
    void assignEquipeToEntreprise_EquipeNotFound() {
        when(equipeRepository.findById(1L))
                .thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> equipeService.assignEquipeToEntreprise(1L, 2L)
        );

        assertEquals("Equipe introuvable", exception.getMessage());
        verify(entrepriseRepository, never()).findById(anyLong());
    }

    @Test
    void assignEquipeToEntreprise_EntrepriseNotFound() {
        Equipe equipe = new Equipe();

        when(equipeRepository.findById(1L))
                .thenReturn(Optional.of(equipe));

        when(entrepriseRepository.findById(2L))
                .thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> equipeService.assignEquipeToEntreprise(1L, 2L)
        );

        assertEquals("Entreprise introuvable", exception.getMessage());
        verify(equipeRepository, never()).save(any(Equipe.class));
    }

    @Test
    void assignEquipeToProjet_Success() {
        Equipe equipe = new Equipe();
        equipe.setProjets(new ArrayList<>());

        Projet projet = new Projet();

        when(equipeRepository.findById(1L))
                .thenReturn(Optional.of(equipe));

        when(projetRepository.findById(3L))
                .thenReturn(Optional.of(projet));

        when(equipeRepository.save(equipe))
                .thenReturn(equipe);

        Equipe result = equipeService.assignEquipeToProjet(1L, 3L);

        assertNotNull(result);
        assertTrue(result.getProjets().contains(projet));
        verify(equipeRepository).save(equipe);
    }

    @Test
    void assignEquipeToProjet_EquipeNotFound() {
        when(equipeRepository.findById(1L))
                .thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> equipeService.assignEquipeToProjet(1L, 3L)
        );

        assertEquals("Equipe introuvable", exception.getMessage());
        verify(projetRepository, never()).findById(anyLong());
    }

    @Test
    void assignEquipeToProjet_ProjetNotFound() {
        Equipe equipe = new Equipe();
        equipe.setProjets(new ArrayList<>());

        when(equipeRepository.findById(1L))
                .thenReturn(Optional.of(equipe));

        when(projetRepository.findById(3L))
                .thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> equipeService.assignEquipeToProjet(1L, 3L)
        );

        assertEquals("Projet introuvable", exception.getMessage());
        verify(equipeRepository, never()).save(any(Equipe.class));
    }
}
