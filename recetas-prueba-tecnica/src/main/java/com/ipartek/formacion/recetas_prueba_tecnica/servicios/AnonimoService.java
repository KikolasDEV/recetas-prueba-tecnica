package com.ipartek.formacion.recetas_prueba_tecnica.servicios;

import com.ipartek.formacion.recetas_prueba_tecnica.entidades.Receta;

public interface AnonimoService {
	Iterable<Receta> listadoRecetas();
	Receta altaReceta(Receta receta);
}
