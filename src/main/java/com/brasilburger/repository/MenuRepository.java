package com.brasilburger.repository; 
 
import com.brasilburger.entity.Menu; 
import jakarta.persistence.EntityManager; 
import jakarta.persistence.PersistenceContext; 
import jakarta.persistence.TypedQuery; 
import jakarta.transaction.Transactional; 
import java.util.List; 
import java.util.Optional; 
 
@Transactional 
public class MenuRepository { 
 
    @PersistenceContext 
    private EntityManager entityManager; 
 
    public Menu save(Menu menu) { 
        if (menu.getId() == null) { 
            entityManager.persist(menu); 
            return menu; 
        } else { 
            return entityManager.merge(menu); 
        } 
    } 
 
        Menu menu = entityManager.find(Menu.class, id); 
        return Optional.ofNullable(menu); 
    } 
 
                "SELECT m FROM Menu m WHERE m.estArchive = false ORDER BY m.nom", Menu.class); 
        return query.getResultList(); 
    } 
 
                "SELECT m FROM Menu m ORDER BY m.nom", Menu.class); 
        return query.getResultList(); 
    } 
 
    public void delete(Long id) { 
        Menu menu = entityManager.find(Menu.class, id); 
        if (menu != null) { 
            menu.setEstArchive(true); 
            entityManager.merge(menu); 
        } 
    } 
 
    public long count() { 
                "SELECT COUNT(m) FROM Menu m WHERE m.estArchive = false", Long.class); 
        return query.getSingleResult(); 
    } 
 
                "SELECT m FROM Menu m JOIN m.burgers b WHERE b.id = :burgerId AND m.estArchive = false", Menu.class); 
        query.setParameter("burgerId", burgerId); 
        return query.getResultList(); 
    } 
} 
