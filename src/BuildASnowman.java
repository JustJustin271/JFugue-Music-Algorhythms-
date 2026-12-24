

//import java.util.ArrayList;

import org.jfugue.pattern.Pattern;
import org.jfugue.player.Player;


public class BuildASnowman {
	public static void main(String[] args) {
		 //Pattern song = new Pattern();
		 Player player = new Player();
	     Pattern intro = new Pattern("V0 T138 I[Piano] F5i Bb5i G5i Bb5i Eb5i Ab5i Bb5i F5i Bb5i Eb5i G5i Bb5i Eb5i Ab5i Bb5i F5i Bb5i Eb5i G5i Bb5i Eb5i Ab5i Bb5i Ri");
		 Pattern Chords = new Pattern("V1 T138 [Piano] Eb4+Bb4+Eb5+F5q. Eb4+Bb4+Eb5+G5q. Eb4+Bb4+Eb5+AB5q Eb4+Bb4+Eb5+F5q. Eb4+Bb4+Eb5+G5q. Eb4+Bb4+Eb5+AB5q Eb4+Bb4+Eb5+F5q. Eb4+Bb4+Eb5+G5q. Eb4+Bb4+Eb5+AB5q Ri");
		 Pattern verse = new Pattern("V0 T164 [Piano] R Eb5i Eb5i Eb5i Bb5i Eb5i G5i F5 G5h. R. Eb5i Eb5i Bb5i Eb5i G5i F5h R R R Ri Eb5i Eb5i Bb5i Eb5i G5i Ab5i G5i Eb Ri Ab5i G5i Eb Ri Eb5i Eb5i Bb4i Eb5i G5i");
		 Pattern Chords2 = new Pattern("V1 T164 [Piano] Bb3+Ab4+D5+G5w Eb4+Bb4+F5+G5ww D4+C4+F5+Bb5ww C3+Ab4+Eb5+G5 C3+C4+Eb5+G5");
		 player.play(intro,Chords);
		 player.play(verse, Chords2);

	}
}
