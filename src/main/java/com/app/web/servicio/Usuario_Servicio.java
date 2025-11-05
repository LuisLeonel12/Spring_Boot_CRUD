package com.app.web.servicio;

import java.util.List;

import com.app.web.entidad.Usuarios;

public interface Usuario_Servicio {

	//AQUI SE VAN A COLOCAR LOS METODOS PARA EL CRUD
	//Y PODER INTERACTUAR CON LA BASE DE DATOS
	public List<Usuarios> listado_usuarios();
	
	public Usuarios guardar_usuario(Usuarios usuario);
	
	public Usuarios Obtener_Estudiante_Id(long id);
	
	public Usuarios Actualizar_Usuario_Id(Usuarios usuario);
	
	public void Eliminar_Usuario(Long id);
	
}
