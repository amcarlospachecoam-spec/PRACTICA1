package practica;



import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Main {

 static ArrayList<Estudiante> estudiantes = new ArrayList<>();
 static ArrayList<Laboratorio> laboratorios = new ArrayList<>();
 static ArrayList<Reserva> reservas = new ArrayList<>();
 static Queue<Reserva> colaEspera = new LinkedList<>();

 static Scanner sc = new Scanner(System.in);

 public static void main(String[] args) {

     // Laboratorios iniciales
     laboratorios.add(new Laboratorio("L1", "Laboratorio Redes", 2));
     laboratorios.add(new Laboratorio("L2", "Laboratorio Programacion", 3));

     int opcion;

     do {
         System.out.println("\n====== LABSCHEDULER ======");
         System.out.println("1. Registrar estudiante");
         System.out.println("2. Ver laboratorios");
         System.out.println("3. Solicitar reserva");
         System.out.println("4. Cancelar reserva");
         System.out.println("5. Ver reservas");
         System.out.println("6. Ver cola de espera");
         System.out.println("7. Reporte");
         System.out.println("0. Salir");
         System.out.print("Opcion: ");
         opcion = sc.nextInt();
         sc.nextLine();

         switch (opcion) {
             case 1:
                 registrarEstudiante();
                 break;
             case 2:
                 mostrarLaboratorios();
                 break;
             case 3:
                 solicitarReserva();
                 break;
             case 4:
                 cancelarReserva();
                 break;
             case 5:
                 mostrarReservas();
                 break;
             case 6:
                 mostrarCola();
                 break;
             case 7:
                 reporte();
                 break;
         }

     } while (opcion != 0);
 }

 static void registrarEstudiante() {

     System.out.print("Cedula: ");
     String id = sc.nextLine();

     for (Estudiante e : estudiantes) {
         if (e.getIdentificacion().equals(id)) {
             System.out.println("Estudiante ya registrado.");
             return;
         }
     }

     System.out.print("Nombre: ");
     String nombre = sc.nextLine();

     System.out.print("Carrera: ");
     String carrera = sc.nextLine();

     System.out.print("Nivel academico: ");
     int nivel = sc.nextInt();
     sc.nextLine();

     estudiantes.add(new Estudiante(id, nombre, carrera, nivel));

     System.out.println("Estudiante registrado.");
 }

 static void mostrarLaboratorios() {
     for (Laboratorio l : laboratorios) {
         System.out.println(l);
     }
 }

 static void solicitarReserva() {

     if (estudiantes.isEmpty()) {
         System.out.println("No existen estudiantes registrados.");
         return;
     }

     System.out.print("Cedula estudiante: ");
     String id = sc.nextLine();

     Estudiante est = null;

     for (Estudiante e : estudiantes) {
         if (e.getIdentificacion().equals(id)) {
             est = e;
         }
     }

     if (est == null) {
         System.out.println("Estudiante no encontrado.");
         return;
     }

     mostrarLaboratorios();

     System.out.print("Ingrese ID laboratorio: ");
     String idLab = sc.nextLine();

     Laboratorio lab = null;

     for (Laboratorio l : laboratorios) {
         if (l.getId().equalsIgnoreCase(idLab)) {
             lab = l;
         }
     }

     if (lab == null) {
         System.out.println("Laboratorio no existe.");
         return;
     }

     System.out.print("Hora: ");
     String hora = sc.nextLine();

     if (lab.hayDisponibilidad()) {
         lab.ocuparEquipo();

         Reserva r = new Reserva(est, lab, hora, "ACTIVA");
         reservas.add(r);

         System.out.println("Reserva confirmada.");
     } else {
         Reserva r = new Reserva(est, lab, hora, "EN ESPERA");
         colaEspera.add(r);

         System.out.println("Sin cupo. Agregado a cola de espera.");
     }
 }

 static void cancelarReserva() {

     mostrarReservas();

     System.out.print("Ingrese ID reserva a cancelar: ");
     int id = sc.nextInt();
     sc.nextLine();

     for (Reserva r : reservas) {
         if (r.getIdReserva() == id && r.getEstado().equals("ACTIVA")) {

             r.setEstado("CANCELADA");
             r.getLaboratorio().liberarEquipo();

             System.out.println("Reserva cancelada.");

             atenderCola(r.getLaboratorio());
             return;
         }
     }

     System.out.println("Reserva no encontrada.");
 }

 static void atenderCola(Laboratorio lab) {

     if (!colaEspera.isEmpty()) {

         Reserva siguiente = colaEspera.peek();

         if (siguiente.getLaboratorio().getId().equals(lab.getId())) {

             colaEspera.poll();

             siguiente.setEstado("ACTIVA");
             reservas.add(siguiente);
             lab.ocuparEquipo();

             System.out.println("Se asigno cupo automaticamente a: "
                     + siguiente.getEstudiante().getNombre());
         }
     }
 }

 static void mostrarReservas() {
     for (Reserva r : reservas) {
         System.out.println(r);
     }
 }

 static void mostrarCola() {
     for (Reserva r : colaEspera) {
         System.out.println(r);
     }
 }

 static void reporte() {

     System.out.println("Total estudiantes: " + estudiantes.size());
     System.out.println("Total reservas: " + reservas.size());
     System.out.println("En espera: " + colaEspera.size());

     int activas = 0;

     for (Reserva r : reservas) {
         if (r.getEstado().equals("ACTIVA")) {
             activas++;
         }
     }

     System.out.println("Reservas activas: " + activas);
 }
}
