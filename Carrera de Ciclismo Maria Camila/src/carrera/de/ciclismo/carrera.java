package carrera.de.ciclismo;

import java.util.ArrayList;

public abstract class carrera { 
    class Carrera {
    private String nombre;
    private ArrayList<Equipo> equipos;
    private int distancia;

    public Carrera(String nombre, int distancia) {
        this.nombre = nombre;
        this.distancia = distancia;
        this.equipos = new ArrayList<>();
    }

    public void inscribirEquipo(Equipo e) {
        equipos.add(e);
    }

    public void simularCarrera() {
        Random rand = new Random();
        System.out.println("--- SIMULANDO CARRERA ---");
        for (

}