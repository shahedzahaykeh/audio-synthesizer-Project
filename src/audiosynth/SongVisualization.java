package audiosynth;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;

import audiosynth.audio.Waveform;
import audiosynth.model.Note;
import audiosynth.model.Song;
import edu.macalester.graphics.GraphicsGroup;
import edu.macalester.graphics.Rectangle;

/**
 * Visualizes a Song as a collection of multicolored rectangles.
 */
public class SongVisualization extends GraphicsGroup {
    public static final int MAX_PITCH = 120;

    private final double pixelsPerSecond, pixelsPerSemitone;
    private final Map<Waveform,Color> waveformColors = new HashMap<>();

    private final GraphicsGroup nodeGroup = new GraphicsGroup();
    private final Map<Note, Rectangle> nodeRectangles = new HashMap<>();

    /**
     * Creates an empty song visualization.
     *
     * @param pixelsPerSecond   Horizontal distance of one second
     * @param pixelsPerSemitone Number of pixels per pitch unit
     */
    public SongVisualization(double pixelsPerSecond, double pixelsPerSemitone) {
        this.pixelsPerSecond = pixelsPerSecond;
        this.pixelsPerSemitone = pixelsPerSemitone;
        add(nodeGroup);
    }

    /**
     * Shows the notes of the given song, removing any song already present.
     */
    public void showSong(Song song) {
        for(Note note: song.getNotes()) {
            double x = note.getStartTime() * pixelsPerSecond;
            double width = note.getDuration() * pixelsPerSecond;
            double y = (MAX_PITCH - note.getPitch()) * pixelsPerSemitone;
            double height = pixelsPerSemitone;

            Rectangle rect = new Rectangle(x, y, width, height);
            rect.setStrokeWidth(0.5);
            rect.setStrokeColor(getNoteColor(note));

            nodeRectangles.put(note, rect);
            nodeGroup.add(rect);
        }
    }

    private Color getNoteColor(Note note) {
        Waveform waveform = note.getWaveform();
        Color color = waveformColors.get(waveform);
        if (color == null) {
            color = Color.getHSBColor(waveformColors.size() * 0.382f % 1, 1, 0.6f);
            waveformColors.put(waveform, color);
        }
        return color;
    }

    /**
     * Moves the visualization to show that the given time is the current time.
     *
     * @param seconds Time from the beginning of the song
     * @param done    True if the song is done playing
     */
    public void setTime(double seconds, boolean done) {
        nodeGroup.setPosition(-seconds * pixelsPerSecond + 150, 0);

        for (Map.Entry<Note, Rectangle> entry : nodeRectangles.entrySet()) {
            Note note = entry.getKey();
            Rectangle rect = entry.getValue();

            if(seconds >= note.getStartTime() && seconds <= (note.getStartTime() + note.getDuration())) {
                rect.setFillColor(Color.WHITE);
            } else {
                rect.setFillColor(getNoteColor(note));
            }
        }

        if (getCanvas() != null) {
            getCanvas().draw();  // because we are staying on the main method here, no event loop
        }
    }
}