// From the JFugue 5.0.9 source release by David Koelle (jfugue.org), Apache License 2.0.
// Changed for this class: the package name is now jfugue_samples.website.
package jfugue_samples.website;

import java.io.File;
import java.io.IOException;

import org.jfugue.pattern.Pattern;
import org.jfugue.player.Player;

public class LoadJFugueFile {
    public static void main(String[] args) throws IOException {
        Pattern pattern = Pattern.load(new File("beethoven.jfugue"));
        Player player = new Player();
        player.play(pattern);
    }
}
