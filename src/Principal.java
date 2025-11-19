import com.aluracursos.screenmatch.calcular.Calcular;
import com.aluracursos.screenmatch.calcular.FiltroRecomendaciones;
import com.aluracursos.screenmatch.modelos.Episodio;
import com.aluracursos.screenmatch.modelos.Pelicula;
import com.aluracursos.screenmatch.modelos.Serie;

public class Principal {
    public static void main(String[] args) {

        Pelicula miPelicula = new Pelicula();

        //miPelicula.nombre = "Los vengadores";
        //miPelicula.fechaDeLanzamiento = 2022;
        //miPelicula.duracionEnMinutos = 160;

        miPelicula.setNombre("Los Vengadores");
        miPelicula.setFechaDeLanzamiento(2022);
        miPelicula.setDuracionEnMinutos(120);
        miPelicula.setIncluidoEnElPlan(true);
        miPelicula.evalua(9.8);
        miPelicula.evalua(8.9);
        miPelicula.evalua(9.9);
        //Muestra ficha tecnica Pelicula
        miPelicula.muestraFichaTecnica();
        //Evaluaciones
        System.out.println("La media es: " + miPelicula.calculaMedia());
        System.out.println("Total de evaluaciones " + miPelicula.getTotalDeEvaluaciones());


       System.out.println("***********");

        Serie pice = new Serie();

        pice.setNombre("Picemaker");
        pice.setFechaDeLanzamiento(2025);
        pice.evalua(9.9);
        pice.evalua(9.7);
        pice.evalua(8.9);
        pice.setEpisodiosPorTemporada(8);
        pice.setTemporadas(2);
        pice.setMinutosPorEpisodio(40);

        pice.muestraFichaTecnica();

        System.out.println("La media es: " + pice.calculaMedia());
        System.out.println("Total de evaluaciones " + pice.getTotalDeEvaluaciones());
        System.out.println("Total de minutos " + pice.getDuracionEnMinutos());

        Calcular calcularMinutos = new Calcular();

        calcularMinutos.calcularTiempo(miPelicula);
        calcularMinutos.calcularTiempo(pice);
        System.out.println("Tiempo total " + calcularMinutos.getCalcularMinutos());

        Episodio episodio = new Episodio();
        episodio.setNombre("Primero");
        episodio.setNumeroEpisodio(1);
        episodio.setSerie(pice);
        episodio.setTotalVisualizaciones(209);

        FiltroRecomendaciones filtroRecomendaciones = new FiltroRecomendaciones();
        filtroRecomendaciones.filtra(miPelicula);
        filtroRecomendaciones.filtra(episodio);
    }
}
