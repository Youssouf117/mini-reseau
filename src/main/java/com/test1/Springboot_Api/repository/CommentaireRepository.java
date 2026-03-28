package com.test1.Springboot_Api.repository;

import com.test1.Springboot_Api.entity.Commentaire;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentaireRepository extends JpaRepository<Commentaire,Long> {
    List<Commentaire> findByPublicationId(Long publicationId);
}

