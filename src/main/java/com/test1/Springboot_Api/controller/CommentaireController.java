package com.test1.Springboot_Api.controller;

import com.test1.Springboot_Api.entity.Commentaire;
import com.test1.Springboot_Api.service.CommentaireService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/commentaires")
public class CommentaireController {
    private final CommentaireService commentaireService;
    public CommentaireController(CommentaireService commentaireService){
        this.commentaireService =commentaireService;
    }
    //Avoir les commentaires d'une publication
    @GetMapping("/{publicationId}")
    public List<Commentaire> getCommentaires(@PathVariable Long publicationId){
        return commentaireService.getCommentairesByPublication(publicationId);
    }

    @PostMapping("/{publicationId}")
    public Commentaire addCommentaire(@PathVariable Long publicationId,@RequestBody Commentaire commentaire){
        return commentaireService.addCommentaire(publicationId,commentaire);
    }
}
