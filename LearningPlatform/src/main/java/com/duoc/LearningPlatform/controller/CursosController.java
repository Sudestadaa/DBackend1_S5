package com.duoc.LearningPlatform.controller;

import com.duoc.LearningPlatform.model.Cursos;
import com.duoc.LearningPlatform.services.CursosService;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/cursos")
public class CursosController {

    private final CursosService cursosService;

    public CursosController(CursosService cursosService) {
        this.cursosService = cursosService;
    }

    @GetMapping("/disponibles")
    public List<Cursos> listarDisponibles() {
        return cursosService.obtenerCursosDisponibles();
    }
    
}
