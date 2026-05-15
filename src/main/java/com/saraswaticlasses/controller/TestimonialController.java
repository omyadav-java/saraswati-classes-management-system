package com.saraswaticlasses.controller;

import com.saraswaticlasses.model.Testimonial;
import com.saraswaticlasses.repository.TestimonialRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TestimonialController {

    @Autowired
    private TestimonialRepository repo;

    // SAVE TESTIMONIAL

    @PostMapping("/saveTestimonial")
    public Testimonial saveTestimonial(
            @RequestBody Testimonial testimonial) {

        return repo.save(testimonial);
    }

    // GET ALL TESTIMONIALS

    @GetMapping("/allTestimonials")
    public List<Testimonial> getAllTestimonials() {

        return repo.findAll();
    }

    // DELETE TESTIMONIAL

    @DeleteMapping("/deleteTestimonial/{id}")
    public String deleteTestimonial(
            @PathVariable Integer id) {

        repo.deleteById(id);

        return "Testimonial Deleted";
    }
}