package com.test1.Springboot_Api.repository;

import com.test1.Springboot_Api.entity.Publication;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PublicationRepository extends JpaRepository<Publication,Long> {
}
