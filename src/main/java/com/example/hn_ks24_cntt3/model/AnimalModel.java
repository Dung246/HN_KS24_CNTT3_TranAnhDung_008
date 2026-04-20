package com.example.hn_ks24_cntt3.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public class AnimalModel {
    private long id;
    @NotBlank
    @NotEmpty
    @Size(min=1,max=150)
    private String name;
    @NotBlank @NotEmpty
    private String species;
    @NotBlank @NotEmpty @Min(0)
    private int age;
    @NotBlank @NotEmpty
    private String animalImage;

    public AnimalModel(){

    }

    public AnimalModel(long id, String name, String species, int age, String animalImage) {
        this.id = id;
        this.name = name;
        this.species = species;
        this.age = age;
        this.animalImage = animalImage;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getAnimalImage() {
        return animalImage;
    }

    public void setAnimalImage(String animalImage) {
        this.animalImage = animalImage;
    }
}
