package examples;

import java.util.Random;

import org.jfugue.player.Player;

/*
 * Example 8: Music from an Algorithm
 *
 * The computer composes a melody by picking notes from a scale.
 * The pentatonic scale (C D E G A) has no notes that clash, so any order
 * sounds pleasant. Run it several times: you get a new tune every time.
 *
 * Part 1 picks every note at random.
 * Part 2 is a "random walk": each note moves one step up or down the scale
 * (or stays), which sounds more like a real melody.
 *
 * Ideas to try: a different scale, a longer song, a rule that the melody
 * must end on C, or a second voice that plays the same walk a few notes later.
 */
public class Ex08_RandomMelody {

    public static void main(String[] args) {
        String[] scale = {"C5", "D5", "E5", "G5", "A5", "C6", "D6", "E6"};
        String[] durations = {"q", "q", "q", "i", "h"};   // quarter notes are the most likely
        Random random = new Random();
        Player player = new Player();

        // ----- Part 1: completely random notes -----
        String randomTune = "";
        randomTune += "T110 I[Vibraphone] ";
        for (int i = 0; i < 16; i++) {
            String note = scale[random.nextInt(scale.length)];
            String duration = durations[random.nextInt(durations.length)];
            randomTune += note + duration + " ";
        }
        randomTune += "C5w";   // end on the home note
        System.out.println(randomTune);
        player.play(randomTune);

        // ----- Part 2: a random walk through the scale -----
        String walk = "";
        walk += "T110 I[Vibraphone] ";
        int index = 0;   // start on the first note of the scale
        for (int i = 0; i < 16; i++) {
            walk += scale[index] + "q ";
            int step = random.nextInt(3) - 1;   // -1, 0, or +1
            index += step;
            if (index < 0) {
                index = 1;
            }
            if (index >= scale.length) {
                index = scale.length - 2;
            }
        }
        walk += "C5w";
        System.out.println(walk);
        player.play(walk);
    }
}
