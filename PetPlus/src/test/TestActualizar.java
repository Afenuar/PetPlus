package test;

import dao.MascotaDAO;
import modelo.Mascota;
import java.util.Scanner;

public class TestActualizar {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            MascotaDAO dao = new MascotaDAO();
            
            // Mostrar mascotas actuales
            System.out.println("===== LISTADO DE MASCOTAS =====");
            dao.listar().forEach(m -> {
                System.out.println(m.getId() + " - " + m.getNombre());
            });
            
            // Pedir ID
            System.out.print("Ingrese el ID de la mascota a modificar: ");
            int id = sc.nextInt();
            sc.nextLine(); // limpiar buffer
            
            // Pedir nuevos datos
            System.out.print("Nuevo nombre: ");
            String nombre = sc.nextLine();
            
            System.out.print("Nueva especie: ");
            String especie = sc.nextLine();
            
            System.out.print("Nueva raza: ");
            String raza = sc.nextLine();
            
            System.out.print("Nueva edad: ");
            int edad = sc.nextInt();
            
            // Crear objeto con nuevos datos
            Mascota m = new Mascota(id, nombre, especie, raza, edad);
            
            // Actualizar
            boolean actualizado = dao.actualizar(m);
            
            // Resultado
            if (actualizado) {
                System.out.println("✔ Mascota actualizada correctamente");
            } else {
                System.out.println("✘ No se encontró la mascota con ese ID");
            }
        }
    }
}