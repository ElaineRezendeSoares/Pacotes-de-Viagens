



package model.bean;
import java.math.BigDecimal;
import java.time.LocalDate;





public class Reserva {
    private int id_reserva;
    private LocalDate data_reserva;
    private LocalDate data_limite_pagamento;
    private BigDecimal valor_reserva;
    private Cliente cliente;
    private Pacote pacote;
    private Pagamento pagamento;
    
    

    public int getId_reserva() {
        return id_reserva;
    }

    public int getIdReserva() {
        return id_reserva;
    }

    public void setId_reserva(int id_reserva) {
        this.id_reserva = id_reserva;
    }

    public void setIdReserva(int id_reserva) {
        this.id_reserva = id_reserva;
    }

    public LocalDate getDataReserva() {
        return data_reserva;
    }

    public void setDataReserva(LocalDate data_reserva) {
        this.data_reserva = data_reserva;
    }

    public LocalDate getData_reserva() {
        return data_reserva;
    }

    public void setData_reserva(LocalDate data_reserva) {
        this.data_reserva = data_reserva;
    }

    public LocalDate getDataLimitePagamento() {
        return data_limite_pagamento;
    }

    public void setDataLimitePagamento(LocalDate data_limite_pagamento) {
        this.data_limite_pagamento = data_limite_pagamento;
    }

    public LocalDate getData_limite_pagamento() {
        return data_limite_pagamento;
    }

    public void setData_limite_pagamento(LocalDate data_limite_pagamento) {
        this.data_limite_pagamento = data_limite_pagamento;
    }

    public BigDecimal getValorReserva() {
        return valor_reserva;
    }

    public void setValorReserva(BigDecimal valor_reserva) {
        this.valor_reserva = valor_reserva;
    }

    public double getValor_reserva() {
        return valor_reserva != null ? valor_reserva.doubleValue() : 0;
    }

    public void setValor_reserva(double valor_reserva) {
        this.valor_reserva = BigDecimal.valueOf(valor_reserva);
    }

    
    
    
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
