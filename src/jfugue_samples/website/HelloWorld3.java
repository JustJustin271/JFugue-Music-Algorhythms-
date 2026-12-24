// From the JFugue 5.0.9 source release by David Koelle (jfugue.org), Apache License 2.0.
// Changed for this class: the package name is now jfugue_samples.website.
package jfugue_samples.website;

import org.jfugue.player.Player;

public class HelloWorld3 {
  public static void main(String[] args) {
    Player player = new Player();
    player.play("T[Adagio] V0 I[Guitar] m450.8q m460.8q m541.9q m342.5q | m310.7q m320.7q m450.8q m342.5q");
  }
}
