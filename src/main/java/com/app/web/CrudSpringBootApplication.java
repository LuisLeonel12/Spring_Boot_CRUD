package com.app.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.app.web.entidad.Usuarios;
import com.app.web.repositorio.Usuario_Repositorio;

@SpringBootApplication
public class CrudSpringBootApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(CrudSpringBootApplication.class, args);
	}

	
	@Autowired
	private Usuario_Repositorio repositorio;
	
	@Override
	public void run(String... args) throws Exception {
		
		/*Usuarios usuario1 = new Usuarios("lluis","CAYETANO", "java.14@gmail.com");
		repositorio.save(usuario1);
		
		Usuarios usuario2 = new Usuarios("leonel_12","CAYETANO", "java.qw@gmail.com");
		repositorio.save(usuario2);*/
	}

}
