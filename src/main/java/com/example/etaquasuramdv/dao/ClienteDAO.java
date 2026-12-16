package com.example.etaquasuramdv.dao;

import com.example.etaquasuramdv.conexion.Conexion;
import com.example.etaquasuramdv.model.Cliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO implements ICrudeable<Cliente> {

    @Override
    public void create(Cliente t) throws SQLException {
        String sql = "INSERT INTO cliente (nombres, apellidos, telefono, correo, rut) " +
                "VALUES (?,?,?,?,?)";
        try (Connection c = Conexion.conectar()) {
            PreparedStatement ps = c.prepareStatement(sql);
            cargarDatos(ps, t);
            ps.executeUpdate();
        }
    }

    @Override
    public List<Cliente> read() throws SQLException {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM cliente";
        try (Connection c = Conexion.conectar()) {
            PreparedStatement ps = c.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            {
                //Cada fila del resultado devuelve un objeto de Cliente
                while (rs.next()) {
                    lista.add(new Cliente(rs.getString("rut"), rs.getString("nombres"),
                            rs.getString("apellidos"), rs.getString("telefono"),
                            rs.getString("correo")));
                }
            }
            return lista;
        }
    }

    @Override
    public void update(Cliente cliente) throws SQLException {
        String sql = "UPDATE cliente SET nombres=?, apellidos=?, telefono=?, correo=? " +
                "WHERE rut=?";
        try (Connection c = Conexion.conectar()) {
            PreparedStatement ps = c.prepareStatement(sql);
            {
                cargarDatos(ps, cliente);
                ps.executeUpdate();
            }
        }
    }

    @Override
    public void delete(Cliente cliente) throws SQLException {
        String sql = "DELETE FROM cliente WHERE rut=?";
        try (Connection c = Conexion.conectar()) {
            PreparedStatement ps = c.prepareStatement(sql);
            {
                ps.setString(1, cliente.getRut());
                ps.executeUpdate();
            }
        }
    }

    public void cargarDatos(PreparedStatement ps, Cliente t) throws SQLException {
        ps.setString(1, t.getNombres());
        ps.setString(2, t.getApellidos());
        ps.setString(3, t.getTelefono());
        ps.setString(4, t.getCorreo());
        ps.setString(5, t.getRut());
    }
}
