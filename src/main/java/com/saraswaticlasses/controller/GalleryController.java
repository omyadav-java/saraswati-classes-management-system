package com.saraswaticlasses.controller;

import com.saraswaticlasses.model.GalleryImage;
import com.saraswaticlasses.repository.GalleryImageRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.List;

@RestController
public class GalleryController {

    @Autowired
    private GalleryImageRepository repo;

    // UPLOAD IMAGE

    @PostMapping("/uploadImage")
    public String uploadImage(
            @RequestParam("image") MultipartFile file) {

        try {

            String uploadDir =
            System.getProperty("user.dir")
            + "/uploads/";

            File dir = new File(uploadDir);

            if(!dir.exists()) {
                dir.mkdirs();
            }

            String fileName =
            file.getOriginalFilename();

            file.transferTo(
                new File(uploadDir + fileName)
            );

            GalleryImage image =
            new GalleryImage();

            image.setImageName(fileName);

            repo.save(image);

            return "Image Uploaded Successfully";

        } catch (Exception e) {

            return "Error: " + e.getMessage();
        }
    }

    // GET ALL IMAGES

    @GetMapping("/allImages")
    public List<GalleryImage> getAllImages() {

        return repo.findAll();
    }
 // DELETE IMAGE

    @DeleteMapping("/deleteImage/{id}")
    public String deleteImage(@PathVariable Long id) {

        try {

            GalleryImage image =
            repo.findById(id).orElse(null);

            if(image == null) {

                return "Image Not Found";
            }

            File file =
            new File("uploads/" + image.getImageName());

            if(file.exists()) {

                file.delete();
            }

            repo.deleteById(id);

            return "Image Deleted Successfully";

        } catch (Exception e) {

            return "Error: " + e.getMessage();
        }

    }

}