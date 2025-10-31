package com.app.web.controlador;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.app.web.entidad.Usuarios;
import com.app.web.servicio.Usuario_Servicio;



@Controller
public class Usuario_Controlador {

	@Autowired
	private Usuario_Servicio servicio;
	
	@GetMapping({"/usuarios","/"})
	public String listar_usuarios(Model modelo) {
		modelo.addAttribute("usuarios",servicio.listado_usuarios());
		return "usuarios";
	}
	
	@GetMapping("/usuarios/nuevo")
	public String Crear_Usuario_Formulario(Model modelo) {
		Usuarios usuario = new Usuarios();
		modelo.addAttribute("usuario",usuario);
		return "crear_usuario";
	}
	
}
