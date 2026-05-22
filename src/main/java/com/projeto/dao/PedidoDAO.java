package com.projeto.dao;

import com.projeto.model.Pedido;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class PedidoDAO {

    public void cadastrar(Pedido pedido) {

        String sql = "INSERT INTO pedido(descricao, valor, cliente_id) VALUES (?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, pedido.getDescricao());
            stmt.setDouble(2, pedido.getValor());
            stmt.setInt(3, pedido.getClienteId());

            stmt.executeUpdate();

            System.out.println("Pedido cadastrado!");

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar pedido: " + e.getMessage());
        }
    }

    public void listar() {

        String sql = "SELECT * FROM pedido";

        try (Connection conn = ConnectionFactory.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                Pedido pedido = new Pedido();

                pedido.setId(rs.getInt("id"));
                pedido.setDescricao(rs.getString("descricao"));
                pedido.setValor(rs.getDouble("valor"));
                pedido.setClienteId(rs.getInt("cliente_id"));

                System.out.println(pedido);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar pedidos: " + e.getMessage());
        }
    }

    public void atualizar(Pedido pedido) {

        String sql = "UPDATE pedido SET descricao=?, valor=?, cliente_id=? WHERE id=?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, pedido.getDescricao());
            stmt.setDouble(2, pedido.getValor());
            stmt.setInt(3, pedido.getClienteId());
            stmt.setInt(4, pedido.getId());

            stmt.executeUpdate();

            System.out.println("Pedido atualizado!");

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar pedido: " + e.getMessage());
        }
    }

    public void excluir(int id) {

        String sql = "DELETE FROM pedido WHERE id=?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            stmt.executeUpdate();

            System.out.println("Pedido excluído!");

        } catch (SQLException e) {
            System.out.println("Erro ao excluir pedido: " + e.getMessage());
        }
    }
}