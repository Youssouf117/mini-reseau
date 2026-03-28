package com.test1.Springboot_Api.service;


import com.test1.Springboot_Api.entity.Commentaire;
import com.test1.Springboot_Api.entity.Publication;
import com.test1.Springboot_Api.repository.CommentaireRepository;
import com.test1.Springboot_Api.repository.PublicationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CommentaireService {
    private final CommentaireRepository commentaireRepository;
    private final PublicationRepository publicationRepository;

    public CommentaireService(CommentaireRepository commentaireRepository,PublicationRepository publicationRepository){
        this.publicationRepository=publicationRepository;
        this.commentaireRepository=commentaireRepository;
    }

    //Ajouter Commentaire
    public Commentaire addCommentaire(Long publicationId,Commentaire commentaire){
        Publication pub=publicationRepository.findById(publicationId)
                .orElseThrow(() -> new RuntimeException("Publication Introuvable"));
        commentaire.setPublication(pub);
        commentaire.setDateCommentaire(LocalDateTime.now());
        return commentaireRepository.save(commentaire);
    }

    //Supprimer un commentaire
    public void deleteCommentaire(Long id){
        commentaireRepository.deleteById(id);
    }

    //Obtenir tout les commentaires d'une publication
    public List<Commentaire> getCommentairesByPublication(Long publicationId){
        return commentaireRepository.findByPublicationId(publicationId);
    }

    //liste de tout les commentaires
    public List<Commentaire> getAllCommentaires(){
        return commentaireRepository.findAll();
    }
}
