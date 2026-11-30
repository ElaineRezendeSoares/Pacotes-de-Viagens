/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.bean;
import java.util.Date;

/**
 *
 * @author Aluno
 */
public class Reserva {
    private int id_reserva;
    private Date data_reserva;
    private Date data_limite_pagamento;
    private double valor_reserva;
    private Cliente cliente;//associação com a classe cliente
    private Pacote pacote;
    private Pagamento pagamento;
    
    //getters and setters

    public int getId_reserva() {
        return id_reserva;
    }

    public void setId_reserva(int id_reserva) {
        this.id_reserva = id_reserva;
    }

    public Date getData_reserva() {
        return data_reserva;
    }

    public void setData_reserva(Date data_reserva) {
        this.data_reserva = data_reserva;
    }

    public Date getData_limite_pagamento() {
        return data_limite_pagamento;
    }

    public void setData_limite_pagamento(Date data_limite_pagamento) {
        this.data_limite_pagamento = data_limite_pagamento;
    }

    public double getValor_reserva() {
        return valor_reserva;
    }

    public void setValor_reserva(double valor_reserva) {
        this.valor_reserva = valor_reserva;
    }

    
    
    //getter and setter dos atributos da associação
    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Pacote getPacote() {
        return pacote;
    }

    public void setPacote(Pacote pacote) {
        this.pacote = pacote;
    }

    public Pagamento getPagamento() {
        return pagamento;
    }

    public void setPagamento(Pagamento pagamento) {
        this.pagamento = pagamento;
    }
    
    
    
}
