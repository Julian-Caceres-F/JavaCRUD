package org.example;
import java.sql.*;
import java.util.*;
public class PeliculaDAO {
    private static Pelicula leer(ResultSet rs) throws SQLException {
        return new Pelicula(rs.getInt("id"), rs.getString("titulo"), rs.getString("director"), rs.getInt("anio_estreno"), rs.getString("genero"), rs.getString("formato"));
    }
    private static void datos(PreparedStatement ps, Pelicula p) throws SQLException {
        ps.setString(1,p.getTitulo()); ps.setString(2,p.getDirector()); ps.setInt(3,p.getAnio_estreno()); ps.setString(4,p.getGenero()); ps.setString(5,p.getFormato());
    }
    public static void crearPelicula(Pelicula p) throws SQLException {
        String sql="INSERT INTO peliculas (titulo,director,anio_estreno,genero,formato) VALUES (?,?,?,?,?)";
        try(Connection c=ConexionDB.conectar(); PreparedStatement ps=c.prepareStatement(sql)) { datos(ps,p); ps.executeUpdate(); }
    }
    private static List<Pelicula> consultar(String sql, String genero) throws SQLException {
        List<Pelicula> lista=new ArrayList<>();
        try(Connection c=ConexionDB.conectar(); PreparedStatement ps=c.prepareStatement(sql)) {
            if(genero!=null) ps.setString(1,genero);
            try(ResultSet rs=ps.executeQuery()){ while(rs.next()) lista.add(leer(rs)); }
        }
        return lista;
    }
    public static List<Pelicula> obtenerTodasPeliculas() throws SQLException { return consultar("SELECT * FROM peliculas ORDER BY id",null); }
    public static List<Pelicula> filtrarPorGenero(String genero) throws SQLException { return consultar("SELECT * FROM peliculas WHERE LOWER(genero)=LOWER(?) ORDER BY id",genero); }
    public static List<Pelicula> ordenarPorAnio(boolean ascendente) throws SQLException { return consultar(ascendente ? "SELECT * FROM peliculas ORDER BY anio_estreno ASC,id" : "SELECT * FROM peliculas ORDER BY anio_estreno DESC,id",null); }
    public static Pelicula buscarPelicula(int id) throws SQLException {
        try(Connection c=ConexionDB.conectar(); PreparedStatement ps=c.prepareStatement("SELECT * FROM peliculas WHERE id=?")) {
            ps.setInt(1,id); try(ResultSet rs=ps.executeQuery()){ return rs.next()?leer(rs):null; }
        }
    }
    public static boolean actualizarPelicula(Pelicula p) throws SQLException {
        try(Connection c=ConexionDB.conectar(); PreparedStatement ps=c.prepareStatement("UPDATE peliculas SET titulo=?,director=?,anio_estreno=?,genero=?,formato=? WHERE id=?")) {
            datos(ps,p); ps.setInt(6,p.getId()); return ps.executeUpdate()>0;
        }
    }
    public static boolean eliminarPelicula(int id) throws SQLException {
        try(Connection c=ConexionDB.conectar(); PreparedStatement ps=c.prepareStatement("DELETE FROM peliculas WHERE id=?")) { ps.setInt(1,id); return ps.executeUpdate()>0; }
    }
}
