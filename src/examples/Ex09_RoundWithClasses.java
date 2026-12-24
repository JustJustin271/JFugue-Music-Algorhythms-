package examples;

import org.jfugue.pattern.Pattern;
import org.jfugue.player.Player;

/*
 * Example 9: Writing Your Own Class ("Frere Jacques" as a round)
 *
 * In a round, everyone plays the same tune, but each player starts
 * 2 measures after the one before. The Part class (Part.java) stores one
 * player's music, so this program makes three Part objects with different
 * voices, different instruments, and different numbers of rests at the start.
 */
public class Ex09_RoundWithClasses {

    // The tune: one String per measure
    public static final String[] TUNE = {
        "C D E C", "C D E C",
        "E F Gh", "E F Gh",
        "Gi Ai Gi Fi E C", "Gi Ai Gi Fi E C",
        "C G4 Ch", "C G4 Ch"
    };

    public static void main(String[] args) {
        String[] instruments = {"Piano", "Clarinet", "Cello"};
        Part[] parts = new Part[instruments.length];

        for (int i = 0; i < parts.length; i++) {
            parts[i] = new Part(i, instruments[i]);
            parts[i].addRests(2 * i);      // each part waits 2 more measures than the last
            parts[i].addMeasures(TUNE);    // play the tune twice
            parts[i].addMeasures(TUNE);
        }

        Pattern song = new Pattern("T120");
        for (Part part : parts) {
            System.out.println("This part has " + part.getMeasureCount() + " measures.");
            song.add(part.toPattern());
        }

        new Player().play(song);
    }
}
