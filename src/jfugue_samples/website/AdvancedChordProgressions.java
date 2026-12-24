// From the JFugue 5.0.9 source release by David Koelle (jfugue.org), Apache License 2.0.
// Changed for this class: the package name is now jfugue_samples.website.
// Also changed: "$_" is now written "$!", which JFugue 5.0.8 and later require ("$_" crashes in 5.0.9).
package jfugue_samples.website;

import org.jfugue.player.Player;
import org.jfugue.theory.ChordProgression;

public class AdvancedChordProgressions {
  public static void main(String[] args) {
    ChordProgression cp = new ChordProgression("I IV V");

    Player player = new Player();
//    player.play(cp.eachChordAs("$0q $1q $2q Rq"));
    
//    player.play(cp.allChordsAs("$0q $0q $0q $0q $1q $1q $2q $0q"));

    player.play(cp.allChordsAs("$0 $0 $0 $0 $1 $1 $2 $0").eachChordAs("V0 $0s $1s $2s Rs V1 $!q"));

  }
}