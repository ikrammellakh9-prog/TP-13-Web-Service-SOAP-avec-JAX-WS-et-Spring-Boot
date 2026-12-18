package com.example.demo;

import com.example.demo.entities.Compte;
import com.example.demo.entities.TypeCompte;
import com.example.demo.repositories.CompteRepository;
import com.example.demo.ws.CompteSoapService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class SoapServiceTest {

    @Autowired
    private CompteSoapService compteSoapService;

    @Autowired
    private CompteRepository compteRepository;

    @BeforeEach
    void setUp() {
        compteRepository.deleteAll();
    }

    @Test
    void testCreateCompte() {
        Compte created = compteSoapService.createCompte(4000.0, TypeCompte.COURANT);

        assertNotNull(created);
        assertNotNull(created.getId());
        assertEquals(4000.0, created.getSolde());
        assertEquals(TypeCompte.COURANT, created.getType());
        assertNotNull(created.getDateCreation());
    }

    @Test
    void testGetComptes() {
        compteSoapService.createCompte(4000.0, TypeCompte.COURANT);
        compteSoapService.createCompte(8500.0, TypeCompte.EPARGNE);

        List<Compte> comptes = compteSoapService.getComptes();
        assertEquals(2, comptes.size());
    }

    @Test
    void testGetCompteById() {
        Compte created = compteSoapService.createCompte(2500.0, TypeCompte.EPARGNE);

        Compte found = compteSoapService.getCompteById(created.getId());
        assertNotNull(found);
        assertEquals(created.getId(), found.getId());
        assertEquals(2500.0, found.getSolde());
        assertEquals(TypeCompte.EPARGNE, found.getType());

        assertNull(compteSoapService.getCompteById(9999L));
    }

    @Test
    void testDeleteCompte() {
        Compte created = compteSoapService.createCompte(1200.0, TypeCompte.COURANT);

        assertTrue(compteSoapService.deleteCompte(created.getId()));
        assertFalse(compteSoapService.deleteCompte(created.getId()));
        assertNull(compteSoapService.getCompteById(created.getId()));
    }
}
