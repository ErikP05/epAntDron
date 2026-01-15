package DataAccess.DAOs;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import DataAccess.DTOs.HormigaDTO;
import DataAccess.Helpers.DataHelperSQLiteDAO;
import Infrastructure.AppException;

public class HormigaDAO extends DataHelperSQLiteDAO<HormigaDTO> {

    public HormigaDAO() throws AppException {
        super(HormigaDTO.class, "Hormiga", "IdHormiga");
    }

    // =========================================
    // INSERT ETL (solo con columnas reales)
    // =========================================
    public boolean peCreateGenetico(HormigaDTO h) throws AppException {
        try {

            String sql = """
                INSERT INTO Hormiga
                (IdHormigaTipo, IdSexo, IdEstado, Nombre, Descripcion, Estado)
                VALUES (?,?,?,?,?,?)
            """;

            var conn = openConnection();
            var stmt = conn.prepareStatement(sql);

            stmt.setInt(1, h.getIdHormigaTipo());
            stmt.setInt(2, h.getIdSexo());
            stmt.setInt(3, h.getIdEstado());
            stmt.setString(4, h.getNombre());
            stmt.setString(5, h.getDescripcion());
            stmt.setString(6, "A");

            return stmt.executeUpdate() > 0;

        } catch (Exception e) {
            throw new AppException("Error ETL Hormiga", e, getClass(), "peCreateGenetico");
        }
    }

    // =========================================
    // UPDATE (para transformación genética)
    // =========================================
    public boolean update(HormigaDTO h) throws AppException {
        try {

            String sql = """
                UPDATE Hormiga SET
                IdSexo = ?,
                IdEstado = ?,
                Nombre = ?,
                Descripcion = ?
                WHERE IdHormiga = ?
            """;

            var conn = openConnection();
            var stmt = conn.prepareStatement(sql);

            stmt.setInt(1, h.getIdSexo());
            stmt.setInt(2, h.getIdEstado());
            stmt.setString(3, h.getNombre());
            stmt.setString(4, h.getDescripcion());
            stmt.setInt(5, h.getIdHormiga());

            return stmt.executeUpdate() > 0;

        } catch (Exception e) {
            throw new AppException("Error UPDATE Hormiga", e, getClass(), "update");
        }
    }

    // =========================================
    // SELECT ALL
    // =========================================
    public List<HormigaDTO> readAll() throws AppException {

        List<HormigaDTO> list = new ArrayList<>();

        try {

            String sql = "SELECT * FROM Hormiga";
            Connection conn = openConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                HormigaDTO h = new HormigaDTO();

                h.setIdHormiga(rs.getInt("IdHormiga"));
                h.setIdHormigaTipo(rs.getInt("IdHormigaTipo"));
                h.setIdSexo(rs.getInt("IdSexo"));
                h.setIdEstado(rs.getInt("IdEstado"));
                h.setNombre(rs.getString("Nombre"));
                h.setDescripcion(rs.getString("Descripcion"));
                h.setEstado(rs.getString("Estado"));
                h.setFechaCreacion(rs.getString("FechaCreacion"));
                h.setFechaModifica(rs.getString("FechaModifica"));

                list.add(h);
            }

        } catch (Exception e) {
            throw new AppException("Error READ Hormiga", e, getClass(), "readAll");
        }

        return list;
    }
}
