package examples;

import org.jfugue.player.Player;

/*
 * Example 2: A First Melody ("Twinkle, Twinkle, Little Star")
 *
 * Shows how to set the tempo (T), choose an instrument (I), change note
 * lengths (h = half note), and mark measures with | (the bars are optional
 * and only there to make the music easier to read).
 *
 * The String is built one line at a time with +=, so each line of code
 * holds one line of the song.
 */
public class Ex02_FirstMelody {

    public static void main(String[] args) {
        String twinkle = "";
        twinkle += "T100 I[Piano] ";
        twinkle += "C C G G | A A Gh | F F E E | D D Ch | ";
        twinkle += "G G F F | E E Dh | G G F F | E E Dh | ";
        twinkle += "C C G G | A A Gh | F F E E | D D Ch";

        Player player = new Player();
        player.play(twinkle);

        // Rests, sharps, flats, and other octaves:
        //   R   is a rest (silence)
        //   F#  is F sharp, Bb is B flat
        //   C4  is one octave lower than normal, C6 is one octave higher
        //   q.  is a dotted quarter note, i is an eighth note
        String extras = "";
        extras += "T100 I[Piano] ";
        extras += "C4q E4q G4q Rq | F#5q. Gi Bbh | C6w";
        player.play(extras);
    }
}
