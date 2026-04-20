package practica;


public class Estudiante {

 private String identificacion;
 private String nombre;
 private String carrera;
 private int nivelAcademico;

 public Estudiante(String identificacion, String nombre, String carrera, int nivelAcademico) {
     this.identificacion = identificacion;
     this.nombre = nombre;
     this.carrera = carrera;
     this.nivelAcademico = nivelAcademico;
 }

 public String getIdentificacion() {
     return identificacion;
 }

 public String getNombre() {
     return nombre;
 }

 public String getCarrera() {
     return carrera;
 }

 public int getNivelAcademico() {
     return nivelAcademico;
 }

 @Override
 public String toString() {
     return identificacion + " - " + nombre + " - " + carrera + " - Nivel: " + nivelAcademico;
 }
}
