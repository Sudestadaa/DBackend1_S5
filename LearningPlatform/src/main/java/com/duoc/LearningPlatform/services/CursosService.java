package com.duoc.LearningPlatform.services;

import com.duoc.LearningPlatform.model.Cursos;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

@Service
public class CursosService {
    
    private List<Cursos> listaCursos = new ArrayList<>();

    public CursosService() {
        // Datos de prueba
        listaCursos.add(new Cursos(101, "Programación Java", "José Dominguez" ,true));
        listaCursos.add(new Cursos(102, "Bases de Datos SQL", "María Ruíz" ,false));
        listaCursos.add(new Cursos(103, "Arquitectura Cloud","Cesar Gutierrez" ,true));
        listaCursos.add(new Cursos(104, "Backend con Spring", "Paula Henríquez" ,true));
    }

    public List<Cursos> obtenerCursosDisponibles() {
        return listaCursos.stream()
            .filter(Cursos::isActivo) // Solo mostrará los cursos activos
            .sorted(Comparator.comparing(Cursos::getNombre)) // Ordenará por nombre de Curso
            .collect(Collectors.toList());
    }
    
}
