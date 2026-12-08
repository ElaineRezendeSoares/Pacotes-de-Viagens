
package model.bean;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


public class Pacote {
    private int id;
    private int duracao;
    private String roteiro;
    private String titulo;
    private LocalDate dataSaida;
    private LocalDate dataChegada;
    private List<Destino> destinos = new ArrayList<>();
    
    

    public int getId() {
        return id;
    }

    public int getIdPacote() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setIdPacote(int id) {
        this.id = id;
    }

    public int getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    public String getRoteiro() {
        return roteiro;
    }

    public void setRoteiro(String roteiro) {
        this.roteiro = roteiro;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public LocalDate getDataSaida() {
        return dataSaida;
    }

    public void setDataSaida(LocalDate dataSaida) {
        this.dataSaida = dataSaida;
    }

    public LocalDate getDataChegada() {
        return dataChegada;
    }

    public void setDataChegada(LocalDate dataChegada) {
        this.dataChegada = dataChegada;
    }

    public List<Destino> getDestinos() {
        return destinos;
    }

    public void setDestinos(List<Destino> destinos) {
        this.destinos = destinos == null ? new ArrayList<>() : destinos;
    }

    @Override
    public String toString() {
        return titulo == null ? "" : titulo;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Pacote pacote = (Pacote) obj;
        return this.id == pacote.id; 
    }

    @Override
    public int hashCode() {
        return Objects.hash(id); 
    }
}
