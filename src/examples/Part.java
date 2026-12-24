package examples;

import java.util.ArrayList;

import org.jfugue.pattern.Pattern;

/*
 * A Part is one musician's line in a song: a voice number, an instrument,
 * and a list of measures. Ex09_RoundWithClasses uses this class.
 *
 * You can copy this class into your own project and add methods to it,
 * for example repeat(int times) or transpose(int halfSteps).
 */
public class Part {

    private int voice;
    private String instrument;
    private ArrayList<String> measures;

    /** Creates an empty part for the given voice (0 to 15, but not 9) and instrument name. */
    public Part(int voice, String instrument) {
        this.voice = voice;
        this.instrument = instrument;
        measures = new ArrayList<String>();
    }

    /** Adds one measure of music. */
    public void addMeasure(String music) {
        measures.add(music);
    }

    /** Adds every measure in the array, in order. */
    public void addMeasures(String[] music) {
        for (String measure : music) {
            measures.add(measure);
        }
    }

    /** Adds whole-measure rests, so this part waits before it comes in. */
    public void addRests(int count) {
        for (int i = 0; i < count; i++) {
            measures.add("Rw");
        }
    }

    /** Returns how many measures this part has. */
    public int getMeasureCount() {
        return measures.size();
    }

    /** Builds a Pattern with this part's voice, instrument, and all of its measures. */
    public Pattern toPattern() {
        String music = "";
        music += "V" + voice + " I[" + instrument + "] ";
        for (String measure : measures) {
            music += measure + " | ";
        }
        return new Pattern(music);
    }
}
