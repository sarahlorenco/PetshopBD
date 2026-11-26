package com.sarah.demo.Controllers;

import java.io.IOException;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.sarah.demo.Entitites.Animal;
import com.sarah.demo.Services.AnimalService;



@RestController
@RequestMapping("/Animal")
public class AnimalController {
	
	
		
		private static final String Animal = null;
		private final AnimalService animalservice;
		public AnimalController(AnimalService animalservice) {
			this.animalservice = animalservice;
			
		}
		@GetMapping("/{id}")
		public ResponseEntity<Animal> getAnimal(@PathVariable Long id){
			Animal animal = animalservice.getAnimalById(id);
			if(Animal!=null) {
				return ResponseEntity.ok(animal);
			}else {
				return ResponseEntity.notFound().build();
				
			}
		}
		@GetMapping
		public List<Animal> getAllAnimal() {
			return animalservice.getTodosAnimais();
		}
		@PostMapping("/create")
		public Animal createAnimal(@RequestParam("name")String name,
				@RequestParam("tipo")String tipo,
				@RequestParam("raca")  String raca,
				@RequestParam("idade") int idade,
				@RequestParam("sexo") char sexo,
				@RequestParam("tutorNome") String tutorNome,
				@RequestParam("thumbnail") MultipartFile thumbnail) throws IOException {
			     byte [] imageBytes = thumbnail.getBytes();
			     Animal animal = new Animal();
			     animal.setName(name);
			     animal.setTipo(tipo);
			     animal.setRaca(raca);
			     animal.setIdade(idade);
			     animal.setSexo(sexo);
			     animal.setTutorNome(tutorNome);
			     animal.setThumbnail(imageBytes);
			     
			     return animalservice.salvarAnimal(animal);
			    
		}
				 }
		
		




