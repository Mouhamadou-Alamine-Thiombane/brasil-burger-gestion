package com.brasilburger.service; 
 
import com.brasilburger.entity.Complement; 
import java.math.BigDecimal; 
import java.util.List; 
import java.util.Optional; 
 
public interface ComplementService { 
    Complement createComplement(String nom, BigDecimal prix, String imageUrl); 
    Complement updateComplement(Long id, String nom, BigDecimal prix, String imageUrl); 
    void archiveComplement(Long id); 
    long countComplements(); 
} 
