/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.dao;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.bean.Endereco;
import java.sql.Date;
import model.bean.Cliente;

/**
 *
 * @author Aluno
 */
public class EnderecoDAO {
    public void create(Endereco e){
       Connection con = Conexao.getConexao();
       PreparedStatement stmt = null;
       // 
       try{
           String query = "INSERT INTO endereco (rua, bairro, numero, cidade, estado, cep, idCliente) VALUES(?,?,?,?,?,?,?)";
           stmt = con.prepareStatement(query);
           stmt.setString(1, e.getRua());
           stmt.setString(2, e.getBairro());
           stmt.setString(3, e.getNumero());
           stmt.setString(4, e.getCidade());
           stmt.setString(5, e.getEstado());
           stmt.setInt(6, e.getCep());
           
           stmt.setInt(7, e.getCliente().getIdCliente()); // Associação com a classe Cliente
           
           stmt.executeUpdate();
           
           JOptionPane.showMessageDialog(null, "Endereço cadastrado com sucesso!");
       }
       catch(SQLException ex){
           JOptionPane.showMessageDialog(null, "falha ao cadastrar Endereço. Erro: " + ex.getMessage());
       }
       finally{
           Conexao.fecharConexao(con, stmt);
       }
    }
    
    public ArrayList<Endereco> read(){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Endereco> listaEndereco = new ArrayList();
        
        try {
            String query = "SELECT * FROM Endereco";
            stmt = con.prepareStatement(query);
            
            rs = stmt.executeQuery();
            
            while(rs.next()){
                Endereco e = new Endereco();
                e.setIdEndereco(rs.getInt("idEndereco"));
                e.setRua(rs.getString("rua"));
                e.setBairro(rs.getString("bairro"));
                e.setNumero(rs.getString("numero"));
                e.setCidade(rs.getString("cidade"));
                e.setEstado(rs.getString("estado"));
                e.setCep(rs.getInt("cep"));
                
                // Definir o atributo da associação (fk)
                ClienteDAO daoCliente = new ClienteDAO();
                Cliente cli = daoCliente.read(rs.getInt("idCliente"));
                e.setCliente(cli);
                
                listaEndereco.add(e);
            }
        }   
        
        catch(SQLException ex){
                JOptionPane.showMessageDialog(null, "falha ao consultar Endereço. Erro: " + ex.getMessage());
        }
        finally{
                Conexao.fecharConexao(con, stmt, rs);
        }
        
        return listaEndereco;
    }
    
    public Endereco read(int idEndereco){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            String query = "SELECT * FROM endereco WHERE idEndereco = ?";
            stmt = con.prepareStatement(query);
            
            stmt.setInt(1, idEndereco);
            
            rs = stmt.executeQuery();
            
            if(rs.next()){
                
                Endereco e = new Endereco();
        
                e.setIdEndereco(rs.getInt("idEndereco"));
                e.setRua(rs.getString("rua"));               
                e.setBairro(rs.getString("bairro"));         
                e.setNumero(rs.getString("numero"));
                e.setCidade(rs.getString("cidade"));
                e.setEstado(rs.getString("estado"));
                e.setCep(rs.getInt("cep"));
                
                // Definir o atributo da associação (fk)
                ClienteDAO daoCliente = new ClienteDAO();
                Cliente cli = daoCliente.read(rs.getInt("idCliente"));
                e.setCliente(cli);
                
                return e;
            }
        }   
        
        catch(SQLException ex){
                JOptionPane.showMessageDialog(null, "falha ao buscar Endereço. Erro: " + ex.getMessage());
        }
        finally{
                Conexao.fecharConexao(con, stmt, rs);
        }
        
        return null;
    }
    
    public void update(Endereco e){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try{
            String query = "UPDATE endereco "
                    + "SET rua = ?, bairro = ?, numero = ?, cidade = ?, estado = ?, cep = ?, idCliente = ? "
                    + "WHERE idEndereco = ? ";
            
            stmt = con.prepareStatement(query);
            stmt.setString(1, e.getRua());
            stmt.setString(2, e.getBairro());
            stmt.setString(3, e.getNumero());
            stmt.setString(4, e.getCidade());
            stmt.setString(5, e.getEstado());
            stmt.setInt(6, e.getCep());
            stmt.setInt(7, e.getCliente(). getIdCliente());
            stmt.setInt(8, e.getIdEndereco());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Endereço atualizado com sucesso!");
        }
        catch(SQLException ex){
            JOptionPane.showMessageDialog(null, "falha ao editar Endereço. Erro: " + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt);
        }
    }
    
    public void destroy(Endereco e){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try{
            String query = "DELETE FROM endereco WHERE idEndereco = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, e.getIdEndereco());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Endereco excluido com sucesso!");
        }
        catch(SQLException ex){
            JOptionPane.showMessageDialog(null, "falha ao excluir Compra. Erro: " + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt);
        }
    }
}

