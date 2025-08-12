// Define que esta classe pertence ao pacote de serviços da aplicação.
package rodoviariaBD.service;

// Importações necessárias para a funcionalidade do banco de dados.
import rodoviariaBD.database.DatabaseConnector; // Nossa classe que lida com a conexão.
import java.sql.Connection;        // Representa a conexão (sessão) com o banco de dados.
import java.sql.PreparedStatement;  // Usado para pré-compilar e executar queries SQL de forma segura.
import java.sql.ResultSet;          // Representa o conjunto de resultados de uma consulta SQL.
import java.sql.SQLException;       // Trata erros que podem ocorrer durante a interação com o banco.


public class OperacoesBanco {

    
    public void consultarPassageiroPorCPF(String cpfDoPassageiro) {
        // Imprime uma mensagem no console indicando qual operação está sendo executada.
        System.out.println("\n--- [OPERAÇÃO] Buscando passageiro com CPF: " + cpfDoPassageiro + " ---");
        
        // Define o comando SQL a ser executado. O '?' é um placeholder para o parâmetro.
        final String COMANDO_SQL = "SELECT Nome_Completo, Data_Nascimento, Email FROM Passageiro WHERE CPF = ?;";

        // O 'try-with-resources' garante que a conexão e o PreparedStatement sejam fechados automaticamente,
        // mesmo que ocorra um erro. Isso previne vazamento de recursos.
        try (Connection conexao = DatabaseConnector.conectar();
             PreparedStatement comandoSqlPreparado = conexao.prepareStatement(COMANDO_SQL)) {

            // Substitui o primeiro '?' no comando SQL pelo valor da variável 'cpfDoPassageiro'.
            // Isso é crucial para prevenir ataques de SQL Injection.
            comandoSqlPreparado.setString(1, cpfDoPassageiro);//recebe o CPF do passageiro e o parâmetro 1 que indica a posição do placeholder '?' no comando SQL.

            // Executa a consulta SELECT e armazena os dados retornados em um objeto ResultSet.
            ResultSet resultados = comandoSqlPreparado.executeQuery();

            System.out.println("\n--- RESULTADO DA CONSULTA ---");
            // Verifica se o conjunto de resultados está vazio. !isBeforeFirst() é uma forma de checar se o cursor está antes da primeira linha, o que indica que não há resultados.
            if (!resultados.isBeforeFirst()) {
                System.out.println("Nenhum passageiro encontrado com o CPF informado.");
            } else {
                
                while (resultados.next()) {
                    // Extrai os dados de cada coluna da linha atual.
                    String nomeCompleto = resultados.getString("Nome_Completo");
                    String dataDeNascimento = resultados.getString("Data_Nascimento");
                    String emailDoPassageiro = resultados.getString("Email");
                    
                    // Imprime os dados de forma formatada no console.
                    System.out.printf("Nome: %s, Data de Nascimento: %s, Email: %s\n", nomeCompleto, dataDeNascimento, emailDoPassageiro);
                }
            }
            System.out.println("-----------------------------");

        // Captura qualquer exceção do tipo SQLException que possa ocorrer durante a operação.
        } catch (SQLException excecao) {
            // Imprime uma mensagem de erro detalhada no console de erro.
            System.err.println("[ERRO] Falha ao consultar passageiro: " + excecao.getMessage());
        }
    }

    
    public void listarOnibusPorEmpresa(int identificadorDaEmpresa) {
        System.out.println("\n--- [OPERAÇÃO] Listando ônibus da empresa com ID: " + identificadorDaEmpresa + " ---");
        final String COMANDO_SQL = "SELECT Placa, Capacidade, CPF_do_motorista FROM Onibus WHERE id_empresa = ?;";

        try (Connection conexao = DatabaseConnector.conectar();
             PreparedStatement comandoSqlPreparado = conexao.prepareStatement(COMANDO_SQL)) {

            comandoSqlPreparado.setInt(1, identificadorDaEmpresa);
            ResultSet resultados = comandoSqlPreparado.executeQuery();

            System.out.println("\n--- RESULTADO DA CONSULTA ---");
            if (!resultados.isBeforeFirst()) {
                System.out.println("Nenhum ônibus encontrado para esta empresa ou ID de empresa inválido.");
            } else {
                while (resultados.next()) {
                    String placaDoOnibus = resultados.getString("Placa");
                    int capacidadeDePassageiros = resultados.getInt("Capacidade");
                    String cpfDoMotoristaAlocado = resultados.getString("CPF_do_motorista");
                    System.out.printf("Placa: %s, Capacidade: %d passageiros, CPF Motorista: %s\n", placaDoOnibus, capacidadeDePassageiros, cpfDoMotoristaAlocado);
                }
            }
            System.out.println("-----------------------------");

        } catch (SQLException excecao) {
            System.err.println("[ERRO] Falha ao listar ônibus por empresa: " + excecao.getMessage());
        }
    }

    
    public void buscarLinhasPorOrigem(String cidadeDeOrigem) {
        System.out.println("\n--- [OPERAÇÃO] Buscando linhas com origem em: " + cidadeDeOrigem + " ---");
        // A cláusula LIKE com os símbolos '%' permite buscar por textos que contenham a palavra fornecida.
        final String COMANDO_SQL = "SELECT Num_Identific, Origem, Destino FROM Linha WHERE Origem LIKE ?;";

        try (Connection conexao = DatabaseConnector.conectar();
             PreparedStatement comandoSqlPreparado = conexao.prepareStatement(COMANDO_SQL)) {

            comandoSqlPreparado.setString(1, "%" + cidadeDeOrigem + "%");
            ResultSet resultados = comandoSqlPreparado.executeQuery();

            System.out.println("\n--- RESULTADO DA CONSULTA ---");
            if (!resultados.isBeforeFirst()) {
                System.out.println("Nenhuma linha encontrada com a origem especificada.");
            } else {
                while (resultados.next()) {
                    int identificadorDaLinha = resultados.getInt("Num_Identific");
                    String cidadeOrigemDaLinha = resultados.getString("Origem");
                    String cidadeDestinoDaLinha = resultados.getString("Destino");
                    System.out.printf("ID Linha: %d, Origem: %s, Destino: %s\n", identificadorDaLinha, cidadeOrigemDaLinha, cidadeDestinoDaLinha);
                }
            }
            System.out.println("-----------------------------");
        } catch (SQLException excecao) {
            System.err.println("[ERRO] Falha ao buscar linhas por origem: " + excecao.getMessage());
        }
    }

   
    public void listarMotoristasPorEmpresa(int identificadorDaEmpresa) {
        System.out.println("\n--- [OPERAÇÃO] Listando motoristas da empresa com ID: " + identificadorDaEmpresa + " ---");
        final String COMANDO_SQL = "SELECT CPF, Nome, Telefone FROM Motorista WHERE id_empresa = ?;";

        try (Connection conexao = DatabaseConnector.conectar();
             PreparedStatement comandoSqlPreparado = conexao.prepareStatement(COMANDO_SQL)) {

            comandoSqlPreparado.setInt(1, identificadorDaEmpresa);
            ResultSet resultados = comandoSqlPreparado.executeQuery();

            System.out.println("\n--- RESULTADO DA CONSULTA ---");
            if (!resultados.isBeforeFirst()) {
                System.out.println("Nenhum motorista encontrado para esta empresa ou ID de empresa inválido.");
            } else {
                while (resultados.next()) {
                    String cpfDoMotorista = resultados.getString("CPF");
                    String nomeDoMotorista = resultados.getString("Nome");
                    String telefoneDoMotorista = resultados.getString("Telefone");
                    System.out.printf("CPF: %s, Nome: %s, Telefone: %s\n", cpfDoMotorista, nomeDoMotorista, telefoneDoMotorista);
                }
            }
            System.out.println("-----------------------------");
        } catch (SQLException excecao) {
            System.err.println("[ERRO] Falha ao listar motoristas: " + excecao.getMessage());
        }
    }

    
    public void atualizarTelefoneMotorista(String cpfDoMotorista, String novoTelefone) {
        System.out.printf("\n--- [OPERAÇÃO] Atualizando telefone do motorista com CPF %s ---\n", cpfDoMotorista);
        final String COMANDO_SQL_UPDATE = "UPDATE Motorista SET Telefone = ? WHERE CPF = ?;";

        try (Connection conexao = DatabaseConnector.conectar();
             PreparedStatement comandoSqlPreparado = conexao.prepareStatement(COMANDO_SQL_UPDATE)) {
            
            // Define os parâmetros na ordem em que aparecem os '?' no comando SQL.
            comandoSqlPreparado.setString(1, novoTelefone); // Primeiro '?'
            comandoSqlPreparado.setString(2, cpfDoMotorista);  // Segundo '?'

            // executeUpdate() é usado para operações de INSERT, UPDATE ou DELETE.
            // Ele retorna o número de linhas que foram modificadas no banco.
            int numeroDeLinhasAfetadas = comandoSqlPreparado.executeUpdate();

            // Verifica se alguma linha foi realmente alterada.
            if (numeroDeLinhasAfetadas > 0) {
                System.out.println("[SUCESSO] O telefone do motorista foi atualizado.");
            } else {
                System.out.println("[AVISO] Nenhum motorista foi atualizado. Verifique se o CPF está correto.");
            }

        } catch (SQLException excecao) {
            System.err.println("[ERRO] Falha ao executar a operação de UPDATE: " + excecao.getMessage());
        }
    }

   
    public void deletarPassagem(int identificadorDaPassagem) {
        System.out.println("\n--- [OPERAÇÃO] Deletando passagem com ID: " + identificadorDaPassagem + " ---");
        final String COMANDO_SQL_DELETE = "DELETE FROM Passagem WHERE Num_Identific = ?;";

        try (Connection conexao = DatabaseConnector.conectar();
             PreparedStatement comandoSqlPreparado = conexao.prepareStatement(COMANDO_SQL_DELETE)) {

            comandoSqlPreparado.setInt(1, identificadorDaPassagem);

            // Assim como o UPDATE, executeUpdate() é usado para DELETE.
            int numeroDeLinhasAfetadas = comandoSqlPreparado.executeUpdate();

            if (numeroDeLinhasAfetadas > 0) {
                System.out.println("[SUCESSO] Passagem deletada do sistema (ex: cancelamento).");
            } else {
                System.out.println("[AVISO] Nenhuma passagem foi deletada. Verifique se o ID está correto.");
            }
        } catch (SQLException excecao) {
            System.err.println("[ERRO] Falha ao executar a operação de DELETE: " + excecao.getMessage());
        }
    }
}