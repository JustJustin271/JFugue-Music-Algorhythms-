package examples;

import org.jfugue.player.Player;
import org.jfugue.rhythm.Rhythm;

/*
 * Example 7: Drum Beats
 *
 * Voice 9 (V9) is the percussion voice. Instead of a note letter, you name
 * a drum in square brackets, like [BASS_DRUM] or [CLOSED_HI_HAT].
 *
 * Layers (L0, L1, L2, ...) let several drums play at the same time inside
 * voice 9, the same way voices let several instruments play at once.
 */
public class Ex07_DrumBeat {

    public static void main(String[] args) {
        Player player = new Player();

        // ----- Part 1: build each drum layer with loops (4 measures) -----
        String kick = "";
        String snare = "";
        String hats = "";
        for (int measure = 0; measure < 4; measure++) {
            kick += "[BASS_DRUM]q Rq [BASS_DRUM]q Rq ";
            snare += "Rq [ACOUSTIC_SNARE]q Rq [ACOUSTIC_SNARE]q ";
            for (int eighth = 0; eighth < 8; eighth++) {
                hats += "[CLOSED_HI_HAT]i ";
            }
        }

        String beat = "";
        beat += "T100 V9 ";
        beat += "L0 " + kick;
        beat += "L1 " + snare;
        beat += "L2 " + hats;
        player.play(beat);

        // ----- Part 2: the Rhythm class -----
        // Each character is one eighth note. A dot is silence.
        //   O = bass drum   S = snare drum   ` = pedal hi-hat   + = crash cymbal
        //   o and s are a quick bass drum or snare on the second half of the beat,
        //   ^ is a longer pedal hi-hat, * is a longer crash, X and x are hand claps.
        Rhythm rhythm = new Rhythm()
                .addLayer("O...O...O.O.O...")
                .addLayer("..S...S...S...S.")
                .addLayer("````````````````")
                .addLayer("+...............");
        // A new Player for the second piece (a Player that just played several
        // layers or voices can start the next piece late).
        Player player2 = new Player();
        player2.play(rhythm.getPattern().repeat(2));
    }
}
