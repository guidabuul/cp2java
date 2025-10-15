package br.com.fiap.entities;

public class Colaborador {
        private String nome;
        private int idade;
        private String cargo;
        private double valorHora;
        private double quantidadeHora;
        private Endereco Endereco;

        public Colaborador() {
        }

        public Colaborador(String nome, int idade, String cargo, double valorHora, double quantidadeHora) {
            this.nome = nome;
            this.idade = idade;
            this.cargo = cargo;
            this.valorHora = valorHora;
            this.quantidadeHora = quantidadeHora;
        }

        public String getNome() {
            return nome;
        }

        public void setNome(String nome) {
            this.nome = nome;
        }

        public int getIdade() {
            return idade;
        }

        public void setIdade(int idade) {
            this.idade = idade;
        }

        public String getCargo() {
            return cargo;
        }

        public void setCargo(String cargo) {
            this.cargo = cargo;
        }

        public double getValorHora() {
            return valorHora;
        }

        public void setValorHora(double valorHora) {
            this.valorHora = valorHora;
        }

        public double getQuantidadeHora() {
            return quantidadeHora;
        }

        public void setQuantidadeHora(double quantidadeHora) {
            this.quantidadeHora = quantidadeHora;
        }

        public Endereco getEndereco() {
            return Endereco;
        }

        public void setEndereco(Endereco endereco) {
            Endereco = endereco;
        }

        @Override
        public String toString() {
            return "Colaborador{" +
                    "nome='" + nome + '\'' +
                    ", idade=" + idade +
                    ", cargo='" + cargo + '\'' +
                    ", valorHora=" + valorHora +
                    ", quantidadeHora=" + quantidadeHora +
                    ", Endereco=" + Endereco +
                    '}';
        }
    }
