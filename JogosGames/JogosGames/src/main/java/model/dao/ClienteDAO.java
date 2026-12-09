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
import model.bean.Cliente;

/**
 *
 * @author Aluno
 */
public class ClienteDAO {
    public void create(Cliente c){
       Connection con = Conexao.getConexao();
       PreparedStatement stmt = null;
       
       try{
           String query = "INSERT INTO cliente(cpf, nome, telefone, email, senha) VALUES(?,?,?,?,?)";
           stmt = con.prepareStatement(query);
           stmt.setString(1, c.getCpf());
           stmt.setString(2, c.getNome());
           stmt.setString(3, c.getTelefone());
           stmt.setString(4, c.getEmail());
           stmt.setString(5, c.getSenha());
           
           stmt.executeUpdate();
           
           JOptionPane.showMessageDialog(null, "Cliente cadastrado com sucesso!");
       }
       catch(SQLException ex){
           JOptionPane.showMessageDialog(null, "falha ao cadastrar Cliente. Erro: " + ex.getMessage());
       }
       finally{
           Conexao.fecharConexao(con, stmt);
       }
    }
    
    public ArrayList<Cliente> read(){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Cliente> listaClientes = new ArrayList();
        
        try {
            String query = "SELECT * FROM cliente";
            stmt = con.prepareStatement(query);
            
            rs = stmt.executeQuery();
            
            while(rs.next()){
                Cliente c = new Cliente();
                c.setIdCliente(rs.getInt("idCliente"));
                c.setCpf(rs.getString("cpf"));
                c.setNome(rs.getString("nome"));
                c.setTelefone(rs.getString("telefone"));
                c.setEmail(rs.getString("email"));
                c.setSenha(rs.getString("senha"));
                
                listaClientes.add(c);
            }
        }   
        
        catch(SQLException ex){
                JOptionPane.showMessageDialog(null, "falha ao consultar Clientes. Erro: " + ex.getMessage());
        }
        finally{
                Conexao.fecharConexao(con, stmt, rs);
        }
        
        return listaClientes;
    }
    
    public Cliente read(int id){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            String query = "SELECT * FROM cliente WHERE idCliente = ?";
            stmt = con.prepareStatement(query);
            
            stmt.setInt(1, id);
            
            rs = stmt.executeQuery();
            
            if(rs.next()){
                Cliente c = new Cliente();
                c.setIdCliente(rs.getInt("idCliente"));
                c.setCpf(rs.getString("cpf"));
                c.setNome(rs.getString("nome"));
                c.setTelefone(rs.getString("telefone"));
                c.setEmail(rs.getString("email"));
                c.setSenha(rs.getString("senha"));
                
               return c;
            }
        }   
        
        catch(SQLException ex){
                JOptionPane.showMessageDialog(null, "falha ao buscar Cliente. Erro: " + ex.getMessage());
        }
        finally{
                Conexao.fecharConexao(con, stmt, rs);
        }
        
        return null;
    }
    
    public void update(Cliente c){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try{
            String query = "UPDATE cliente "
                    + "SET cpf = ?, nome = ?, telefone = ?, email = ?, senha = ? "
                    + "WHERE idCliente = ?";
            
            stmt = con.prepareStatement(query);
            stmt.setString(1, c.getCpf());
            stmt.setString(2, c.getNome());
            stmt.setString(3, c.getTelefone());
            stmt.setString(4, c.getEmail());
            stmt.setString(5, c.getSenha());
            stmt.setInt(6, c.getIdCliente());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Cliente atualizado com sucesso!");
        }
        catch(SQLException ex){
            JOptionPane.showMessageDialog(null, "falha ao editar Cliente. Erro: " + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt);
        }
    }
    
    public void destroy(Cliente c){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try{
            String query = "DELETE FROM cliente WHERE idCliente = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, c.getIdCliente());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Cliente excluido com sucesso!");
        }
        catch(SQLException ex){
            JOptionPane.showMessageDialog(null, "falha ao excluir Cliente. Erro: " + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt);
        }
    }
}
