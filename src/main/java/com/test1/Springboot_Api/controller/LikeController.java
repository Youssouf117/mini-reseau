package com.test1.Springboot_Api.controller;

import com.test1.Springboot_Api.entity.Like;
import com.test1.Springboot_Api.service.LikeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/likes")
public class LikeController {
    private final LikeService likeService;
    public LikeController(LikeService likeService){
        this.likeService=likeService;
    }
      //Get likes par publication
    @GetMapping("/{publicationId}")
    public List<Like> getLikes(@PathVariable Long publicationId){
        return likeService.getLikesByPublication(publicationId);
    }

    //ajouter un like
    @PostMapping("/{publicationId}")
    public Like addLike(@PathVariable Long publicationId){
        return likeService.addLike(publicationId);
    }

    //Compter les likes d'une publication
    @GetMapping("/count/{publicationId}")
    public long countLikes(@PathVariable Long publicationId){
        return likeService.countLikes(publicationId);
    }
}
