package practica;



public class Laboratorio {

 private String id;
 private String nombre;
 private int capacidad;
 private int disponibles;

 public Laboratorio(String id, String nombre, int capacidad) {
     this.id = id;
     this.nombre = nombre;
     this.capacidad = capacidad;
     this.disponibles = capacidad;
 }

 public String getId() {
     return id;
 }

 public String getNombre() {
     return nombre;
 }

 public int getDisponibles() {
     return disponibles;
 }

 public boolean hayDisponibilidad() {
     return disponibles > 0;
 }

 public void ocuparEquipo() {
     disponibles--;
 }

 public void liberarEquipo() {
     disponibles++;
 }

 @Override
 public String toString() {
     return id + " - " + nombre + " | Equipos libres: " + disponibles;
 }
}
