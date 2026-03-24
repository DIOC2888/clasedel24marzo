package example.service;

import example.clases.Estudiante;

public class ServicioEstudiante {

    public static Double calcularBeca(InterfaceEstrategiaBeca estrategia, Estudiante estudiante){

        return estrategia.calcularBeca(estudiante);

    }
}
