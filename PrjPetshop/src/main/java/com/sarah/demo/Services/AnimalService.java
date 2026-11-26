package com.sarah.demo.Services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sarah.demo.Entitites.Animal;
import com.sarah.demo.Repositories.AnimalRepository;


@Service
public class AnimalService {
	
	private AnimalRepository animalrepository;
		
		public AnimalService (AnimalRepository animalrepository) {
			this.animalrepository = animalrepository;
		}
		
		public Animal getAnimalById(Long id) {
			return animalrepository.findById(id).orElse(null);
		}
		
		public List<Animal> getTodosAnimais(){
			return animalrepository.findAll();
		}
		
		public Animal salvarAnimal(Animal animal) {
			return animalrepository.save(animal);
		}
		
		public void deleteAnimal(Long id) {
			animalrepository.deleteById(id);
			}
	}



