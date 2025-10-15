package br.com.fiap.main;

import br.com.fiap.entities.Colaborador;
import br.com.fiap.entities.Empresa;
import br.com.fiap.entities.Endereco;

import javax.swing.*;
import java.util.Locale;

public class TesteSistema {
    public static void main(String[] args) {
        Empresa ObjEmpresa = new Empresa(
                //String cnpj, String razaoSocial
                JOptionPane.showInputDialog("Qual CNPJ:"),
                JOptionPane.showInputDialog("Qual é a Razão Social:"));

        Colaborador objColaborador = new Colaborador(
                //String nome, int idade, String cargo, double valorHora, double quantidadeHora
                JOptionPane.showInputDialog("Digite seu Nome:"),
                Integer.parseInt(JOptionPane.showInputDialog("Qual sua Idade:")),
                JOptionPane.showInputDialog("Qual seu cargo:"),
                Double.parseDouble(JOptionPane.showInputDialog("Qual valor da hora:")),
                Double.parseDouble(JOptionPane.showInputDialog("Quantidade de hora")));

        Endereco objEnderecoColaborador = new Endereco(
                //String logradouro, int numero, String cep, String cidade, String bairro
                JOptionPane.showInputDialog("Qual Logradouro:"),
                Integer.parseInt(JOptionPane.showInputDialog("Qual o número:")),
                JOptionPane.showInputDialog("Qual seu CEP:"),
                JOptionPane.showInputDialog("Qual cidade:"),
                JOptionPane.showInputDialog("Qual Bairro:"));

        objColaborador.setEndereco(objEnderecoColaborador);
        System.out.println(objColaborador + "" + objEnderecoColaborador);

    }
}
