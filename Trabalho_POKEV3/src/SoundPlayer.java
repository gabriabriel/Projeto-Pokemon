import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class SoundPlayer {

    public static void tocarSom(String caminhoDoArquivo) {
        try {
            File arquivoDeSom = new File(caminhoDoArquivo);
            if (arquivoDeSom.exists()) {
                AudioInputStream audioStream = AudioSystem.getAudioInputStream(arquivoDeSom);
                Clip clip = AudioSystem.getClip();
                clip.open(audioStream);
                clip.start();
            } else {
                System.out.println("Aviso: Arquivo de som não encontrado em '" + caminhoDoArquivo + "'");
            }
        } catch (UnsupportedAudioFileException e) {
            System.err.println("Erro: O formato do arquivo de som não é suportado.");
            e.printStackTrace();
        } catch (IOException e) {
            System.err.println("Erro de I/O ao tentar tocar o som.");
            e.printStackTrace();
        } catch (LineUnavailableException e) {
            System.err.println("Erro: A linha de áudio não está disponível.");
            e.printStackTrace();
        }
    }
}