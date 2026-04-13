package com.duoc.LearningPlatform.model;

public class Cursos {
    private Integer id;
    private String nombre;
    private String docente;
    private boolean activo;

    public Cursos(Integer id, String nombre, String docente, boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.docente = docente;
        this.activo = activo;
    }

    // Getters
    public Integer getId()      { return id; }
    public String getNombre()   { return nombre; }
    public String getDocente()  { return docente; }
    public boolean isActivo()   { return activo; }

    
    
}
