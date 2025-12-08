package com.brasilburger.service; 
 
import com.brasilburger.entity.Burger; 
import com.brasilburger.entity.Complement; 
import com.brasilburger.entity.Menu; 
import java.math.BigDecimal; 
import java.util.List; 
import java.util.Optional; 
 
public interface MenuService { 
    void archiveMenu(Long id); 
    long countMenus(); 
    BigDecimal getPrixMenu(Long id); 
} 
