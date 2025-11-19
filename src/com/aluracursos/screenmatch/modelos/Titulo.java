package com.aluracursos.screenmatch.modelos;

public class Titulo {

    private String nombre;
    private int fechaDeLanzamiento;
    private int duracionEnMinutos;
    private boolean incluidoEnElPlan;
    private double sumaDeEvaluaciones;
    private int totalDeEvaluaciones;


    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setFechaDeLanzamiento(int fechaDeLanzamiento) {
        this.fechaDeLanzamiento = fechaDeLanzamiento;
    }

    public void setDuracionEnMinutos(int duracionEnMinutos){
        this.duracionEnMinutos = duracionEnMinutos;
    }
    public int getDuracionEnMinutos() {
        return duracionEnMinutos;
    }

    public void setIncluidoEnElPlan(boolean incluidoEnElPlan) {
        this.incluidoEnElPlan = incluidoEnElPlan;
    }

    public int getTotalDeEvaluaciones(){
        return totalDeEvaluaciones;
    }


    public void muestraFichaTecnica(){
        System.out.println("com.aluracursos.screenmatch.modelos.Pelicula: " + nombre);
        System.out.println("Duracion: " + getDuracionEnMinutos());
        System.out.println("Fecha de Lanzamiento:" + fechaDeLanzamiento);
    }

    public void evalua(double nota){
        sumaDeEvaluaciones+=nota;
        totalDeEvaluaciones++;
    }

    public double calculaMedia(){
        return sumaDeEvaluaciones / totalDeEvaluaciones;
    }
}
