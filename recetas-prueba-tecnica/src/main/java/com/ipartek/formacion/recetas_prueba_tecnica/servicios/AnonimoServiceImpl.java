package com.ipartek.formacion.recetas_prueba_tecnica.servicios;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ipartek.formacion.recetas_prueba_tecnica.entidades.Receta;
import com.ipartek.formacion.recetas_prueba_tecnica.repositorios.RecetaRepository;

@Service
public class AnonimoServiceImpl implements AnonimoService {

	@Autowired
	protected RecetaRepository recetaRepository;
	
	@Override
	public Iterable<Receta> listadoRecetas() {
		return recetaRepository.findAll();
	}
	
	@Override
	public Receta altaReceta(Receta receta) {
		return recetaRepository.save(receta);
	}

}
