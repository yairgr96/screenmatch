package com.aluracursos.screenmatch.calcular;

import com.aluracursos.screenmatch.modelos.Titulo;

public class Calcular {

    private int calcularMinutos;

    public void calcularTiempo(Titulo titulo){
        this.calcularMinutos += titulo.getDuracionEnMinutos();
    }

    public int getCalcularMinutos(){
        return calcularMinutos;
    }
}
