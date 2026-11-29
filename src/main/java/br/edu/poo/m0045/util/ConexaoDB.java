package br.edu.poo.m0045.util;

import io.github.cdimascio.dotenv.Dotenv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoDB {

    private static final Dotenv dotenv = Dotenv.configure()
            .ignoreIfMissing()
            .load();

    public static Connection getConexao() throws SQLException {
        String host = dotenv.get("DB_HOST", "localhost");
        String porta = dotenv.get("DB_PORT", "3306");
        String banco = dotenv.get("DB_NAME");
        String usuario = dotenv.get("DB_USER");
        String senha = dotenv.get("DB_PASSWORD");

        if (banco == null || usuario == null || senha == null) {
            throw new IllegalStateException(
                    "Configuração do banco incompleta. Crie o arquivo .env a partir do .env.example.");
        }

        String url = "jdbc:mysql://" + host + ":" + porta + "/" + banco
                + "?useSSL=false&allowPublicKeyRetrieval=true";

        return DriverManager.getConnection(url, usuario, senha);
    }
}