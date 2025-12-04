/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package services;

import dtos.ProfileDTO;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.Random;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;

/**
 *
 * @author Hp
 */
public class PerfilesService {


    private static PerfilesService instanceBD;
    
    private static final String URL = "jdbc:mysql://localhost:3306/matchmaker_db?serverTimezone=UTC";
    private static final String USER = "root";     
    private static final String PASS = "root";   

    private PerfilesService() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static PerfilesService getInstanceBD() {
        if (instanceBD == null) {
            instanceBD = new PerfilesService();
        }
        return instanceBD;
    }
    
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public void agregarPerfil(ProfileDTO perfil) {//POST
         String sql = "INSERT INTO perfiles (nombre, apellido_paterno, apellido_materno, email, genero, pais, edad, foto) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, perfil.getNombre());
            stmt.setString(2, perfil.getApellidoPaterno());
            stmt.setString(3, perfil.getApellidoMaterno());
            stmt.setString(4, perfil.getEmail());
            stmt.setString(5, perfil.getGenero());
            stmt.setString(6, perfil.getPais());
            stmt.setInt(7, perfil.getEdad());
            stmt.setString(8, perfil.getFoto());

            stmt.executeUpdate(); //aqui guardo el perfil
            
        } catch (SQLException e) {
            e.printStackTrace(); 
        }
    }

    public ProfileDTO obtenerPerfilCandidato(String genero, String pais, int edad) {//GET
        List<ProfileDTO> candidatos = new ArrayList<>();

        String sql = "SELECT * FROM perfiles WHERE genero = ? AND pais = ? AND edad = ?";

        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, genero);
            stmt.setString(2, pais);
            stmt.setInt(3, edad);

            ResultSet rs = stmt.executeQuery(); //aqui se ejecuta la consulta y aqui guardo los resultados de la misma consulta

            
            while (rs.next()) {
                ProfileDTO perfil = new ProfileDTO();
                perfil.setNombre(rs.getString("nombre"));
                perfil.setApellidoPaterno(rs.getString("apellido_paterno"));
                perfil.setEmail(rs.getString("email"));
                perfil.setGenero(rs.getString("genero"));
                perfil.setPais(rs.getString("pais"));
                perfil.setEdad(rs.getInt("edad"));
                perfil.setFoto(rs.getString("foto"));

                candidatos.add(perfil);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        if (candidatos.isEmpty()) {
            return null;
        }
        Random rand = new Random();
        return candidatos.get(rand.nextInt(candidatos.size()));//para regresar un perfil random PUNTO 4
    }
}
