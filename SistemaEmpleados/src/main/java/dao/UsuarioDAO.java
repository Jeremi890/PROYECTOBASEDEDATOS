package dao;

import conexion.Conexion;
import modelo.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UsuarioDAO {
    
    // ==========================================================
    // MÉTODO 1: INICIAR SESIÓN (El que ya tenías)
    // ==========================================================
    public Usuario iniciarSesion(String cedula, String contrasena) {
        Usuario usu = null;
        Conexion con = new Conexion();
        Connection conexion = con.getConexion();
        
        String sql = "SELECT cedula, nombres, apellidos, tipo_usuario FROM Usuarios WHERE cedula = ? AND contrasena = ?";
        
        try {
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setString(1, cedula);
            ps.setString(2, contrasena);
            
            ResultSet rs = ps.executeQuery();
            
            // Si el login es correcto, empaquetamos los datos en el objeto
            if (rs.next()) {
                usu = new Usuario();
                usu.setCedula(rs.getString("cedula"));
                usu.setNombres(rs.getString("nombres"));
                usu.setApellidos(rs.getString("apellidos"));
                usu.setTipoUsuario(rs.getString("tipo_usuario"));
            }
        } catch (Exception e) {
            System.err.println("Error en login: " + e.getMessage());
        } finally {
            try { if (conexion != null) conexion.close(); } catch (Exception e) {}
        }
        return usu;
    }

    // ==========================================================
    // MÉTODO 2: REGISTRAR USUARIO (El nuevo método)
    // ==========================================================
    public boolean registrarUsuario(String cedula, String nombres, String apellidos, String fechaNacimiento, String celular, String correo, String contrasena, String tipoUsuario) {
        Conexion con = new Conexion();
        Connection conexion = con.getConexion();
        boolean registrado = false;
        
        // La consulta SQL con todos los campos incluyendo la fecha
        String sql = "INSERT INTO Usuarios (cedula, nombres, apellidos, fecha_nacimiento, celular, correo, contrasena, tipo_usuario) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        
        try {
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setString(1, cedula);
            ps.setString(2, nombres);
            ps.setString(3, apellidos);
            ps.setString(4, fechaNacimiento); // Aquí entra la fecha
            ps.setString(5, celular);
            ps.setString(6, correo);
            ps.setString(7, contrasena);
            ps.setString(8, tipoUsuario);
            
            // Si la inserción afecta al menos 1 fila, fue exitosa
            if (ps.executeUpdate() > 0) {
                registrado = true;
            }
        } catch (Exception e) {
            System.err.println("Error al registrar: " + e.getMessage());
        } finally {
            try { if (conexion != null) conexion.close(); } catch (Exception e) {}
        }
        return registrado;
    }
}