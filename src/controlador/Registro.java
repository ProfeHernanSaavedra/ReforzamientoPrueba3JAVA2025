
package controlador;

import bd.Conexion;
import modelo.Libro;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Papá
 * 
 */
public class Registro {
    
     //métodos conectados a las BD --> las consultas SQL
    //CRUD
    
    public boolean agregar(Libro libro)
    {
        try {
            
            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();
            
            String query = "INSERT INTO libro VALUES(?,?,?,?,?,?,?)";
            PreparedStatement stmt = cnx.prepareStatement(query);
            stmt.setString(1, libro.getCodigo());
            stmt.setString(2, libro.getNombre());
            stmt.setString(3, libro.getFormato());
            stmt.setInt(4, libro.getPagina());
            stmt.setString(5, libro.getCategoria());
            stmt.setString(6, libro.getAutor());
            stmt.setBoolean(7, libro.isNuevo());
            
            stmt.executeUpdate();
            stmt.close();
            cnx.close();
            
            return true;
            
            
        } catch (SQLException e) {
            System.out.println("Error de SQL al agregar un libro " + e.getMessage());
            return false;
            
        }
    }
    
    public boolean actualizar(Libro libro)
    {
        try {
            
            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();
            
            String query = "UPDATE libro SET nombre = ?,formato = ?,pagina = ?,categoria = ?,autor = ?,nuevo = ? WHERE codigo = ?";
            PreparedStatement stmt = cnx.prepareStatement(query);
            
            stmt.setString(1, libro.getNombre());
            stmt.setString(2, libro.getFormato());
            stmt.setInt(3, libro.getPagina());
            stmt.setString(4, libro.getCategoria());
            stmt.setString(5, libro.getAutor());
            stmt.setBoolean(6, libro.isNuevo());
            stmt.setString(7, libro.getCodigo());
            
            stmt.executeUpdate();
            stmt.close();
            cnx.close();
            
            return true;
            
            
        } catch (SQLException e) {
            System.out.println("Error de SQL al actualizar un libro " + e.getMessage());
            return false;
            
        }
    }
    
    public boolean eliminar(String codigo)
    {
        try {
            
            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();
            
            String query = "DELETE FROM libro WHERE codigo = ?";
            PreparedStatement stmt = cnx.prepareStatement(query);
            
            stmt.setString(1, codigo);
          
            
            stmt.executeUpdate();
            stmt.close();
            cnx.close();
            
            return true;
            
            
        } catch (SQLException e) {
            System.out.println("Error de SQL al eliminar un libro " + e.getMessage());
            return false;
            
        }
    }
    
    public Libro buscarPorCodigo(String codigo)
    {
        Libro libro = new Libro();
        try {
            
            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();
            
            String query = "SELECT * FROM libro WHERE codigo = ?";
            PreparedStatement stmt = cnx.prepareStatement(query);
            
            stmt.setString(1, codigo);
            
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                libro.setCodigo(rs.getString("codigo"));
                libro.setNombre(rs.getString("nombre"));
                libro.setFormato(rs.getString("formato"));
                libro.setPagina(rs.getInt("pagina"));
                libro.setCategoria(rs.getString("categoria"));
                libro.setAutor(rs.getString("autor"));
                libro.setNuevo(rs.getBoolean("nuevo"));
                
            }
            rs.close();
            stmt.close();
            cnx.close();
        } catch (SQLException e) {
            System.out.println("Error de SQL al Consultar libro por codigo " + e.getMessage());
            
        }
        return libro;
    }
   
    public List<Libro> buscarTodos()
    {
        List<Libro> lista = new ArrayList<>();
        
        try {
            
            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();
            
            String query = "SELECT * FROM libro";
            PreparedStatement stmt = cnx.prepareStatement(query);
            
            
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Libro libro = new Libro();
                libro.setCodigo(rs.getString("codigo"));
                libro.setNombre(rs.getString("nombre"));
                libro.setFormato(rs.getString("formato"));
                libro.setPagina(rs.getInt("pagina"));
                libro.setCategoria(rs.getString("categoria"));
                libro.setAutor(rs.getString("autor"));
                libro.setNuevo(rs.getBoolean("nuevo"));
                
                lista.add(libro);
                
            }
            rs.close();
            stmt.close();
            cnx.close();
        } catch (SQLException e) {
            System.out.println("Error de SQL al Consultar libro por codigo " + e.getMessage());
            
        }
        return lista;
    }
    
    public List<String> cargarCategoria()
    {
        List<String> nombreCategorias = new ArrayList<>();
        
        try {
            
            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();
            
            String query = "SELECT * FROM categoria";
            PreparedStatement stmt = cnx.prepareStatement(query);
            
            
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                nombreCategorias.add(rs.getString("nombreCategoria"));
                                
            }
            rs.close();
            stmt.close();
            cnx.close();
        } catch (SQLException e) {
            System.out.println("Error de SQL al Consultar Categoria" + e.getMessage());
            
        }
        return nombreCategorias;
    }
    
    
}
