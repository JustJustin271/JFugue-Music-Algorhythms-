package examples;

import java.util.ArrayList;

import org.jfugue.player.Player;

/*
 * Example 6: A Song Stored as Data (Level 3 ideas)
 *
 * Part 1 stores a melody as an ArrayList of measures and builds the music
 * string with a for-each loop.
 *
 * Part 2 stores notes as MIDI note numbers in an int array. Middle C is 60,
 * and each number up or down is one half step (one piano key). Because the
 * notes are numbers, a method can transpose them (shift them to a new key).
 * In Staccato, a number by itself is a note: 60 is middle C, so "60q" is
 * a middle C quarter note.
 */
public class Ex06_SongFromArrays {

    public static void main(String[] args) {
        Player player = new Player();

        // ----- Part 1: an ArrayList of measures ("Mary Had a Little Lamb") -----
        ArrayList<String> measures = new ArrayList<String>();
        measures.add("E D C D");
        measures.add("E E Eh");
        measures.add("D D Dh");
        measures.add("E G Gh");
        measures.add("E D C D");
        measures.add("E E E E");
        measures.add("D D E D");
        measures.add("Cw");

        String mary = "";
        mary += "T120 I[Piano] ";
        for (String measure : measures) {
            mary += measure + " | ";
        }
        System.out.println("The song has " + measures.size() + " measures.");
        player.play(mary);

        // ----- Part 2: int arrays and transposing (a 12-bar blues) -----
        int[] riff = {48, 52, 55, 57, 58, 57, 55, 52};   // C E G A Bb A G E

        // How many half steps to shift the riff in each of the 12 bars
        int[] bars = {0, 0, 0, 0, 5, 5, 0, 0, 7, 5, 0, 7};

        String blues = "";
        blues += "T130 I[Acoustic_Bass] ";
        for (int shift : bars) {
            int[] bar = transpose(riff, shift);
            blues += toStaccato(bar, "i");
            blues += "| ";
        }
        System.out.println(blues);
        player.play(blues);
    }

    /** Returns a new array with every note moved up (or down, if negative) by halfSteps. */
    public static int[] transpose(int[] notes, int halfSteps) {
        int[] result = new int[notes.length];
        for (int i = 0; i < notes.length; i++) {
            result[i] = notes[i] + halfSteps;
        }
        return result;
    }

    /** Turns MIDI note numbers into a Staccato string, all with the same duration. */
    public static String toStaccato(int[] notes, String duration) {
        String music = "";
        for (int note : notes) {
            music += note + duration + " ";
        }
        return music;
    }
}
