package com.saraswaticlasses.repository;

import com.saraswaticlasses.model.Testimonial;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TestimonialRepository
extends JpaRepository<Testimonial, Integer> {
}