import java.io.File;
import java.io.IOException;
import org.jfugue.midi.MidiFileManager;
import org.jfugue.pattern.Pattern;
import org.jfugue.player.Player;
/**
 * @author Chandana Santhosh Aradhya
 * Song: A Lady by Tally Hall
 * Level: 2
 */
public class ALady {

	public static void main(String[] args) throws IOException {
        
		// Creation of the three overlapping voices, including loudness and instrument
        Pattern melody = new Pattern("V0 :CON(7,100) I[Piano] Rw |");
        Pattern rhythm = new Pattern("V1 :CON(7,50) I[Guitar] Rw |");
        Pattern chords = new Pattern("V2 :CON(7,40) I[Flute] Rw |");
        
        // First half of the melody, no lyrics
        melody.add(" Bi Di F#i B6i G#h | Bi Di F#i B6i G#s F#s G#q. ", 2);
        melody.add(" D6q C#6i Bi G#q Bq | F#q Aq G#q Eq ");
        melody.add(" Dq Ei F#i Ei Di Ci A4i | A#4i F#4i A#4i C#i F#i Ei A#i D6s C#6s ");
        melody.add(" Bq F#i* Bi* D6i* Ai G#s F#s Eq | Di Ei F#i Di Ei F#i G#i Ai ");
        melody.add(" Bq C#6i D6i C#6i D6s C#6s Bi Ai | Bs As Bq. Rh ");
        // Second half of the melody, lyrics play now
        melody.add(" D6q C#6i Bi G#i Ri Bq | F#q Aq G#q Eq ");
        melody.add(" Dq B4i Di Eq Di Ei | F#q F#q F#q Rq ");
        melody.add(" D6q C#6i Bi G#q Bq | F#i Ri Aq G#i Ri Eq ");
        melody.add(" Dq C#i Di C#q B4i A4i | B4h Rh");
        
        // First half of the rhythm, no lyrics
        rhythm.add(mainPattern(true), 5);
        rhythm.add(mainPattern(false));
        rhythm.add(" D3i A3i D4i+Gb4i A3i C3i C4i D4i+F4i C4i ");
        rhythm.add(" Gb3i Db4i Gb4i Bb4s B4s Bb4i Gb4i Db4i Gb4i ");
        rhythm.add(mainPattern(true) + mainPattern(false));
        rhythm.add(" G2i D3i G3i A3s Cb4s A2i E3i D4i Cb4i ");
        rhythm.add(" B2h+Gb3h+B3h+Db4h B3ia100+Db4ia100 Ri Rq ");
        // Second half of the rhythm, lyrics play now
        rhythm.add(mainPattern(true) + mainPattern(false));
        rhythm.add(" D3i A3i D4i+Gb4i A3i C3i C4i D4i+F4i C4i ");
        rhythm.add(" Gb2i Db3i Gb3i Bb3i Dbi Bb3i Gb3i Bb3i ");
        rhythm.add(mainPattern(true) + mainPattern(false));
        rhythm.add(" G2i D3i G3i+D4i B3i A2i E4i E4i Db4i | B2wa80+Gb3wa80+B3wa80+Eb4wa80+Gb4wa80 ");
        
        // First half of the chords, no lyrics
        chords.add(" Rw ", 4);
        chords.add(mainChord(), 2);
        chords.add(" F#6h+A6h+D7h E6h+G#6h+C#7h ");
        chords.add(" F#6h+A#6h+C#7h Rh ");
        chords.add(mainChord(), 2);
        chords.add(" G6h+B6h+D7h D6h+A6h | F#6h+A#6h+C#7h Rh ");
        // Second half of the chords + harmony, lyrics play now
        chords.add(" Dq F#q Eq G#q | Rw ");
        chords.add(" Rh Cq G4q| A#4q A#4i C#i F#i Ei Di C#i ");
        chords.add(" Dq B4q C#q Eq | Dq F#q Ei Ri G#q ");
        chords.add(" Gq Rq Ri B4i A4i Ei | D#w ");
        
        // Combines the three voices into one
        Pattern song = new Pattern();
        song.add("T83"); // Tempo: 83bpm
        song.add(melody);
        song.add(chords);
        song.add(rhythm);
        
        // Plays the full song
        Player player = new Player();
        player.play(song);
        
        // Saves the song as a .mid file
        MidiFileManager.savePatternToMidi(song, new File("ALady.mid"));
        System.out.println("Saved ALady.mid");
	}
	
	/**
	 * Writes out one of two main measures of the rhythm
	 * 
	 * @param lastNote determines which note to play at the end
	 * true if the last note is D3i, false if it's B3i
	 * @return String the music for the most repeated rhythm
	 */
	public static String mainPattern(boolean lastNote) {
		String music = "";
		music += " B2i B3i D4i+Gb4i D3i E3i B3i D4i+Ab3i ";
		if (lastNote) {
			music += "D3i ";
		} else {
			music += "B3i ";
		}
		return music;
	}
	
	/**
	 * Writes out the main measure of the chords
	 * 
	 * @return String the music for the most repeated chord
	 */
	public static String mainChord() {
		String music = "";
		music += " F#6h+B6h+D7h E6q+G#6q+C#7q Rq ";
		return music;
	}

}
