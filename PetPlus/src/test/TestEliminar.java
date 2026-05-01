package test;

import dao.MascotaDAO;
import java.util.Scanner;

public class TestEliminar {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        MascotaDAO dao = new MascotaDAO();

        // Mostrar mascotas antes
        System.out.println("LISTADO DE MASCOTAS:");
        dao.listar().forEach(m -> {
            System.out.println(m.getId() + " - " + m.getNombre());
        });

        // Pedir ID
        System.out.print("Ingrese el ID de la mascota a eliminar: ");
        int id = sc.nextInt();

        // Eliminar
        boolean eliminado = dao.eliminar(id);

        if (eliminado) {
            System.out.println("Mascota eliminada correctamente");
        } else {
            System.out.println("No se encontró la mascota");
        }
    }
}