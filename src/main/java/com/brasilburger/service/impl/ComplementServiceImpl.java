package com.brasilburger.service.impl; 
 
import com.brasilburger.entity.Complement; 
import com.brasilburger.repository.ComplementRepository; 
import com.brasilburger.service.ComplementService; 
import jakarta.enterprise.context.ApplicationScoped; 
import jakarta.inject.Inject; 
import jakarta.transaction.Transactional; 
import java.math.BigDecimal; 
import java.util.List; 
import java.util.Optional; 
 
@ApplicationScoped 
@Transactional 
public class ComplementServiceImpl implements ComplementService { 
 
    @Inject 
    private ComplementRepository complementRepository; 
 
    @Override 
    public Complement createComplement(String nom, BigDecimal prix, String imageUrl) { 
        Complement complement = new Complement(); 
        complement.setNom(nom); 
        complement.setPrix(prix); 
        complement.setImageUrl(imageUrl); 
        return complementRepository.save(complement); 
    } 
 
    @Override 
        return complementRepository.findById(id); 
    } 
 
    @Override 
        return complementRepository.findAll(); 
    } 
 
    @Override 
        return complementRepository.findAllWithArchives(); 
    } 
 
    @Override 
    public Complement updateComplement(Long id, String nom, BigDecimal prix, String imageUrl) { 
        if (optionalComplement.isPresent()) { 
            Complement complement = optionalComplement.get(); 
            complement.setNom(nom); 
            complement.setPrix(prix); 
            complement.setImageUrl(imageUrl); 
            return complementRepository.save(complement); 
        } 
        throw new RuntimeException("Complement non trouv‚ avec l'id: " + id); 
    } 
 
    @Override 
    public void archiveComplement(Long id) { 
        complementRepository.delete(id); 
    } 
 
    @Override 
    public long countComplements() { 
        return complementRepository.count(); 
    } 
} 
