package com.ipartek.formacion.recetas_prueba_tecnica.repositorios;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.ipartek.formacion.recetas_prueba_tecnica.entidades.Receta;

@RepositoryRestResource(collectionResourceRel = "recetas", path = "recetas")
public interface RecetaRepository extends CrudRepository<Receta, Long> {
	
}