package com.app.web.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.app.web.entidad.Usuarios;

@Repository
public interface Usuario_Repositorio extends JpaRepository<Usuarios,Long> {
	
	

}
