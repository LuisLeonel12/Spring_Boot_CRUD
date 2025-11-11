package com.app.web.controlador;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.app.web.entidad.Usuarios;
import com.app.web.servicio.Usuario_Servicio;



@Controller
public class Usuario_Controlador {

	private static final String USUARIO2 = "usuario";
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
		modelo.addAttribute(USUARIO2,usuario);
		return "crear_usuario";
	}
	
	@PostMapping("/usuarios")
	public String Guardar_Usuario_Formulario(@ModelAttribute(USUARIO2) Usuarios usuario) {
		servicio.guardar_usuario(usuario);
		return "redirect:/usuarios";
	}
	
	@GetMapping("/usuarios/editar/{id}")
	public String Mostrar_Form_editar(@PathVariable long id, Model modelo) {
		modelo.addAttribute(USUARIO2,servicio.Obtener_Usuario_Id(id));
		return "editar_usuario";
	}
	
	@PostMapping("/usuarios/{id}")
	public String Actualizar_usuario(@PathVariable long id, @ModelAttribute("usuarios") Usuarios Usuario,Model modelo) {		
		
		Usuarios Usuario_Existente = servicio.Obtener_Usuario_Id(id);
		Usuario_Existente.setId(id);
		Usuario_Existente.setNombre(Usuario.getNombre());
		Usuario_Existente.setNombre(Usuario.getApellido());
		Usuario_Existente.setNombre(Usuario.getEmail());
		servicio.Actualizar_Usuario_Id(Usuario_Existente);
		return "redirect:/estudiantes";
	}
	
	@GetMapping("/usuarios/{id}")
	public String Eliminar_Estudiante(@PathVariable long id) {
		return "redirect:/estudiantes";
	}
	
}
