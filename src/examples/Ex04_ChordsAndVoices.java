package examples;

import org.jfugue.pattern.Pattern;
import org.jfugue.player.Player;

/*
 * Example 4: Chords and Voices
 *
 * A voice (V0 to V15) is like one musician in a band. Each voice has its own
 * instrument and its own timeline, so different voices play at the same time.
 *
 *   V0 plays the melody on a flute
 *   V1 plays chords on a piano (Cmaj = C major chord, Fmaj = F major, ...)
 *   V2 plays a bass line
 *
 * Every voice should add up to the same number of beats. Here each one is
 * 4 measures of 4 beats.
 */
public class Ex04_ChordsAndVoices {

    public static void main(String[] args) {
        Pattern melody = new Pattern("V0 I[Flute]   C C G G     | A A Gh       | F F E E     | D D Ch");
        Pattern chords = new Pattern("V1 I[Piano]   Cmajw       | Fmajh Cmajh  | Fmajh Cmajh | Gmajh Cmajh");
        Pattern bass   = new Pattern("V2 I[Acoustic_Bass] C3h G3h | F3h C3h | F3h C3h | G3h C3h");

        Player player = new Player();
        player.play(melody, chords, bass);

        // Another way to play notes together: join them with +
        // (all three notes start at the same time, like a chord you build yourself).
        // Use a new Player for each separate piece of music. A Player that has
        // just played several voices can start the next piece late.
        Player player2 = new Player();
        player2.play("I[Piano] C5q+E5q+G5q  D5q+F5q+A5q  E5h+G5h+C6h");
    }
}
