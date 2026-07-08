import java.io.*;
import java.util.*;

public class Ranking {
    private static final String ARQUIVO = "ranking.txt";

    public static void registrarVitoria(String nomeVencedor) {
        Map<String, Integer> ranking = carregarRanking();
        ranking.put(nomeVencedor, ranking.getOrDefault(nomeVencedor, 0) + 1);
        salvarRanking(ranking);
    }

    public static void exibirRanking() {
        System.out.println("\n=== RANKING DE VITÓRIAS ===");
        Map<String, Integer> ranking = carregarRanking();

        ranking.entrySet().stream()
                .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                .forEach(entry ->
                        System.out.println(entry.getKey() + " - " + entry.getValue() + " vitória(s)"));
    }

    private static Map<String, Integer> carregarRanking() {
        Map<String, Integer> ranking = new HashMap<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(ARQUIVO))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                String[] partes = linha.split(":");
                if (partes.length == 2) {
                    ranking.put(partes[0], Integer.parseInt(partes[1]));
                }
            }
        } catch (IOException ignored) {}
        return ranking;
    }

    private static void salvarRanking(Map<String, Integer> ranking) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARQUIVO))) {
            for (var entry : ranking.entrySet()) {
                writer.write(entry.getKey() + ":" + entry.getValue());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar ranking: " + e.getMessage());
        }
    }
}