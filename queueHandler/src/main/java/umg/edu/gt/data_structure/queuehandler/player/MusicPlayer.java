package umg.edu.gt.data_structure.queuehandler.player;

import umg.edu.gt.data_structure.queue.manual.QueueLinked;
import umg.edu.gt.data_structure.queuehandler.model.Song;

public class MusicPlayer {

    private QueueLinked<Song> highQueue;
    private QueueLinked<Song> normalQueue;
    private QueueLinked<Song> history;

    private int totalSongsPlayed   = 0;
    private int totalSecondsPlayed = 0;
    private volatile boolean skipRequested = false;

    public MusicPlayer() {
        highQueue   = new QueueLinked<>();
        normalQueue = new QueueLinked<>();
        history     = new QueueLinked<>();
    }

    public void addSong(Song song) {
        if (song.getPriority() == 1) {
            highQueue.enqueue(song);
        } else {
            normalQueue.enqueue(song);
        }
        System.out.println("[LOG] QUEUE | Agregada: " + song);
    }

    public void addNext(Song song) {
        highQueue.enqueueFirst(song);
        System.out.println("[LOG] NEXT  | Insertada al frente: " + song);
    }

    public void skip() {
        skipRequested = true;
    }

    public void play() {
        System.out.println("[LOG] Starting playlist...");

        while (!highQueue.isEmpty() || !normalQueue.isEmpty()) {
            Song current = !highQueue.isEmpty() ? highQueue.dequeue() : normalQueue.dequeue();
            playSong(current);
        }

        System.out.println("[LOG] Playlist finished.");
        System.out.println("[LOG] STATS | Canciones reproducidas: " + totalSongsPlayed);
        System.out.println("[LOG] STATS | Tiempo total acumulado: " + totalSecondsPlayed + "s");
        printHistory();
    }

    private void playSong(Song song) {
        skipRequested = false;
        System.out.println("[LOG] Now playing: " + song.getTitle() + " - " + song.getArtist()
                + " (" + song.getDuration() + "s)");

        int elapsed = 0;
        while (elapsed < song.getDuration()) {
            if (skipRequested) {
                System.out.println("[LOG] SKIP  | " + song.getTitle() + " saltada en " + elapsed + "s");
                totalSecondsPlayed += elapsed;
                history.enqueue(song);
                totalSongsPlayed++;
                return;
            }
            elapsed++;
            String bar = buildBar(elapsed, song.getDuration());
            System.out.println("[LOG] Playing: " + song.getTitle() + " | " + bar
                    + " " + elapsed + "s / " + song.getDuration() + "s");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("[LOG] Finished: " + song.getTitle());
        totalSecondsPlayed += song.getDuration();
        history.enqueue(song);
        totalSongsPlayed++;
    }

    private void printHistory() {
        System.out.println("[LOG] --- Historial de reproduccion ---");
        QueueLinked<Song> aux = new QueueLinked<>();
        int i = 1;
        while (!history.isEmpty()) {
            Song s = history.dequeue();
            System.out.println("[LOG] " + i++ + ". " + s);
            aux.enqueue(s);
        }
        while (!aux.isEmpty()) history.enqueue(aux.dequeue());
    }

    private String buildBar(int elapsed, int total) {
        int len    = 20;
        int filled = (int) Math.round((double) elapsed / total * len);
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < len; i++) sb.append(i < filled ? "#" : "-");
        sb.append("]");
        return sb.toString();
    }
}