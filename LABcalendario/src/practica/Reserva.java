package practica;


public class Reserva {

 private static int contador = 1;

 private int idReserva;
 private Estudiante estudiante;
 private Laboratorio laboratorio;
 private String hora;
 private String estado;

 public Reserva(Estudiante estudiante, Laboratorio laboratorio, String hora, String estado) {
     this.idReserva = contador++;
     this.estudiante = estudiante;
     this.laboratorio = laboratorio;
     this.hora = hora;
     this.estado = estado;
 }

 public int getIdReserva() {
     return idReserva;
 }

 public Estudiante getEstudiante() {
     return estudiante;
 }

 public Laboratorio getLaboratorio() {
     return laboratorio;
 }

 public String getEstado() {
     return estado;
 }

 public void setEstado(String estado) {
     this.estado = estado;
 }

 @Override
 public String toString() {
     return "Reserva #" + idReserva +
            " | " + estudiante.getNombre() +
            " | Lab: " + laboratorio.getNombre() +
            " | Hora: " + hora +
            " | Estado: " + estado;
 }
}