/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.bean;

import java.sql.Date;




/**
 *
 * @author Aluno
 */
public class Compra {
    private int idCompra;
    private Date data_Compra;
    private double valor;
    private Cliente cliente; // Associação com a classe Cliente

     // Métodos getters e setters
    
    // ID DA COMPRA
    public int getIdCompra() {
        return idCompra;
    }

    public void setIdCompra(int idCompra) {
        this.idCompra = idCompra;
    }
    
    // DATA DA COMPRA

    public Date getData_Compra() {
        return data_Compra;
    }

    public void setData_Compra(Date data_Compra) {
        this.data_Compra = data_Compra;
    }


    // VALOR
    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }
    
    // Get e set do atributo da associação

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
}