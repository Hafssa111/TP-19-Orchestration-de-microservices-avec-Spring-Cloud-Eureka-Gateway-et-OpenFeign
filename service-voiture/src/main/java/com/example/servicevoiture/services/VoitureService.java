package com.example.servicevoiture.services;

import com.example.servicevoiture.entities.Voiture;
import com.example.servicevoiture.repositories.VoitureRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VoitureService {
    
    @Autowired
    private VoitureRepository voitureRepository;
    
    public Voiture enregistrerVoiture(Voiture voiture) {
        return voitureRepository.save(voiture);
    }
    
    public List<Voiture> getAllVoitures() {
        return voitureRepository.findAll();
    }
    
    public Voiture getVoitureById(Long id) {
        return voitureRepository.findById(id).orElse(null);
    }
    
    public List<Voiture> getVoituresByClientId(Long clientId) {
        return voitureRepository.findByClientId(clientId);
    }
    
    public void deleteVoiture(Long id) {
        voitureRepository.deleteById(id);
    }
    
    public Voiture updateVoiture(Long id, Voiture voiture) {
        Voiture existingVoiture = voitureRepository.findById(id).orElse(null);
        if (existingVoiture != null) {
            existingVoiture.setMarque(voiture.getMarque());
            existingVoiture.setMatricule(voiture.getMatricule());
            existingVoiture.setModel(voiture.getModel());
            existingVoiture.setClientId(voiture.getClientId());
            return voitureRepository.save(existingVoiture);
        }
        return null;
    }
}
