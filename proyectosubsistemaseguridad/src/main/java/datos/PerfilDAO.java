package datos;

import domain.Perfil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PerfilDAO {

    private static final String SQL_SELECT =
            "SELECT PerCodigo, PerNombre, PerEstado FROM Perfiles";

    private static final String SQL_INSERT =
            "INSERT INTO Perfiles(PerNombre, PerEstado) VALUES(?, ?)";

    private static final String SQL_UPDATE =
            "UPDATE Perfiles SET PerNombre=?, PerEstado=? WHERE PerCodigo=?";

    private static final String SQL_DELETE =
            "DELETE FROM Perfiles WHERE PerCodigo=?";

    private static final String SQL_QUERY =
            "SELECT PerCodigo, PerNombre, PerEstado FROM Perfiles WHERE PerCodigo=?";

    public List<Perfil> select() {

        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        Perfil perfil = null;
        List<Perfil> perfiles = new ArrayList<>();

        try {

            conn = Conexion.getConnection();
            stmt = conn.prepareStatement(SQL_SELECT);
            rs = stmt.executeQuery();

            while (rs.next()) {

                int codigo = rs.getInt("PerCodigo");
                String nombre = rs.getString("PerNombre");
                String estado = rs.getString("PerEstado");

                perfil = new Perfil();
                perfil.setPerCodigo(codigo);
                perfil.setPerNombre(nombre);
                perfil.setPerEstado(estado);

                perfiles.add(perfil);
            }

        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        } finally {

            Conexion.close(rs);
            Conexion.close(stmt);
            Conexion.close(conn);
        }

        return perfiles;
    }

    public int insert(Perfil perfil) {

        Connection conn = null;
        PreparedStatement stmt = null;
        int rows = 0;

        try {

            conn = Conexion.getConnection();
            stmt = conn.prepareStatement(SQL_INSERT);

            stmt.setString(1, perfil.getPerNombre());
            stmt.setString(2, perfil.getPerEstado());

            System.out.println("Ejecutando query: " + SQL_INSERT);

            rows = stmt.executeUpdate();

            System.out.println("Registros insertados: " + rows);

        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        } finally {

            Conexion.close(stmt);
            Conexion.close(conn);
        }

        return rows;
    }

    public int update(Perfil perfil) {

        Connection conn = null;
        PreparedStatement stmt = null;
        int rows = 0;

        try {

            conn = Conexion.getConnection();
            stmt = conn.prepareStatement(SQL_UPDATE);

            stmt.setString(1, perfil.getPerNombre());
            stmt.setString(2, perfil.getPerEstado());
            stmt.setInt(3, perfil.getPerCodigo());

            System.out.println("Ejecutando query: " + SQL_UPDATE);

            rows = stmt.executeUpdate();

            System.out.println("Registros actualizados: " + rows);

        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        } finally {

            Conexion.close(stmt);
            Conexion.close(conn);
        }

        return rows;
    }

    public int delete(Perfil perfil) {

        Connection conn = null;
        PreparedStatement stmt = null;
        int rows = 0;

        try {

            conn = Conexion.getConnection();
            stmt = conn.prepareStatement(SQL_DELETE);

            stmt.setInt(1, perfil.getPerCodigo());

            System.out.println("Ejecutando query: " + SQL_DELETE);

            rows = stmt.executeUpdate();

            System.out.println("Registros eliminados: " + rows);

        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        } finally {

            Conexion.close(stmt);
            Conexion.close(conn);
        }

        return rows;
    }

    public Perfil query(Perfil perfil) {

        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {

            conn = Conexion.getConnection();
            stmt = conn.prepareStatement(SQL_QUERY);

            stmt.setInt(1, perfil.getPerCodigo());

            rs = stmt.executeQuery();

            while (rs.next()) {

                int codigo = rs.getInt("PerCodigo");
                String nombre = rs.getString("PerNombre");
                String estado = rs.getString("PerEstado");

                perfil = new Perfil();
                perfil.setPerCodigo(codigo);
                perfil.setPerNombre(nombre);
                perfil.setPerEstado(estado);
            }

        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        } finally {

            Conexion.close(rs);
            Conexion.close(stmt);
            Conexion.close(conn);
        }

        return perfil;
    }
}