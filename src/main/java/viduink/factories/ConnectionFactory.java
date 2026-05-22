package viduink.factories;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionFactory {
    //Método para retornar uma conexão com o banco de dados

    public Connection getConnection(){
        try {

            //Definindo as variáveis para conexão com o banco de dados
            var host = "jdbc:mysql://localhost:3307/bd_produtos" //Endereço do servidor e o nome do banco de dados
                    + "?useSSL=false" //Não usar conexão SSL (Criptografia de rede)
                    + "&serverTimezone=America/Sao_Paulo" //Fuso horário de São Paulo
                    + "&allowPublicKeyRetrieval=true"; //Autenticação padrão (usuário e senha)
            var user = "vidu";
            var pass = "vidu";

            //Abrir conexão com o banco de dados
            var connection = DriverManager.getConnection(host, user, pass);

            //Retornando a conexão com o banco de dados
            return connection;

        } catch (Exception e) {
            System.out.println("\nFalha ao abrir coneão com o MySQL");
            return null; //Vazio
        }

    }
}
