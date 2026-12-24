package examples;

import org.jfugue.pattern.Pattern;
import org.jfugue.player.Player;

/*
 * Example 3: Patterns and Repeats
 *
 * A Pattern object holds a piece of music. You can build a song out of
 * smaller Patterns, add them together, and repeat them, instead of typing
 * the same notes over and over.
 */
public class Ex03_PatternsAndRepeats {

    public static void main(String[] args) {
        // Two short phrases from "Twinkle, Twinkle, Little Star"
        Pattern lineA = new Pattern("C C G G | A A Gh | F F E E | D D Ch |");
        Pattern lineB = new Pattern("G G F F | E E Dh |");

        // Build the whole song from the phrases: A B B A
        Pattern song = new Pattern("T100 I[Xylophone]");
        song.add(lineA);
        song.add(lineB);
        song.add(lineB);
        song.add(lineA);

        // Printing a Pattern shows the full Staccato music string.
        System.out.println(song);

        Player player = new Player();
        player.play(song);

        // add(String, int) adds the same music several times in a row.
        Pattern riff = new Pattern("T140 I[Electric_Bass_Finger]");
        riff.add("C3i C3i Eb3i G3i Bb3i G3i Eb3i C3i", 4);
        player.play(riff);

        // repeat(int) repeats everything already in the Pattern.
        Pattern scale = new Pattern("I[Marimba] C D E F G A B C6");
        scale.repeat(2);
        player.play(scale);
    }
}
