//import java.io.File;
import java.io.IOException;

//import org.jfugue.midi.MidiFileManager;
import org.jfugue.pattern.Pattern;
import org.jfugue.player.Player;

/*
 * Name:
 * Song title:
 * Level (1, 2, or 3):
 *
 * Describe your song and how your program builds it:
 *
 */
public class MySong {

    public static void main(String[] args) throws IOException {
    	
    	
        // Build the music one piece at a time.
        String music = "";
        music += "T88 ";                // tempo in beats per minute
        music += "V0 I[Guitar] R | ";         // voice 0 plays a piano
        music +=("C#5s B#4ii C#5s D#5si. B4ss C#5i D#5s | ");   // TODO: replace this line with your song
        
        Pattern song = new Pattern(music);

        // Play the song. play() waits until the music is finished.
        Player player = new Player();
        player.play(song);
        //player.play("C#6ss B5i A#5sqs B5i A#5ss | " + "B5i D#6sq Rqst F#6ts | ");
        
        /*
        // Main 4-note ostinato in G minor (quarter, eighth, eighth, quarter)
        Pattern motif = new Pattern("V0 I[Tubular_Bells] T150 Bb5q A5i Bb5i G5q").repeat(16);
        
        // Descending bass line entering after 4 measures
        Pattern bass = new Pattern("V1 I[Cello] Rw. Rw. G3h. F3h. Eb3h. D3h.").repeat(2);

        Player player = new Player();
        player.play(motif, bass);
        
    	
    	Player player = new Player();
    	
    	player.play("V9 Rq [HAND_CLAP]q Rq [HAND_CLAP]q");
    	*/
    }
}
