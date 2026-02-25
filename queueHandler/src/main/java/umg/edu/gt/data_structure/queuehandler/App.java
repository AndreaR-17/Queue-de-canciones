package umg.edu.gt.data_structure.queuehandler;

import umg.edu.gt.data_structure.queuehandler.model.Song;
import umg.edu.gt.data_structure.queuehandler.player.MusicPlayer;

public class App {

    public static void main(String[] args) throws InterruptedException {

        MusicPlayer player = new MusicPlayer();

        // Canciones normales (prioridad 2)
        player.addSong(new Song("Blinding Lights", "The Weeknd",    20, 2));
        player.addSong(new Song("Shape of You",    "Ed Sheeran",    15, 2));
        player.addSong(new Song("Levitating",      "Dua Lipa",      12, 2));
        player.addSong(new Song("Stay",            "The Kid LAROI",  8, 2));

        // Canciones alta prioridad (prioridad 1) - suenan primero
        player.addSong(new Song("As It Was",  "Harry Styles", 10, 1));
        player.addSong(new Song("Easy On Me", "Adele",        14, 1));

        // addNext - va al frente de todo
        player.addNext(new Song("Anti-Hero", "Taylor Swift", 7, 1));

        // Skip automatico en la 2da cancion
        Thread skipThread = new Thread(() -> {
            try {
                Thread.sleep(10_000);
                System.out.println("\n>>> SKIP solicitado <<<\n");
                player.skip();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        skipThread.setDaemon(true);
        skipThread.start();

        player.play();
    }
}