package com.test1.Springboot_Api.repository;

import com.test1.Springboot_Api.entity.Like;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LikeRepository extends JpaRepository<Like,Long> {
   List<Like>  findByPublicationId(Long publicationId);
   long countByPublicationId(Long publicationId);
}
