package com.matheus.sistemaFuncionarios;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class TesteConexao {
    private static final String URL = "jdbc:postgresql://localhost:5432/empresa_db";

    private  static final String USUARIO = "postgres";
    //mudar antes de dar o commit
    private  static final String SENHA = "minha_senha";

    public static void main(String[] args) {

        try {
            Connection conexao =
                    DriverManager.getConnection(URL, USUARIO, SENHA);

            System.out.println("Conexão realizada com sucesso!");

            conexao.close();

        } catch (SQLException e) {
            System.out.println("Erro ao conectar: " + e.getMessage());
        }

    }
}