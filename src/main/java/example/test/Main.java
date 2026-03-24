package example.test;
import example.clases.Estudiante;
import example.service.ClaseBecaA;
import example.service.ClaseBecaB;
import example.service.ServiceEstudianteDB;
import example.service.ServicioEstudiante;

public class Main {
    public static void main(String[] args) {
        Estudiante estudiante = new Estudiante("25011377","Denis","Ortega", "diortega@uamv.edu.ni", 90.00);
        ServiceEstudianteDB.insertarEstudiante(estudiante);
        Estudiante estudiante1 = new Estudiante("25252525", "Joshua", "Donaire", "jdonaire@uamv.edu.ni", 86.00);
        ServiceEstudianteDB.insertarEstudiante(estudiante1);
        ServiceEstudianteDB.listarEstudiantes();

    }
    public static void calcularBeca(Estudiante estudiante){
        if(estudiante.getPromedio() >=90){
            System.out.println("Su beca es: "+ ServicioEstudiante.calcularBeca(new ClaseBecaA(), estudiante));
            if (estudiante.getPromedio() >=80){
                System.out.println("Su beca es: " + ServicioEstudiante.calcularBeca(new ClaseBecaB(),estudiante));
            }
        }
    }
}
