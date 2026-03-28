package com.test1.Springboot_Api.service;


import com.test1.Springboot_Api.entity.Publication;
import com.test1.Springboot_Api.repository.PublicationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PublicationService {
    private final PublicationRepository publicationRepository;
     public PublicationService(PublicationRepository publicationRepository){
         this.publicationRepository=publicationRepository;
     }

     //Creer une publication
    public Publication createPublication(Publication publication){
         publication.setDatePublication(LocalDateTime.now());
         return publicationRepository.save(publication);
    }

      //Supprimer une publication
    public void deletePublication(Long id){
         publicationRepository.deleteById(id);
    }

    //Liste des publications
    public List<Publication> getAllPublications(){
         return publicationRepository.findAll();
    }
    //Avoir une publication
    public Publication getPublicationById(Long id){
         return publicationRepository.findById(id)
                 .orElseThrow(() -> new RuntimeException("Publication Introuvable"));
    }
}
