package br.com.rpires;

public class Programa {
    public static void main(String[] args) {
        PessoaFisica pf = new PessoaFisica("João Silva", "Rua A, 123", "123.456.789-00");
        PessoaJuridica pj = new PessoaJuridica("Empresa XYZ", "Av. B, 456", "12.345.678/0001-99");

        System.out.println("=== Pessoa Física ===");
        pf.exibirInfo();

        System.out.println("\n=== Pessoa Jurídica ===");
        pj.exibirInfo();
    }
}

