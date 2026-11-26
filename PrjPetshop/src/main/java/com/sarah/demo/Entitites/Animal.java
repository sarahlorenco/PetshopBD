package com.sarah.demo.Entitites;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;

@Entity
@Table(name="tb_animal")
public class Animal {
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private Long id;
		private String name;
		private String tipo;
		private String raca;
		private int idade;
		private char sexo;
		private String tutorNome;
		@Lob
		private byte[] thumbnail;
		public Animal() {
			
		}

		public Animal(Long id, String name, String tipo, String raca, int idade, char sexo, String tutorNome,
				byte[] thumbnail) {
			super();
			this.id = id;
			this.name = name;
			this.tipo = tipo;
			this.raca = raca;
			this.idade = idade;
			this.sexo = sexo;
			this.tutorNome = tutorNome;
			this.thumbnail = thumbnail;
		}
		
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getTipo() {
			return tipo;
		}
		public void setTipo(String tipo) {
			this.tipo = tipo;
		}
		public String getRaca() {
			return raca;
		}
		public void setRaca(String raca) {
			this.raca = raca;
		}
		public int getIdade() {
			return idade;
		}
		public void setIdade(int idade) {
			this.idade = idade;
		}
		public char getSexo() {
			return sexo;
		}
		public void setSexo(char sexo) {
			this.sexo = sexo;
		}
		public String getTutorNome() {
			return tutorNome;
		}
		public void setTutorNome(String tutorNome) {
			this.tutorNome = tutorNome;
		}
		public byte[] getThumbnail() {
			return thumbnail;
		}
		public void setThumbnail(byte[] thumbnail) {
			this.thumbnail = thumbnail;
		}

}
