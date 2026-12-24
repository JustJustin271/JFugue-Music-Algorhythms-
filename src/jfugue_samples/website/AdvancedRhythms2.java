// From the JFugue 5.0.9 source release by David Koelle (jfugue.org), Apache License 2.0.
// Changed for this class: the package name is now jfugue_samples.website.
package jfugue_samples.website;

import org.jfugue.player.Player;
import org.jfugue.rhythm.Rhythm;

public class AdvancedRhythms2 {
    public static void main(String[] args) {
        Rhythm rhythm = new Rhythm().addLayer("O..oO...O..oOO..")
                .addLayer("..S...S...S...S.")
                .addLayer("````````````````")
                .addLayer("...............+")
                .addOneTimeAltLayer(3, 3, "...+...+...+...+")
                .addRangedAltLayer(2, 1, 2, "`...`.``...```.`")
                .addRecurringAltLayer(1, 1, 4, 2, ".sS..sS..sS..sS.")
                .setLength(8);
        new Player().play(rhythm.getPattern());
    }
}
