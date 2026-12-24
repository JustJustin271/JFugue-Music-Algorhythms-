// From the JFugue 5.0.9 source release by David Koelle (jfugue.org), Apache License 2.0.
// Changed for this class: the package name is now jfugue_samples.website.
package jfugue_samples.website;

import org.jfugue.player.Player;
import org.jfugue.rhythm.Rhythm;

public class IntroToRhythms {
    public static void main(String[] args) {
        Rhythm rhythm = new Rhythm()
        .addLayer("O..oO...O..oOO..")
        .addLayer("..S...S...S...S.")
        .addLayer("````````````````")
        .addLayer("...............+");
        Player player = new Player();
        player.play(rhythm.getPattern().repeat(2));
    }
}
