package example.service;

import example.clases.Estudiante;
import example.config.Global;

public class ServiceEstudianteDB {

    public static Estudiante insertarEstudiante(Estudiante estudiante)
    {
        Global.listaEstudiantes.add(estudiante);
        return estudiante;
    }
    public static void listarEstudiantes(){
        for(Estudiante estudiante : Global.listaEstudiantes){
            System.out.println(estudiante);
        }
    }

    public static void actualizarEstudainte(Estudiante estudiante){
        for(int i = 0; i < Global.listaEstudiantes.size(); i++){
            Estudiante estudiante1 = Global.listaEstudiantes.get(i);
            if(estudiante1.equals(estudiante)){
                estudiante1.setNombre(estudiante.getNombre());
                estudiante1.setCif(estudiante.getCif());
                estudiante1.setApellido(estudiante.getApellido());
                estudiante1.setCorreo(estudiante.getCorreo());
            }
        }
    }

    public static void eliminarEstudiante(Estudiante estudiante){
        Global.listaEstudiantes.remove(estudiante);
    }
}
