package com.test1.Springboot_Api.controller;

import com.test1.Springboot_Api.entity.Publication;
import com.test1.Springboot_Api.service.PublicationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/publications")
public class PublicationController {
    private final PublicationService publicationService;

    public PublicationController(PublicationService publicationService){
        this.publicationService=publicationService;
    }

    //Creer une publication
    @PostMapping
    public Publication create(@RequestBody Publication publication){
        return publicationService.createPublication(publication);
    }

    //Recuperer toute les publications
    @GetMapping
    public List<Publication> getAll(){
        return publicationService.getAllPublications();
    }

    //Recuperer une publication par ID
    @GetMapping("/{id}")
    public Publication getById(@PathVariable Long id){
        return publicationService.getPublicationById(id);
    }

    //Supprimer une publication
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        publicationService.deletePublication(id);
    }
}
