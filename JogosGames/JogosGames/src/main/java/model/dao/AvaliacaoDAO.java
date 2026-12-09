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
import model.bean.Avaliacao;
import model.bean.Cliente;
import model.bean.Jogo;
/**
 *
 * @author Aluno
 */
public class AvaliacaoDAO {
    public void create(Avaliacao a){
       Connection con = Conexao.getConexao();
       PreparedStatement stmt = null;
       // 
       try{
           String query = "INSERT INTO avaliacao (avaliacao, descricao, idJogo, idCliente) VALUES(?,?,?,?)";
           stmt = con.prepareStatement(query);
           stmt.setInt(1, a.getAvaliacao());
           stmt.setString(2, a.getDescricao());
           
           stmt.setInt(3, a.getJogo().getIdJogo()); 
           stmt.setInt(4, a.getCliente().getIdCliente()); // Associação com a classe Cliente
           
           stmt.executeUpdate();
           
           JOptionPane.showMessageDialog(null, "Avaliação cadastrado com sucesso!");
       }
       catch(SQLException ex){
           JOptionPane.showMessageDialog(null, "falha ao cadastrar Avaliação. Erro: " + ex.getMessage());
       }
       finally{
           Conexao.fecharConexao(con, stmt);
       }
    }
    public ArrayList<Avaliacao> read(){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Avaliacao> listaAvaliacao = new ArrayList();
        
        try {
            String query = "SELECT * FROM avaliacao";
            stmt = con.prepareStatement(query);
            
            rs = stmt.executeQuery();
            
            while(rs.next()){
                Avaliacao a = new Avaliacao();
                a.setIdAvaliacao(rs.getInt("idAvaliacao"));                            
                a.setAvaliacao(rs.getInt("avaliacao"));
                a.setDescricao(rs.getString("descricao"));   
                
                // Definir o atributo da associação (fk)
                JogoDAO daoJogo = new JogoDAO();
                Jogo j = daoJogo.read(rs.getInt("idJogo"));
                a.setJogo(j);
                
                ClienteDAO daoCliente = new ClienteDAO();
                Cliente cli = daoCliente.read(rs.getInt("idCliente"));
                a.setCliente(cli);
                
                listaAvaliacao.add(a);
            }
        }
        catch(SQLException ex){
                JOptionPane.showMessageDialog(null, "falha ao consultar Avaliação. Erro: " + ex.getMessage());
        }
        finally{
                Conexao.fecharConexao(con, stmt, rs);
        }
        
        return listaAvaliacao;
    }
    
    public Avaliacao read(int idAvaliacao){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            String query = "SELECT * FROM avaliacao WHERE idAvaliacao = ?";
            stmt = con.prepareStatement(query);
            
            stmt.setInt(1, idAvaliacao);
            
            rs = stmt.executeQuery();
            
            if(rs.next()){
                
                Avaliacao e = new Avaliacao();
        
                e.setIdAvaliacao(rs.getInt("idAvaliacao"));    
                e.setAvaliacao(rs.getInt("avaliacao"));
                e.setDescricao(rs.getString("descricao")); 
                
                // Definir o atributo da associação (fk)
                JogoDAO daoJogo = new JogoDAO();
                Jogo j = daoJogo.read(rs.getInt("idJogo"));
                e.setJogo(j);
                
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
    public void update(Avaliacao a){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try{
            String query = "UPDATE avaliacao "
                    + "SET avaliacao = ?, descricao = ?, idJogo = ?,  idCliente = ? "
                    + "WHERE idAvaliacao = ? ";
            
            stmt = con.prepareStatement(query);                  
            stmt.setInt(1, a.getAvaliacao());
            stmt.setString(2, a.getDescricao());  
            stmt.setInt(3, a.getJogo(). getIdJogo());
            stmt.setInt(4, a.getCliente(). getIdCliente());
            stmt.setInt(5, a.getIdAvaliacao());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Avaliação atualizado com sucesso!");
        }
        catch(SQLException ex){
            JOptionPane.showMessageDialog(null, "falha ao editar Avaliação. Erro: " + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt);
        }
    }
    
    public void destroy(Avaliacao a) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "DELETE FROM avaliacao WHERE idAvaliacao = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, a.getIdAvaliacao());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Avaliacao excluido com sucesso!");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "falha ao excluir Avaliacao. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}
