package com.example.etaquasuramdv.dao;

import com.example.etaquasuramdv.conexion.Conexion;
import com.example.etaquasuramdv.model.*;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class OrdenesDAO implements ICrudeable<Orden> {

    @Override
    public void create(Orden t) throws SQLException {
        String sql = "INSERT INTO orden (fecha_ingreso, servicio, modalidad, estado, " +
                "rut_cliente,peso, categoria, cantidad,codigo)" +
                "VALUES (?,?,?,?,?,?,?,?,?)";

        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            cargarDatos(ps, t);
            ps.executeUpdate();
        }

    }

    @Override
    public void update(Orden orden) throws SQLException {

        String sql =
                "UPDATE orden SET fecha_ingreso=?, servicio=?, modalidad=?,estado=?,"
                        + "rut_cliente=?, peso=?, categoria=?, cantidad=? WHERE codigo=?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            cargarDatos(ps, orden);
            ps.executeUpdate();
        }


    }

    @Override
    public void delete(Orden orden) throws SQLException {
        String sql = "DELETE FROM orden WHERE codigo=?";

        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, orden.getCodigo());
            ps.executeUpdate();
        }
    }

    @Override
    public List<Orden> list() throws SQLException {
        List<Orden> lista = new ArrayList<>();

        String sql = "SELECT * FROM orden JOIN cliente ON orden.rut_cliente = cliente.rut";

        //Abrir conexion con base de datos
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             //Ejecución de Query y devuelve resultados
             ResultSet rs = ps.executeQuery()) {

            //Lectura de cada fila del resulttado de la consulta
            while (rs.next()) {
                //Rescatar datos según el nombre de la columna
                String codigo = rs.getString("codigo");
                LocalDate fecha = rs.getDate("fecha_ingreso").toLocalDate();
                EModalidad modalidad = EModalidad.valueOf(rs.getString("modalidad"));
                //Declaración sin objeto - Se adecua según la condicional de lavado
                Orden o;

                //Creación de cliente con datos de la fila para agg al constructor de la orden
                Cliente cliente = new Cliente(rs.getString("rut"), rs.getString("nombres"),
                        rs.getString("apellidos"), rs.getString("telefono"), rs.getString("correo"));

                //Segun el tipo de lavado, se decide que orden crear
                if (ETipoServicio.valueOf(rs.getString("servicio")) == ETipoServicio.LAVADO_PESO) {
                    o = new LavadoPeso(codigo, fecha, modalidad,rs.getDouble("peso"), cliente);
                } else {
                    o = new LavadoSeco(codigo, fecha, modalidad,cliente,
                            ECategoria.valueOf(rs.getString("categoria")), rs.getInt("cantidad"));
                }

                //Setear estado según la base de datos
                o.setEstado(EEstado.valueOf(rs.getString("estado")));
                lista.add(o);
            }
        }
        return lista;
    }

    public void cargarDatos(PreparedStatement ps, Orden t) throws SQLException {

        ps.setDate(1, Date.valueOf(t.getFechaIngreso()));
        ps.setString(2, t.getServicio().name());
        ps.setString(3, t.getModalidad().name());
        ps.setString(4, t.getEstado().name());
        ps.setString(5, t.getCliente().getRut());

        ps.setObject(6, null);
        ps.setObject(7, null);
        ps.setObject(8, null);

        if (t instanceof LavadoPeso) {
            LavadoPeso lp = (LavadoPeso) t;
            ps.setDouble(6, lp.getPeso());
        } else if (t instanceof LavadoSeco) {
            LavadoSeco ls = (LavadoSeco) t;
            ps.setString(7, ls.getCategoria().name());
            ps.setInt(8, ls.getCantidadCategoria());
        }

        ps.setString(9, t.getCodigo());

    }

}
