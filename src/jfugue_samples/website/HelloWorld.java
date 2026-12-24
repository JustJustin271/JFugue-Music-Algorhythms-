// From the JFugue 5.0.9 source release by David Koelle (jfugue.org), Apache License 2.0.
// Changed for this class: the package name is now jfugue_samples.website.
package jfugue_samples.website;

import org.jfugue.player.Player;

public class HelloWorld {
  public static void main(String[] args) {
    Player player = new Player();
    player.play("C D E F G A B");
  }
}