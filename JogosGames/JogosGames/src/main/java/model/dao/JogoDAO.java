/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.JogoDAO to edit this template
 */
package model.dao;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.bean.Jogo;

/**
 *
 * @author Aluno
 */
public class JogoDAO {
    public void create(Jogo j){
       Connection con = Conexao.getConexao();
       PreparedStatement stmt = null;
       // 
       try{
           String query = "INSERT INTO jogo (titulo, genero, plataforma, descricao, preco, tipo) VALUES(?,?,?,?,?,?)";
           stmt = con.prepareStatement(query);
           stmt.setString(1, j.getTitulo());
           stmt.setString(2, j.getGenero());
           stmt.setString(3, j.getPlataforma());
           stmt.setString(4, j.getDescricao());
           stmt.setDouble(5, j.getPreco());
           stmt.setString(6, j.getTipo());
           
           stmt.executeUpdate();
           
           JOptionPane.showMessageDialog(null, "Jogo cadastrado com sucesso!");
       }
       catch(SQLException ex){
           JOptionPane.showMessageDialog(null, "falha ao cadastrar Jogo. Erro: " + ex.getMessage());
       }
       finally{
           Conexao.fecharConexao(con, stmt);
       }
    }
    
    public ArrayList<Jogo> read(){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Jogo> listaJogos = new ArrayList();
        
        try {
            String query = "SELECT * FROM Jogo";
            stmt = con.prepareStatement(query);
            
            rs = stmt.executeQuery();
            
            while(rs.next()){
                Jogo j = new Jogo();
                j.setIdJogo(rs.getInt("idJogo"));
                j.setTitulo(rs.getString("titulo"));
                j.setGenero(rs.getString("genero"));
                j.setPlataforma(rs.getString("plataforma"));
                j.setDescricao(rs.getString("descricao"));
                j.setPreco(rs.getDouble("preco"));
                j.setTipo(rs.getString("tipo"));
                listaJogos.add(j);
            }
        }   
        
        catch(SQLException ex){
                JOptionPane.showMessageDialog(null, "falha ao consultar Jogos. Erro: " + ex.getMessage());
        }
        finally{
                Conexao.fecharConexao(con, stmt, rs);
        }
        
        return listaJogos;
    }
    
    public Jogo read(int id){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            String query = "SELECT * FROM jogo WHERE idJogo = ?";
            stmt = con.prepareStatement(query);
            
            stmt.setInt(1, id);
            
            rs = stmt.executeQuery();
            
            if(rs.next()){
                Jogo j = new Jogo();
                j.setIdJogo(rs.getInt("idJogo"));
                j.setTitulo(rs.getString("titulo"));
                j.setGenero(rs.getString("genero"));
                j.setPlataforma(rs.getString("plataforma"));
                j.setDescricao(rs.getString("descricao"));
                j.setPreco(rs.getDouble("preco"));
                j.setTipo(rs.getString("tipo"));
                
               return j;
            }
        }   
        
        catch(SQLException ex){
                JOptionPane.showMessageDialog(null, "falha ao buscar Jogo. Erro: " + ex.getMessage());
        }
        finally{
                Conexao.fecharConexao(con, stmt, rs);
        }
        
        return null;
    }
    
    public void update(Jogo j){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try{
            String query = "UPDATE jogo "
                    + "SET titulo = ?, genero = ?, plataforma = ?, descricao = ?, preco = ?, tipo = ? "
                    + "WHERE idJogo = ?";
            
            stmt = con.prepareStatement(query);
            stmt.setString(1, j.getTitulo());
            stmt.setString(2, j.getGenero());
            stmt.setString(3, j.getPlataforma());
            stmt.setString(4, j.getDescricao());
            stmt.setDouble(5, j.getPreco());
            stmt.setString(6, j.getTipo());
            stmt.setInt(7, j.getIdJogo());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Jogo atualizado com sucesso!");
        }
        catch(SQLException ex){
            JOptionPane.showMessageDialog(null, "falha ao editar Jogo. Erro: " + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt);
        }
    }
    
    public void destroy(Jogo j){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try{
            String query = "DELETE FROM jogo WHERE idJogo = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, j.getIdJogo());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Jogo excluido com sucesso!");
        }
        catch(SQLException ex){
            JOptionPane.showMessageDialog(null, "falha ao excluir Jogo. Erro: " + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt);
        }
    }
}
