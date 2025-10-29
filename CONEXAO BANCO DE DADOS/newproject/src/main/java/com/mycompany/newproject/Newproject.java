package com.mycompany.newproject;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class Newproject {

    
    private static final String URL = "jdbc:mysql://localhost:3306/bd_Newproject";
    private static final String USER = "root";
    private static final String SENHA = "1234";

   
    public static Connection conectar() {
        try {
            Connection conexao = DriverManager.getConnection(URL, USER, SENHA);
            return conexao;
        } catch (SQLException e) {
            System.out.println("Erro ao conectar: " + e.getMessage());
            return null;
        }
    }


    public static void main(String[] args) {
        JFrame frame = new JFrame("Conexão com Banco de Dados");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 200);
        frame.setLayout(new FlowLayout());

        JButton botaoConectar = new JButton("Conectar ao Banco");
        JLabel mensagem = new JLabel("Status: Aguardando conexão...");

        botaoConectar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Connection conexao = conectar();
                if (conexao != null) {
                    mensagem.setText(" Conectado com sucesso!");
                    try {
                        conexao.close();
                    } catch (SQLException ex) {
                        ex.printStackTrace();
                    }
                } else {
                    mensagem.setText(" Falha na conexão!");
                }
            }
        });

        frame.add(botaoConectar);
        frame.add(mensagem);

        frame.setVisible(true);
    }
}
