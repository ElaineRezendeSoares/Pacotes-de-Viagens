package model.bean;

import java.math.BigDecimal;
import java.util.Objects;


public class Pagamento {
    private int idPagamento;
    private String tipo;
    private BigDecimal juros;
    
    

    public int getIdPagamento() {
        return idPagamento;
    }

    public void setIdPagamento(int idPagamento) {
        this.idPagamento = idPagamento;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public BigDecimal getJuros() {
        return juros;
    }

    public void setJuros(BigDecimal juros) {
        this.juros = juros;
    }

    @Override
    public String toString() {
        return tipo == null ? "" : tipo;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Pagamento pagamento = (Pagamento) obj;
        return this.idPagamento == pagamento.idPagamento; 
    }

    @Override
    public int hashCode() {
        return Objects.hash(idPagamento); 
    }
    
}
