package com.test1.Springboot_Api.service;

import com.test1.Springboot_Api.entity.Like;
import com.test1.Springboot_Api.entity.Publication;
import com.test1.Springboot_Api.repository.LikeRepository;
import com.test1.Springboot_Api.repository.PublicationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LikeService {
    private final LikeRepository likeRepository;
    private final PublicationRepository publicationRepository;
    public LikeService(LikeRepository likeRepository, PublicationRepository publicationRepository){
        this.likeRepository=likeRepository;
        this.publicationRepository=publicationRepository;
    }

    // ajouter un like
    public Like addLike(Long publicationId){
        Publication pub=publicationRepository.findById(publicationId)
                .orElseThrow(()->new RuntimeException("Publication introuvale "));
        Like like=new Like();
        like.setPublication(pub);
        return likeRepository.save(like);
    }

    //obtenir les likes d'une publication
    public List<Like> getLikesByPublication(Long publicationId){
        return likeRepository.findByPublicationId(publicationId);
    }

    // Compter les likes d'une publication
    public long countLikes(Long publicationId){
        return likeRepository.countByPublicationId(publicationId);
    }

    //supprimer un like
    public void deleteLike(Long id){
        likeRepository.deleteById(id);
    }
}
