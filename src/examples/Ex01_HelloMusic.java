package examples;

import org.jfugue.player.Player;

/*
 * Example 1: Hello, Music
 *
 * The smallest possible JFugue program. A Player object plays a String of
 * notes written in Staccato, JFugue's music notation.
 *
 * Every note is a quarter note in octave 5 unless you say otherwise.
 * C6 is the C one octave higher.
 */
public class Ex01_HelloMusic {

    public static void main(String[] args) {
        Player player = new Player();
        player.play("C D E F G A B C6");
    }
}
