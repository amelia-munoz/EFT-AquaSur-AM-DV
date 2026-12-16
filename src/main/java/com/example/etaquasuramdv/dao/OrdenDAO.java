package com.example.etaquasuramdv.dao;

import com.example.etaquasuramdv.conexion.Conexion;
import com.example.etaquasuramdv.model.*;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class OrdenDAO implements ICrudeable<Orden> {

    @Override
    public void create(Orden orden) throws SQLException {
        String sql = "INSERT INTO orden (cod_orden, fecha_ingreso, rut_cliente, id_tipo_servicio, id_modalidad, id_estado) " +
                "VALUES (?, ?, ?, (SELECT id_tipo_servicio FROM tipo_servicio WHERE nom_tipo_servicio=?), " +
                "(SELECT id_modalidad FROM modalidad WHERE nom_modalidad=?), " +
                "(SELECT id_estado FROM estado WHERE nom_estado=?))";
        try (Connection c = Conexion.conectar()) {
            PreparedStatement ps = c.prepareStatement(sql);
            ps.setString(1, orden.getCodigo());
            ps.setDate(2, Date.valueOf(orden.getFechaIngreso()));
            ps.setString(3, orden.getCliente().getRut());
            ps.setString(4, orden.getServicio().name());
            ps.setString(5, orden.getModalidad().name());
            ps.setString(6, orden.getEstado().name());
            ps.executeUpdate();

            guardarDetalle(c, orden);
        }
    }

    @Override
    public List<Orden> read() throws SQLException {
        List<Orden> ordenes = new ArrayList<>();
        String sql = "SELECT o.cod_orden, o.fecha_ingreso, c.rut, c.nombres, c.apellidos, c.telefono, c.correo, " +
                "ts.nom_tipo_servicio AS tipo, m.nom_modalidad AS modalidad, e.nom_estado AS estado, " +
                "lp.peso, ls.cantidad, cat.nom_categoria AS categoria " +
                "FROM orden o " +
                "JOIN cliente c ON o.rut_cliente = c.rut " +
                "JOIN tipo_servicio ts ON o.id_tipo_servicio = ts.id_tipo_servicio " +
                "JOIN modalidad m ON o.id_modalidad = m.id_modalidad " +
                "JOIN estado e ON o.id_estado = e.id_estado " +
                "LEFT JOIN lavado_peso lp ON o.cod_orden = lp.cod_orden " +
                "LEFT JOIN lavado_seco ls ON o.cod_orden = ls.cod_orden " +
                "LEFT JOIN categoria cat ON ls.id_categoria = cat.id_categoria";
        try (Connection c = Conexion.conectar()) {
            PreparedStatement ps = c.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            {
                while (rs.next()) {
                    String codigo = rs.getString("cod_orden");
                    LocalDate fecha = rs.getDate("fecha_ingreso").toLocalDate();
                    Cliente cliente = new Cliente(rs.getString("rut"), rs.getString("nombres"),
                            rs.getString("apellidos"), rs.getString("telefono"), rs.getString("correo"));
                    EModalidad modalidad = EModalidad.valueOf(rs.getString("modalidad"));
                    Orden o;
                    if (rs.getString("tipo").equals("LAVADO_PESO")) {
                        o = new LavadoPeso(codigo, fecha, modalidad, rs.getDouble("peso"), cliente);
                    } else {
                        o = new LavadoSeco(codigo, fecha, modalidad, cliente,
                                ECategoria.valueOf(rs.getString("categoria")), rs.getInt("cantidad"));
                    }
                    o.setEstado(EEstado.valueOf(rs.getString("estado")));
                    ordenes.add(o);
                }
            }
            return ordenes;
        }
    }

    @Override
    public void update(Orden o) throws SQLException {
        String sql = "UPDATE orden SET fecha_ingreso=?, rut_cliente=?, " +
                "id_tipo_servicio=(SELECT id_tipo_servicio FROM tipo_servicio WHERE nom_tipo_servicio=?), " +
                "id_modalidad=(SELECT id_modalidad FROM modalidad WHERE nom_modalidad=?), " +
                "id_estado=(SELECT id_estado FROM estado WHERE nom_estado=?) WHERE cod_orden=?";
        try (Connection c = Conexion.conectar()) {
            PreparedStatement ps = c.prepareStatement(sql);
            ps.setDate(1, Date.valueOf(o.getFechaIngreso()));
            ps.setString(2, o.getCliente().getRut());
            ps.setString(3, o.getServicio().name());
            ps.setString(4, o.getModalidad().name());
            ps.setString(5, o.getEstado().name());
            ps.setString(6, o.getCodigo());
            ps.executeUpdate();

            PreparedStatement borrarPeso = c.prepareStatement("DELETE FROM lavado_peso WHERE cod_orden=?");
            borrarPeso.setString(1, o.getCodigo());
            borrarPeso.executeUpdate();

            PreparedStatement borrarSeco = c.prepareStatement("DELETE FROM lavado_seco WHERE cod_orden=?");
            borrarSeco.setString(1, o.getCodigo());
            borrarSeco.executeUpdate();

            guardarDetalle(c, o);
        }
    }

    @Override
    public void delete(Orden o) throws SQLException {
        String sql = "DELETE FROM orden WHERE cod_orden=?";
        try (Connection c = Conexion.conectar()) {
            PreparedStatement ps = c.prepareStatement(sql);
            {
                ps.setString(1, o.getCodigo());
                ps.executeUpdate();
            }
        }
    }

    private void guardarDetalle(Connection c, Orden o) throws SQLException {
        if (o instanceof LavadoPeso lp) {
            String sql = "INSERT INTO lavado_peso (cod_orden, peso, precio_por_kg) VALUES (?, ?, 3500)";
            PreparedStatement ps = c.prepareStatement(sql);
            ps.setString(1, o.getCodigo());
            ps.setDouble(2, lp.getPeso());
            ps.executeUpdate();
        } else if (o instanceof LavadoSeco ls) {
            String sql = "INSERT INTO lavado_seco (cod_orden, id_categoria, cantidad) " +
                    "VALUES (?, (SELECT id_categoria FROM categoria WHERE nom_categoria=?), ?)";
            PreparedStatement ps = c.prepareStatement(sql);
            ps.setString(1, o.getCodigo());
            ps.setString(2, ls.getCategoria().name());
            ps.setInt(3, ls.getCantidadCategoria());
            ps.executeUpdate();
        }
    }
}
