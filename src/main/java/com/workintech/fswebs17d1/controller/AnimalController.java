package com.workintech.fswebs17d1.controller;

import com.workintech.fswebs17d1.entity.Animal;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/workintech/animal")
public class AnimalController {
    private Map<Integer, Animal> animals;

    @Value("${course.name}")
    private String courseName;

    @Value("${project.developer.fullname}")
    private String developerName;

    @PostConstruct
    public void init(){
        animals = new HashMap<>();
        System.out.println(courseName + " - " + developerName);
    }

    @GetMapping
    public List<Animal> getAll(){
        return new ArrayList<>(animals.values());
    }

    @GetMapping("/{id}")
    public Animal getById(@PathVariable Integer id){
        return animals.get(id);
    }

    @PostMapping
    public Animal add(@RequestBody Animal animal){
        animals.put(animal.getId(), animal);
        return animal;
    }

    @PutMapping("/{id}")
    public Animal update(@PathVariable Integer id, @RequestBody Animal animal){
        Animal updated = new Animal(id, animal.getName());
        animals.put(id, updated);
        return updated;
    }

    @DeleteMapping("/{id}")
    public Animal delete(@PathVariable Integer id){
        return animals.remove(id);
    }
}
