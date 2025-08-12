package rodoviariaBD.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DatabaseConnector {

    // --- CONFIGURAÇÕES DE CONEXÃO 
    private static final String URL_CONEXAO = "jdbc:mysql://localhost:3306/rodoviaria_db"; 
    private static final String USUARIO = "root"; 
    private static final String SENHA = "admin";   


    public static Connection conectar() throws SQLException { //função para conectar ao banco de dados e retornar a conexão com o banco ou lançar uma exceção
        return DriverManager.getConnection(URL_CONEXAO, USUARIO, SENHA);
    }
}