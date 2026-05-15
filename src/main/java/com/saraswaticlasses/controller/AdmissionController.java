package com.saraswaticlasses.controller;

import com.saraswaticlasses.model.Admission;
import com.saraswaticlasses.repository.AdmissionRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AdmissionController {

    @Autowired
    private AdmissionRepository repo;

    // SAVE FORM
    @PostMapping("/saveAdmission")
    public String saveAdmission(@ModelAttribute Admission admission) {

        repo.save(admission);

        return """
        <html>
        <head>
            <title>Success</title>

            <style>
                body{
                    font-family:Arial;
                    background:#f0fdf4;
                    display:flex;
                    justify-content:center;
                    align-items:center;
                    height:100vh;
                }

                .box{
                    background:white;
                    padding:40px;
                    border-radius:20px;
                    box-shadow:0 0 20px rgba(0,0,0,0.1);
                    text-align:center;
                }

                h1{
                    color:green;
                }

                a{
                    display:inline-block;
                    margin-top:20px;
                    text-decoration:none;
                    background:#2563eb;
                    color:white;
                    padding:12px 20px;
                    border-radius:10px;
                }
            </style>
        </head>

        <body>

            <div class="box">

                <h1>
                    Admission Form Submitted Successfully ✅
                </h1>

                <p>
                    Thank you for contacting Saraswati Classes.
                </p>

                <a href="/home">
                    Go Back Home
                </a>

            </div>

        </body>
        </html>
        """;
    }

    // GET ALL ADMISSIONS
    @GetMapping("/allAdmissions")
    public List<Admission> getAllAdmissions() {

        return repo.findAll();
    }
    @DeleteMapping("/deleteAdmission/{id}")
    public String deleteAdmission(@PathVariable Long id) {

        repo.deleteById(id);

        return "Deleted Successfully";
    }
    @PutMapping("/updateAdmission/{id}")
    public Admission updateAdmission(
            @PathVariable Long id,
            @RequestBody Admission updatedAdmission) {

        Admission admission = repo.findById(id).orElse(null);

        if(admission != null) {

            admission.setStudentName(updatedAdmission.getStudentName());
            admission.setParentName(updatedAdmission.getParentName());
            admission.setMobile(updatedAdmission.getMobile());
            admission.setStandard(updatedAdmission.getStandard());
            admission.setMedium(updatedAdmission.getMedium());
            admission.setAddress(updatedAdmission.getAddress());

            return repo.save(admission);
        }

        return null;
    }
}