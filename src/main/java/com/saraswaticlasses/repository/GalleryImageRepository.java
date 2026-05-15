package com.saraswaticlasses.repository;

import com.saraswaticlasses.model.GalleryImage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GalleryImageRepository
extends JpaRepository<GalleryImage, Long> {

}