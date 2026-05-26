import model.ContaBancaria;

public class Main {
    public static void main(String[] args){
        ContaBancaria minhaConta = new ContaBancaria("Thalles", "123", "0001-1");
        ContaBancaria contaDoAmigo = new ContaBancaria("Maria", "456", "0002-2");

        minhaConta.depositar(200);

        minhaConta.transferir(150, contaDoAmigo, "123");

        System.out.println("Meu saldo: " + minhaConta.getSaldo());
        System.out.println("Saldo do amigo: " + contaDoAmigo.getSaldo());

        minhaConta.imprimirExtrato();
        contaDoAmigo.imprimirExtrato();

        try {
            minhaConta.sacar(10, "124");
        } catch (RuntimeException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            minhaConta.sacar(10, "124");
        } catch (RuntimeException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            minhaConta.sacar(10, "124");
        } catch (RuntimeException e) {
            System.out.println("Erro: " + e.getMessage());
        }





    }
}