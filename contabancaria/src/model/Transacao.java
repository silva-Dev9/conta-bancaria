package model;


import java.time.LocalDateTime;

public class Transacao {
    private double valor;
    private String tipo;
    private LocalDateTime dataHora;

    public Transacao(String tipo, Double valor) {
        this.tipo = tipo;
        this.valor = valor;
        this.dataHora = LocalDateTime.now();
    }

    @Override
    public String toString(){
        return tipo + " - R$ " + valor + " - " + dataHora;
    }
}