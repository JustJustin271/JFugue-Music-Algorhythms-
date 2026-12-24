package examples;

import java.io.File;
import java.io.IOException;

import org.jfugue.midi.MidiFileManager;
import org.jfugue.pattern.Pattern;
import org.jfugue.player.Player;

/*
 * Example 5: A Complete Song ("Ode to Joy" by Beethoven)
 *
 * This is a full Level 2 program:
 *   - methods build each section, so a repeated section is written once
 *   - a boolean parameter changes the ending of a phrase
 *   - a loop builds the drum part one measure at a time
 *   - three voices play together: melody, chords, and drums
 *   - the song is saved as a MIDI file
 *
 * Song form: A A' B A' (16 measures, 4 beats each)
 */
public class Ex05_OdeToJoy {

    public static void main(String[] args) throws IOException {
        // ----- Melody: voice 0 -----
        String melody = "";
        melody += "V0 I[Flute] ";
        melody += phraseA(false);
        melody += phraseA(true);
        melody += phraseB();
        melody += phraseA(true);

        // ----- Chords: voice 1 -----
        String chords = "";
        chords += "V1 I[Piano] ";
        chords += chordsA(false);
        chords += chordsA(true);
        chords += chordsB();
        chords += chordsA(true);

        // ----- Drums: voice 9 is always the percussion voice -----
        String drums = "";
        drums += "V9 ";
        for (int measure = 1; measure <= 16; measure++) {
            if (measure == 16) {
                drums += "[CRASH_CYMBAL_1]w ";   // big finish on the last measure
            } else {
                drums += drumMeasure();
            }
        }

        // Put the three voices together into one Pattern
        Pattern song = new Pattern();
        song.add("T110");   // tempo: 110 beats per minute
        song.add(melody);
        song.add(chords);
        song.add(drums);

        Player player = new Player();
        player.play(song);

        MidiFileManager.savePatternToMidi(song, new File("OdeToJoy.mid"));
        System.out.println("Saved OdeToJoy.mid");
    }

    /** The main 4-measure phrase. It ends on D the first time and on C the last time. */
    public static String phraseA(boolean lastTime) {
        String music = "";
        music += "E E F G | G F E D | C C D E | ";
        if (lastTime) {
            music += "Dq. Ci Ch | ";
        } else {
            music += "Eq. Di Dh | ";
        }
        return music;
    }

    /** The middle phrase. G4h is the G below middle C, held for a half note. */
    public static String phraseB() {
        String music = "";
        music += "D D E C | D Ei Fi E C | D Ei Fi E D | C D G4h | ";
        return music;
    }

    /** Chords that go with phraseA: one chord per measure (w = whole note). */
    public static String chordsA(boolean lastTime) {
        String music = "";
        music += "Cmajw | Gmajw | Cmajw | ";
        if (lastTime) {
            music += "Gmajh Cmajh | ";
        } else {
            music += "Gmajw | ";
        }
        return music;
    }

    /** Chords that go with phraseB. */
    public static String chordsB() {
        String music = "";
        music += "Gmajw | Cmajw | Gmajw | Gmajw | ";
        return music;
    }

    /** One measure of a simple beat: bass drum on beats 1 and 3, snare on 2 and 4. */
    public static String drumMeasure() {
        String music = "";
        music += "[BASS_DRUM]q [ACOUSTIC_SNARE]q [BASS_DRUM]q [ACOUSTIC_SNARE]q ";
        return music;
    }
}
