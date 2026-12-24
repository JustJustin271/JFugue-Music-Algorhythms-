import java.io.File;
import java.io.IOException;
import org.jfugue.midi.MidiFileManager;
import java.util.ArrayList;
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
public class LoverGirl {

    public static void main(String[] args) throws IOException {
   
    ArrayList<Pattern> leadMelody = new ArrayList<>();
   
    String instrument1 = "Viola";
    int tempo = 88;
    Pattern beginning1 = new Pattern("Rw | Rh Rq Rs");
    
    //Pattern clapMotif = new Pattern("[HAND_CLAP]s [HAND_CLAP]i [HAND_CLAP]s [HAND_CLAP]i [HAND_CLAP]s [HAND_CLAP]s "
    //		+ " Rs [HAND_CLAP]s [HAND_CLAP]i [HAND_CLAP]i [HAND_CLAP]i | ");
   
    Pattern verse1 = new Pattern(""
		    + "C#5i D5si. | "
		    + "C#5ss B4i A#4sqs B4i A#4ss | "
		    + "B4i D#5sh Rs B4i D#5si. | "
		    + "C#5ss B4i A#4sqs B4i A#4ss | "
		    + "B4i D#5sh Ris F#5ss | "
		    + "E5i E5ss D#5i B#4si C#5s D5ss F#5i E5ss | "
		    + "D#5i D#5ss C#5i G4si B4s C#5ss B4i D#5sq | "
		    + "D5q C#5q G4q F#4h Ri F#5i E5i D#5i | ");
    
    Pattern chorus = new Pattern(""
		    + "C#5i. D#5si C#5is D#5i. F#5i D#5i | "
		    + "C#5i. D#5si C#5is D#5i. F#5i D#5i | "
		    + "A#4i. B4si A#4is B4i. D#5i C#5i | "
		    + "B#4i B4s C#5ss D#5i D#5ss G#4i. F#5i D#5i | "
		    + "C#5i. D#5si C#5is D#5i. F#5i D#5i | "
		    + "C#5i. D#5si C#5is D#5i. F#5i D#5i | "
		    + "A#4i. B4si A#4is B4i A#4ss B4i D#5ss | "
		    + "C#5s B#4ii C#5s D#5si. B4ss C#5i D#5s | ");
    
    Pattern chorusEnding1 = new Pattern("D#5i C#5s C#5s Rs B4i B4ss G4i G#4ss B4i B4sw | "
		    + "Rh Rq Ri Rs D#5ss | ");
    
    Pattern chorusEnding2 = new Pattern("D#5i C#5s C#5s Rs B4i B4ss G4i G#4ss B4i F#5sq | ");
    
    Pattern chorusEnding3 = new Pattern("D#5i C#5s C#5s Rs B4i B4ss G4i G#4ss B4i B4sw | "
		    + "Rw | " 
		    + "Rw | ");
    
    Pattern verse2 = new Pattern (""
			+ "C#5i C#5ss B4i A#4ss B4i A#4ss B4i D#5ss | "
			+ "F#4i D#5sq Rs C#5i B4ss C#5i D#ss | "
			+ "C#5i C#5ss B4i A#4ss B4i A#4ss B4i D#5ss | "
			+ "F#4i D#5sh Ri Rs F#5ss | "
			+ "E5i E5ss D#5i B#4si C#5s D#5ss F#5i E5ss | "
			+ "D#5i D#5ss C#5i G4si B4s C#5si B#4i | "
			+ "D#5q D5q C#5q D#5q"
			+ "D#5s F#4q. Ri F#5i E5i D#5i | "
			+ ""
			+ "");
    
    Pattern bridge = new Pattern(""
    		+ "A#4s B4i. F#5q A#4i B4i | "
    		+ "G5q E#5q D#5q C#5q | "
    		+ "F#5q A#4s B4i. F#5q A#4i B4i | "
    		+ "G5q E5q D#5q C#5q | "
    		+ "G5q E5q D#5q C#5q | "
    		+ "G5q E5q D#5q C#5q | "
    		+ "G5q E5q D#5q C#5q | "
    		+ "G5q E5q D#5q C#5q | "
    		+ "");
   
    leadMelody.add(beginning1);
    leadMelody.add(verse1);
    leadMelody.add(chorus);
    leadMelody.add(chorusEnding1);
    leadMelody.add(verse2);
    leadMelody.add(chorus);
    leadMelody.add(chorusEnding2);
    leadMelody.add(bridge);
    leadMelody.add(chorus);
    leadMelody.add(chorusEnding3);
 
    
   
   
    Pattern melody = new Pattern();
   
    melody.setVoice(0).setTempo(tempo).setInstrument(instrument1).add(":CON(7, 120) ");
    
	for (Pattern section : leadMelody) {
	
		melody.add(section).add(" ");
	
	}

        // Play the song. play() waits until the music is finished.
        Player player = new Player();
        player.play(melody);
        
        Pattern loverGirlComplete = new Pattern(melody);
        
        MidiFileManager.savePatternToMidi(loverGirlComplete, new File("LoverGirl.mid"));
        System.out.println("Saved LoverGirl.mid");
    }
}