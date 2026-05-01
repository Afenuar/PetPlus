package dao;

import conexion.Conexion;
import modelo.Mascota;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MascotaDAO {

    // INSERTAR
public boolean insertar(Mascota m) {
    String sql = "INSERT INTO mascota(nombre, especie, raza, edad) VALUES (?, ?, ?, ?)";

    try (Connection con = Conexion.conectar();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, m.getNombre());
        ps.setString(2, m.getEspecie());
        ps.setString(3, m.getRaza());
        ps.setInt(4, m.getEdad());

        int filas = ps.executeUpdate();

        return filas > 0;

    } catch (Exception e) {
        System.out.println("Error al insertar: " + e.getMessage());
        return false;
    }
}

    // LISTAR
    public List<Mascota> listar() {
        List<Mascota> lista = new ArrayList<>();
        String sql = "SELECT * FROM mascota";

        try (Connection con = Conexion.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Mascota m = new Mascota();
                m.setId(rs.getInt("id"));
                m.setNombre(rs.getString("nombre"));
                m.setEspecie(rs.getString("especie"));
                m.setRaza(rs.getString("raza"));
                m.setEdad(rs.getInt("edad"));                
                lista.add(m);
            }

        } catch (Exception e) {
        }

        return lista;
    }

    // ACTUALIZAR
public boolean actualizar(Mascota m) {
    String sql = "UPDATE mascota SET nombre=?, especie=?, raza=?, edad=? WHERE id=?";

    try (Connection con = Conexion.conectar();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, m.getNombre());
        ps.setString(2, m.getEspecie());
        ps.setString(3, m.getRaza());
        ps.setInt(4, m.getEdad());
        ps.setInt(5, m.getId());

        int filas = ps.executeUpdate();

        return filas > 0;

    } catch (Exception e) {
        System.out.println("Error al actualizar: " + e.getMessage());
        return false;
    }
}

    // ELIMINAR
    public boolean eliminar(int id) {
        String sql = "DELETE FROM mascota WHERE id=?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
        int filas = ps.executeUpdate();

        return filas > 0;

    } catch (Exception e) {
        System.out.println("Error al eliminar: " + e.getMessage());
        return false;
    }
    
        
    }
}