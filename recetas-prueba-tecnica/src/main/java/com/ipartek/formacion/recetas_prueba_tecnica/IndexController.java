package com.ipartek.formacion.recetas_prueba_tecnica;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.ipartek.formacion.recetas_prueba_tecnica.entidades.Receta;
import com.ipartek.formacion.recetas_prueba_tecnica.servicios.AnonimoService;

import jakarta.validation.Valid;

@Controller
public class IndexController {
	@Autowired
	private AnonimoService anonimoService;

	@GetMapping
	public String index(Model modelo, Long idDificultad) {
		modelo.addAttribute("recetas", anonimoService.listadoRecetas());

		return "mostrar";
	}

	@GetMapping("insertar")
	public String insertar(Model modelo) {
		modelo.addAttribute("receta", new Receta());
		
		return "insertar";
	}

	@PostMapping("nueva-receta")
	public String recetaPost(@Valid Receta receta, Model modelo) {
		anonimoService.altaReceta(receta);

		return "redirect:/";
	}

}
