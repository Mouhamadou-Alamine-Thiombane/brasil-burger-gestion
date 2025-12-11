package com.brasilburger; 
 
import com.brasilburger.entity.Burger; 
import com.brasilburger.service.BurgerService; 
import com.brasilburger.service.impl.BurgerServiceImpl; 
import jakarta.persistence.EntityManager; 
import jakarta.persistence.EntityManagerFactory; 
import jakarta.persistence.Persistence; 
import org.junit.jupiter.api.*; 
import java.math.BigDecimal; 
import java.util.List; 
 
import static org.junit.jupiter.api.Assertions.*; 
 
@TestInstance(TestInstance.Lifecycle.PER_CLASS) 
public class BurgerServiceTest { 
 
    private EntityManagerFactory emf; 
    private EntityManager em; 
    private BurgerService burgerService; 
 
    @BeforeAll 
    void setUp() { 
        // Utiliser une base de donn�es H2 en m�moire pour les tests 
        emf = Persistence.createEntityManagerFactory("test-pu"); 
        em = emf.createEntityManager(); 
        burgerService = new BurgerServiceImpl(); 
        // Injecter l'EntityManager (simplifi� pour le test) 
    } 
 
    @Test 
    void testCreerBurger() { 
        em.getTransaction().begin(); 
 
        Burger burger = new Burger(); 
        burger.setNom("Test Burger"); 
        burger.setPrix(new BigDecimal("2500.00")); 
        burger.setDescription("Burger de test"); 
 
        em.persist(burger); 
        em.getTransaction().commit(); 
 
        assertNotNull(burger.getId()); 
        assertEquals("Test Burger", burger.getNom()); 
        assertEquals(new BigDecimal("2500.00"), burger.getPrix()); 
    } 
 
    @Test 
    void testListerBurgers() { 
        em.getTransaction().begin(); 
 
        Burger burger1 = new Burger("Burger 1", new BigDecimal("2000.00"), null, "Description 1"); 
        Burger burger2 = new Burger("Burger 2", new BigDecimal("3000.00"), null, "Description 2"); 
 
        em.persist(burger1); 
        em.persist(burger2); 
        em.getTransaction().commit(); 
 
 
        assertFalse(burgers.isEmpty()); 
        assertTrue(burgers.size()); 
    } 
 
    @Test 
    void testArchiverBurger() { 
        em.getTransaction().begin(); 
 
        Burger burger = new Burger("Burger � archiver", new BigDecimal("1500.00"), null, "� archiver"); 
        em.persist(burger); 
        em.getTransaction().commit(); 
 
        em.getTransaction().begin(); 
        burger.setEstArchive(true); 
        em.merge(burger); 
        em.getTransaction().commit(); 
 
        assertTrue(burger.isEstArchive()); 
    } 
 
    @AfterAll 
    void tearDown() { 
            em.close(); 
        } 
            emf.close(); 
        } 
} 