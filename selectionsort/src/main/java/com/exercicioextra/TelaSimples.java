package com.exercicioextra;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.event.ActionEvent;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;


    // (Sim eu usei chat pra fazer essa beldade de tela, mas ele é burro) 
    // eu queria fazer um campinho que você insere os números e ele ordena depois... 
    // mas na hora que eu pensei nisso eu tinha menos de 10 minutos pra pegar onibus
    // Por favor, veja o terminal para o passo a passo da ordenação.

public class TelaSimples {
    public static void main(String[] args) {
        JFrame janela = new JFrame("Ordenação com Selection Sort");
        janela.setSize(400, 300);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel painel = new JPanel();
        painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));
        painel.setBackground(Color.WHITE);

        JLabel titulo = new JLabel("Algoritmo de Ordenação Simples");
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setForeground(Color.DARK_GRAY);
        titulo.setBorder(BorderFactory.createEmptyBorder(50, 0, 10, 0));

        // Eu desisti de tentar alinhar esses treco

        JButton bt_SelectionSort = new JButton("Selection Sort");
        bt_SelectionSort.setBackground(new Color(173, 216, 230));
        bt_SelectionSort.setForeground(Color.BLACK);
        bt_SelectionSort.setFocusPainted(false);
        bt_SelectionSort.setFont(new Font("Arial", Font.BOLD, 14));
        bt_SelectionSort.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel resultadoLabel = new JLabel("Clique no botão... você não irá se arrepender hehe");
        resultadoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        resultadoLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        resultadoLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));

        bt_SelectionSort.addActionListener((ActionEvent e) -> {
            String resultado = SelectionSort.Ordenar_por_SelectionSort();
            resultadoLabel.setText(resultado);
        });

        painel.add(titulo);
        painel.add(bt_SelectionSort);
        painel.add(resultadoLabel);

        janela.add(painel);
        janela.setVisible(true);
    }
}
