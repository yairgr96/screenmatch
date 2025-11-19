package com.aluracursos.screenmatch.modelos;

import com.aluracursos.screenmatch.calcular.Clasificacion;

public class Pelicula extends Titulo implements Clasificacion {

    String director;

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public int getClasificacion(){
        return (int) calculaMedia() / 2;
    }


}
