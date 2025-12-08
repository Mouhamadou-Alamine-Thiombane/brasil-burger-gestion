package com.brasilburger.service.impl; 
 
import com.brasilburger.entity.Burger; 
import com.brasilburger.entity.Complement; 
import com.brasilburger.entity.Menu; 
import com.brasilburger.repository.MenuRepository; 
import com.brasilburger.service.MenuService; 
import jakarta.enterprise.context.ApplicationScoped; 
import jakarta.inject.Inject; 
import jakarta.transaction.Transactional; 
import java.math.BigDecimal; 
import java.util.List; 
import java.util.Optional; 
 
@ApplicationScoped 
@Transactional 
public class MenuServiceImpl implements MenuService { 
 
    @Inject 
    private MenuRepository menuRepository; 
 
    @Override 
        Menu menu = new Menu(); 
        menu.setNom(nom); 
        menu.setImageUrl(imageUrl); 
        menu.setBurgers(burgers); 
        menu.setComplements(complements); 
        return menuRepository.save(menu); 
    } 
 
    @Override 
        return menuRepository.findById(id); 
    } 
 
    @Override 
        return menuRepository.findAll(); 
    } 
 
    @Override 
        return menuRepository.findAllWithArchives(); 
    } 
 
    @Override 
        if (optionalMenu.isPresent()) { 
            Menu menu = optionalMenu.get(); 
            menu.setNom(nom); 
            menu.setImageUrl(imageUrl); 
            menu.setBurgers(burgers); 
            menu.setComplements(complements); 
            return menuRepository.save(menu); 
        } 
        throw new RuntimeException("Menu non trouv‚ avec l'id: " + id); 
    } 
 
    @Override 
    public void archiveMenu(Long id) { 
        menuRepository.delete(id); 
    } 
 
    @Override 
    public long countMenus() { 
        return menuRepository.count(); 
    } 
 
    @Override 
    public BigDecimal getPrixMenu(Long id) { 
        if (optionalMenu.isPresent()) { 
            return optionalMenu.get().getPrixTotal(); 
        } 
        return BigDecimal.ZERO; 
    } 
 
    @Override 
        return menuRepository.findByBurgerId(burgerId); 
    } 
} 
