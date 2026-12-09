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
import model.bean.Compra;
import java.sql.Date;
import model.bean.Cliente;

/**
 *
 * @author Aluno
 */
public class CompraDAO {
       public void create(Compra c){
       Connection con = Conexao.getConexao();
       PreparedStatement stmt = null;
       // 
       try{
           String query = "INSERT INTO compra (data_Compra, valor, idCliente) VALUES(?,?,?)";
           stmt = con.prepareStatement(query);
           stmt.setDate(1, c.getData_Compra());
           stmt.setDouble(2, c.getValor());
           stmt.setInt(3, c.getCliente().getIdCliente()); // Associação com a classe Cliente
           
           stmt.executeUpdate();
           
           JOptionPane.showMessageDialog(null, "Compra cadastrado com sucesso!");
       }
       catch(SQLException ex){
           JOptionPane.showMessageDialog(null, "falha ao cadastrar Compra. Erro: " + ex.getMessage());
       }
       finally{
           Conexao.fecharConexao(con, stmt);
       }
    }
    
    public ArrayList<Compra> read(){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Compra> listaCompra = new ArrayList();
        
        try {
            String query = "SELECT * FROM Compra";
            stmt = con.prepareStatement(query);
            
            rs = stmt.executeQuery();
            
            while(rs.next()){
                Compra c = new Compra();
                c.setIdCompra(rs.getInt("idCompra"));
                c.setData_Compra(rs.getDate("data_Compra"));
                c.setValor(rs.getDouble("valor"));
                
                // Definir o atributo da associação (fk)
                ClienteDAO daoCliente = new ClienteDAO();
                Cliente cli = daoCliente.read(rs.getInt("idCliente"));
                c.setCliente(cli);
                
                listaCompra.add(c);
            }
        }   
        
        catch(SQLException ex){
                JOptionPane.showMessageDialog(null, "falha ao consultar Compra. Erro: " + ex.getMessage());
        }
        finally{
                Conexao.fecharConexao(con, stmt, rs);
        }
        
        return listaCompra;
    }
    
    public Compra read(int idCompra){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            String query = "SELECT * FROM compra WHERE idCompra = ?";
            stmt = con.prepareStatement(query);
            
            stmt.setInt(1, idCompra);
            
            rs = stmt.executeQuery();
            
            if(rs.next()){
                
                Compra c = new Compra();
                c.setIdCompra(rs.getInt("idCompra"));
                c.setData_Compra(rs.getDate("data_compra"));
                c.setValor(rs.getDouble("valor"));
                
                // Definir o atributo da associação (fk)
                ClienteDAO daoCliente = new ClienteDAO();
                Cliente cli = daoCliente.read(rs.getInt("idCliente"));
                c.setCliente(cli);
                
                return c;
            }
        }   
        
        catch(SQLException ex){
                JOptionPane.showMessageDialog(null, "falha ao buscar Compra. Erro: " + ex.getMessage());
        }
        finally{
                Conexao.fecharConexao(con, stmt, rs);
        }
        
        return null;
    }
    
    public void update(Compra c){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try{
            String query = "UPDATE Compra "
                    + "SET data_Compra = ?, valor = ?, idCliente = ? "
                    + "WHERE idCompra = ? ";
            
            stmt = con.prepareStatement(query);
            stmt.setDate(1, c.getData_Compra());
            stmt.setDouble(2, c.getValor());
            stmt.setInt(3, c.getCliente(). getIdCliente());
            stmt.setInt(4, c.getIdCompra());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Compra atualizado com sucesso!");
        }
        catch(SQLException ex){
            JOptionPane.showMessageDialog(null, "falha ao editar Compra. Erro: " + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt);
        }
    }
    
    public void destroy(Compra c){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try{
            String query = "DELETE FROM compra WHERE idCompra = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, c.getIdCompra());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Compra excluido com sucesso!");
        }
        catch(SQLException ex){
            JOptionPane.showMessageDialog(null, "falha ao excluir Compra. Erro: " + ex.getMessage());
        }
        finally{
            Conexao.fecharConexao(con, stmt);
        }
    }
}
