package model;

import exception.SenhaInvalidaException;
import exception.SaldoInsuficienteException;
import exception.ValorInvalidoException;

import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDateTime;

public class ContaBancaria {
    private String titular;
    private double saldo;
    private String senhaDeAcesso;
    private List<Transacao> historico;
    private String numeroConta;
    private int tentativasErradas;
    private boolean contaBloqueada;
    private LocalDateTime horarioBloqueio;

    public ContaBancaria(String titular, String senhaInicial, String numeroConta) {
        this.titular = titular;
        this.senhaDeAcesso = senhaInicial;
        this.saldo = 0.0;
        this.historico = new ArrayList<>();
        this.numeroConta = numeroConta;
        this.tentativasErradas = 0;
        this.contaBloqueada = false;
    }



    private boolean validarSenha(String senha) {
        if (contaBloqueada){
            if (LocalDateTime.now().isAfter(horarioBloqueio.plusHours(1))){
                contaBloqueada = false;
                tentativasErradas = 0;
            }else {
                throw new RuntimeException("Conta bloqueada! Tente novamente em 1 hora.");
            }
        }


        if (!senha.equals(this.senhaDeAcesso)) {
            tentativasErradas++;
            if (tentativasErradas >= 3) {
                contaBloqueada = true;
                horarioBloqueio = LocalDateTime.now();
                throw new RuntimeException("Conta bloqueada apos 3 tentativas!");
            }
            throw new SenhaInvalidaException();
        }

        tentativasErradas = 0;
        return true;
    }

    public boolean sacar(double valor, String senhaDigitada) {
        if (!validarSenha(senhaDigitada)) {
            throw new SenhaInvalidaException();
        }
        if (this.saldo < valor) {
            throw new SaldoInsuficienteException();
        }

        this.saldo -= valor;
        System.out.println("Saque de R$" + valor + " realizado!");
        registrar(new Transacao("SAQUE", valor));
        return true;

    }

    public void depositar(double valor) {
        if (valor < 1.0) {
            throw new ValorInvalidoException("Deposito invalido, valor minimo de R$ 1,00");
        }
        this.saldo += valor;
        System.out.println("Depósito de R$" + valor + " realizado com sucesso!");
        registrar(new Transacao("DEPOSITO", valor));
    }

    public double getSaldo() {
        return this.saldo;
    }

    public void transferir(double valor, ContaBancaria contaDestino, String senha) {
        if (!validarSenha(senha)) {
            throw new SenhaInvalidaException();
        }
        if (this.saldo < valor) {
            throw new SaldoInsuficienteException();
        }

        this.saldo -= valor;
        contaDestino.depositar(valor);
        System.out.println("Transferência realizada com sucesso!");
        registrar(new Transacao("TRANSFERENCIA_ENVIADA", valor));
        contaDestino.registrar(new Transacao("TRANSFERENCIA_RECEBIDA", valor));
    }

    private void registrar(Transacao transacao) {
        this.historico.add(transacao);
    }

    public void imprimirExtrato() {
        System.out.println("EXTRATO - " + getTitular());
        System.out.println("Conta: " + getNumeroConta());
        for (Transacao t : historico){
            System.out.println(t);
    }
        System.out.println("Saldo atual: R$ " + getSaldo());
    }

    public String getNumeroConta(){
        return this.numeroConta;
    }

    public String getTitular(){
        return this.titular;
    }

}


