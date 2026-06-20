package util;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class GerenciadorLog {
    private static final String CAMINHO_LOG = "log_execucao.txt";

    // Método estático para gravar mensagens no arquivo de texto
    public static void registrar(String mensagem) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(CAMINHO_LOG, true))) {
            String dataHora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
            writer.write("[" + dataHora + "] " + mensagem);
            writer.newLine();
        } catch (IOException e) {
            System.err.println("Erro ao gravar o arquivo de log: " + e.getMessage());
        }
    }
}