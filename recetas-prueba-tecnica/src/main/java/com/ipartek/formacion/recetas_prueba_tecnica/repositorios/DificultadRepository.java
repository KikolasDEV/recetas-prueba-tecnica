package com.ipartek.formacion.recetas_prueba_tecnica.repositorios;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.ipartek.formacion.recetas_prueba_tecnica.entidades.Dificultad;

@RepositoryRestResource(collectionResourceRel = "dificultades", path = "dificultades")
public interface DificultadRepository extends CrudRepository<Dificultad, Long> {

}