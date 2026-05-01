package test;

import dao.MascotaDAO;
import modelo.Mascota;
import java.util.Scanner;

public class TestInsert {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            MascotaDAO dao = new MascotaDAO();
            
            // Pedir datos
            System.out.print("Ingrese nombre: ");
            String nombre = sc.nextLine();
            
            System.out.print("Ingrese especie: ");
            String especie = sc.nextLine();
            
            System.out.print("Ingrese raza: ");
            String raza = sc.nextLine();
            
            System.out.print("Ingrese edad: ");
            int edad = sc.nextInt();
            
            // Crear objeto
            Mascota m = new Mascota(0, nombre, especie, raza, edad);
            
            // Insertar
            boolean insertado = dao.insertar(m);
            
            // Resultado
            if (insertado) {
                System.out.println("✔ Mascota insertada correctamente");
            } else {
                System.out.println("✘ Error al insertar");
            }
        }
    }
}