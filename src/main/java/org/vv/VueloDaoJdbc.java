package org.vv;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VueloDaoJdbc implements VueloDao {

    @Override
    public Vuelo buscarPorId(int id) {
        return null;
    }

    @Override
    public List<Vuelo> buscarTodos() {
        List<Vuelo> vuelos = new ArrayList<>();
        String sql = "SELECT * FROM vuelo";

        try (Connection con = ConexionBD.getConexion();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                vuelos.add(mapear(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error al listar vuelos", e);
        }
        return vuelos;
    }

    @Override
    public int guardar(Vuelo v) {
        return 0;
    }

    @Override
    public void actualizar(Vuelo v) {

    }

    @Override
    public void eliminarPorId(int id) {

    }

    // Convierte una fila de la BD en un objeto Vuelo
    private Vuelo mapear(ResultSet rs) throws SQLException {
        Vuelo v = new Vuelo();
        v.setId(rs.getInt("id"));
        v.setOrigen(rs.getString("origen"));
        v.setDestino(rs.getString("destino"));
        v.setPlazas(rs.getInt("plazas"));
        v.setPrecio(rs.getDouble("precio"));
        return v;
    }

    // Los demás métodos los dejas como los generó IntelliJ (vacíos) por ahora
}