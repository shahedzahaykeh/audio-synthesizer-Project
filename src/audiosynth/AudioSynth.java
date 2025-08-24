package audiosynth;

import java.awt.Color;

import audiosynth.audio.SineWave;
import audiosynth.audio.SquareWave;
import audiosynth.audio.TriangularWave;
import audiosynth.model.Note;
import audiosynth.model.Song;
import audiosynth.model.SongReader;
import edu.macalester.graphics.CanvasWindow;

/**
 * Generates and visualizes music.
 */
public class AudioSynth {
    public static void main(String[] args) {
    String fileName = "kondo.csv";  // Also try "bach.csv"
    String fileName2 = "bach.csv";
    Song song = new SongReader().readSong(fileName2);

    SongVisualization visualization = new SongVisualization(80, 6);
    visualization.showSong(song);

    CanvasWindow window = new CanvasWindow(
        fileName,
        (int) visualization.getBounds().getMaxX(),
        (int) visualization.getBounds().getMaxY());
    window.add(visualization);
    window.setBackground(Color.BLACK);

    song.renderAudio().play(visualization::setTime);
    }
}
