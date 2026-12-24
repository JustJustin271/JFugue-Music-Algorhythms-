import org.jfugue.pattern.Pattern;
import org.jfugue.player.Player;
import java.util.ArrayList;
import java.io.IOException;
import java.io.File;
import org.jfugue.midi.MidiFileManager;

/*
 * @author Justin Cheung
 * @version Tuesday, December 22th, 2026
 * Song title: Last Christmas
 * Artist: Wham!
 * Released: 1984
 * Key: D major
 * Tempo: 108 bpm, 4/4
 * Genre: Holiday Pop
 * Level 2 Program.
 * 
 * Overall Reflection:
 * I choose to do level 2, this song is simple in its chords.
 * The hardest part might've been trying to make ensure all of the notes are
 * on the correct octave and there are no major high spikes in the melody.
 * Given more time, I might adjust the notes and as well as make a second verse,
 * as well as making a fade-out from the chorus to the end. 
 * 
 * Describe your song and how your program builds it:
 * This is a very nostalgic and holiday Christmas pop which keeps coming back every year on that darn radio.
 * It has a bouncy rhythm and the ache of unrequited love.
 * Additionally, follows the repetitive hook over and over.
 * Notably, the chords stay the same throughout the whole song.
 * 
 * This program builds that song by creating an array for the melody and appending 
 * sections of the song to it. Then, a for-each loop is used in order to append them all to a pattern object
 * that could be played. The chords are done on repeat for the set number of times, depending on how many times
 * the chorus, instrumental, and verse was played.
 * 
 */
public class LastChristmas {
	
	public static void main(String[] args) throws IOException {
		//Song melody array made
		ArrayList<Pattern> song = new ArrayList<>();
		ArrayList<Pattern> compliment = new ArrayList<>();
		
		//Beginning part of the song
		String beginning = "R R R R | ";
		
		//Tempo and number of times the chord will play
		int tempo = 108;
		int numPart = 11; 
		
		//Instruments
		String instrument1 = "Celesta"; //"Synth_Brass_1"; //Rock_Organ 
		String instrument2 = "Synth_Brass_1";
		String instrument3 = "Electric_Bass_Finger";
		String soloInstrument = "Vibraphone";
		
		// ===== Chorus ===== 
		Pattern chorus = new Pattern("E6q. E6q D6q A5i | " +
	            "E6i E6i F#6i D6q. B5i B5i | " +
	            "E6i E6i F#6i D6q Ri B5i | " +
	            "C#6i D6i C#6i B5q. Rq | " +
	            "F#6q. E6q. Ri B5i | " +
	            "F#6i G6i F#6i E6q. Ri B5i | " +
	            "C#6i D6i C#6i C#6q D6q C#6i | " +
	            "C#6i A5q. Rh | "); //8
		
		// ===== Instrumental ===== 
		Pattern instrumental = new Pattern("A5h A6h | " + 
					"A5h A5i B5i C#6i D6i | " + 
					"E6q D6q B5h | " +
					"Rh A6i F#6i D6i B5i | " + 
					"G5h Rh | " + 
					"Rh A6i F#6i D6i B5i | " +
					"A5h Rh | " +
					"Rw | "); //8
		
		// ===== Verse1 ===== 
		Pattern verse1 = new Pattern("Rq E6i D6i Ri D6i | " + 
				"A6q. F#6q. E6s D6q Ri | " + 
				"Ri E6i E6i E6i E6i D6i Ri D6i | " + 
				"B6i B6q F#6q E6q D6q | " + 
				"Ri F#6 B5s D6i. E6i Rq | " + 
				"F#6i F#6i F#6i B5s D6i. E6i Rq | " + 
				"Ri D6q C#6i C#6i D6q C#6i | " +
				"D6i C#6i C#6i B5i. A5q Rs Rq | " +
				"Rh Rq Ri D6i | " +
				"C#6i D6i C#6i D6i C#6i D6q Ri | " + 
				"E6q D6i C#6i Ri D6i E6i C#6q | " +
				"D6i C#6i D6i C#6q D6i Rq |  " + 
				"F#6q D6i E6q E6i D6i F#6q | " +
				"E6i D6i E6i Ri D6i C#6i D6i | " +
				"D6q C#6i D6i Ri C#6i D6i C#6i | " + 
				"D6i C#6i D6i A5q. Rq | "); //16
		 
		//Appending the parts to the array
		song.add(chorus);
		song.add(chorus);
		song.add(instrumental);
		song.add(verse1);
		song.add(chorus);
		song.add(chorus);
		song.add(instrumental);
		song.add(verse1);
		song.add(chorus);
		
		compliment.add(chorus);
		compliment.add(chorus);
		compliment.add(new Pattern("I[" + soloInstrument + "]"));
		compliment.add(instrumental);
		compliment.add(new Pattern("I[" + instrument2 + "]"));
		compliment.add(verse1);
		compliment.add(chorus);
		compliment.add(chorus);
		compliment.add(new Pattern("I[" + soloInstrument + "]"));
		compliment.add(instrumental);
		compliment.add(new Pattern("I[" + instrument2 + "]"));
		compliment.add(verse1);
		compliment.add(chorus);
		
		// ===== Chord Pattern ===== 
		Pattern bass = new Pattern(
			    "D4Majh D4Majh | D4Majh D4Majh | B3Minh B3Minh | B3Minh B3Minh | " +
			    "E4Min7h E4Min7h | E4Min7h E4Min7h | A3Majh A3Majh | A3Majh A3Majh | ");
		
		// ===== Creates the melody layer ===== 
		Pattern melody = new Pattern();
		Pattern complimentMelody = new Pattern();
		
		// ===== Appends information to the layers ===== 
		melody.prepend(beginning).setVoice(0).setTempo(tempo).setInstrument(instrument1).add(":CON(7, 120) ");
		complimentMelody.prepend(beginning).setVoice(1).setTempo(tempo).setInstrument(instrument2).add(":CON(7, 90) ");
		bass.repeat(numPart).prepend(beginning).setVoice(2).setTempo(tempo).setInstrument(instrument3).add(":CON(7, 85) ");
		
		// ===== For-each loop to append to pattern ===== 
		for (Pattern section : song) {
		    melody.add(section).add(" ");
		}
		
		for (Pattern section : compliment) {
		    complimentMelody.add(section).add(" ");
		}

		// ===== Plays the song
        Player player = new Player();
        player.play(melody, complimentMelody, bass);
        
        Pattern lastChristmasComplete = new Pattern(melody, complimentMelody, bass);
        
        MidiFileManager.savePatternToMidi(lastChristmasComplete, new File("LastChristmas.mid"));
        System.out.println("Saved LastChristmas.mid");
	}
}