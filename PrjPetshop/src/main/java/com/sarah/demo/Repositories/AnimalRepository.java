package com.sarah.demo.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sarah.demo.Entitites.Animal;

public interface AnimalRepository extends JpaRepository<Animal, Long>{
		

	}

