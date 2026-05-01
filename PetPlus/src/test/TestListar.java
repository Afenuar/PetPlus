package test;

import dao.MascotaDAO;

public class TestListar {
    public static void main(String[] args) {

        MascotaDAO dao = new MascotaDAO();

        System.out.println("===== LISTADO DE MASCOTAS =====");

        dao.listar().forEach(m -> {
            System.out.println(
                "ID: " + m.getId() +
                " | Nombre: " + m.getNombre() +
                " | Especie: " + m.getEspecie() +
                " | Raza: " + m.getRaza() +
                " | Edad: " + m.getEdad()
            );
        });
    }
}


