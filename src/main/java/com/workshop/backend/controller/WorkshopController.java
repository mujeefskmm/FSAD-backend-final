package com.workshop.backend.controller;

import com.workshop.backend.model.Workshop;
import com.workshop.backend.repository.WorkshopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/workshops")
@CrossOrigin(origins = "http://localhost:5173")
public class WorkshopController {

    @Autowired
    WorkshopRepository workshopRepository;

    @GetMapping
    public List<Workshop> getAll() {
        return workshopRepository.findAll();
    }

    @PostMapping
    public Map<String, Object> create(@RequestBody Workshop workshop) {
        Workshop saved = workshopRepository.save(workshop);

        Map<String, Object> res = new HashMap<>();
        res.put("success", true);
        res.put("data", saved);
        return res;
    }

    @DeleteMapping("/{id}")
    public Map<String, String> delete(@PathVariable int id) {
        workshopRepository.deleteById(id);

        Map<String, String> res = new HashMap<>();
        res.put("msg", "Workshop deleted successfully");
        return res;
    }
}