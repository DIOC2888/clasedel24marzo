package example.clases;

import java.util.Objects;

public class Estudiante {
    private String cif;
    private String nombre;
    private String apellido;
    private String correo;
    protected Double promedio;

    @Override
    public String toString() {
        return "Estudiante{" +
                "cif='" + cif + '\'' +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", correo='" + correo + '\'' +
                ", promedio='" + promedio + '\'' +
                '}';
    }

    public double CalcularBeca(){
        if(this instanceof EstudianteBecado){
            return 0.5;
        }
        return 0;
    }



    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Estudiante that)) return false;
        return Objects.equals(cif, that.cif);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(cif);
    }

    public Estudiante(String cif, String nombre, String apellido, String correo, Double promedio) {
        this.cif = cif;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.promedio = promedio;

    }

    public Estudiante(){

    }


    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getCif() {
        return cif;
    }

    public void setCif(String cif) {
        this.cif = cif;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public Double getPromedio() {
        return this.promedio = promedio;
    }

    public void setPromedio(Double promedio) {
        this.promedio = promedio;
    }
}
