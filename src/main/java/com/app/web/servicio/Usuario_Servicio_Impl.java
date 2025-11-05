package com.app.web.servicio;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.web.entidad.Usuarios;
import com.app.web.repositorio.Usuario_Repositorio;


@Service
public class Usuario_Servicio_Impl implements Usuario_Servicio {

	@Autowired
	private Usuario_Repositorio repositorio;
	
	@Override
	public List<Usuarios> listado_usuarios() {
		
		return repositorio.findAll();
		
	}

	@Override
	public Usuarios guardar_usuario(Usuarios usuario) {
		
		return repositorio.save(usuario);
		
	}

	@Override
	public Usuarios Obtener_Estudiante_Id(long id) {
		return repositorio.findById(id).get();
	}

	@Override
	public Usuarios Actualizar_Usuario_Id(Usuarios usuario) {
		return repositorio.save(usuario);
	}

	@Override
	public void Eliminar_Usuario(Long id) {
		repositorio.deleteById(id);
	}

}
