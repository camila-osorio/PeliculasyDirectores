package com.nov25Core.PeliculasyDirectores.controllers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class ControladorPeliculas {
    private static HashMap<String, String> listaPeliculas = new HashMap<String, String>();

    public ControladorPeliculas() {
	listaPeliculas.put("Winnie the Pooh", "Don Hall");	
	listaPeliculas.put("El zorro y el sabueso", "Ted Berman");
	listaPeliculas.put("Tarzán", "Kevin Lima");		
	listaPeliculas.put("Mulán", "Barry Cook");
	listaPeliculas.put("Oliver", "Kevin Lima");	
	listaPeliculas.put("Big Hero 6", "Don Hall");	
    }

    //Médoto que retorna todas las películas dispo.
    @GetMapping("/peliculas")
    public String obtenerTodasLasPeliculas (Model model){
        model.addAttribute("peliculas", listaPeliculas);
        return "peliculas.jsp";
    }


    //Retorna información de una película específica por nombre
    @GetMapping("/peliculas/{nombre}")
	public String obtenerPeliculas(@PathVariable String nombre, Model model) {
		String director = null;
        String nombrePelicula = null;

        //Recorre listado para comparar
        for (String pelicula : listaPeliculas.keySet()) {
            if (pelicula.equalsIgnoreCase(nombre)) {
                director = listaPeliculas.get(pelicula);
                nombrePelicula = pelicula;
                break;
            }
        }

        if (director != null) {
        // Si existe
        model.addAttribute("nombrePelicula", nombrePelicula);
        model.addAttribute("director", director);
        } else {
        // Si no existe, se envía mensaje de error
        model.addAttribute("mensaje", "La película no se encuentra en nuestra lista.");
        }
        return "detalle.jsp";
	}
	
    //Retorna información de una película específica por director
    @GetMapping("/peliculas/director/{nombre}")
    public String obtenerPeliculasPorDirector(@PathVariable String nombre, Model model) {
        //Listado de películas por director
        List<String> peliculasDelDirector = new ArrayList<>();
        boolean encontrado = false;

        for (String pelicula : listaPeliculas.keySet()) {
            String director = listaPeliculas.get(pelicula);
            //Valida director ingresado
            if (director.equalsIgnoreCase(nombre)) {
                peliculasDelDirector.add(pelicula);
                encontrado = true;
            }
        }

        if (encontrado) {
            model.addAttribute("director", nombre);
            model.addAttribute("peliculas", peliculasDelDirector);
        } else {
            model.addAttribute("mensaje", "No contamos con películas con ese director en nuestra lista.");
        }

        return "detalleDirector.jsp"; 
    }
}