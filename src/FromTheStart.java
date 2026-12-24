import org.jfugue.pattern.Pattern;
import org.jfugue.player.Player;
import java.util.ArrayList;
import java.io.File;
import java.io.IOException;
import org.jfugue.midi.MidiFileManager;

// ========== LYRICS ARE AT THE BOTTOM ==========

/*
 * @author Justin Cheung
 * Song title: From the Start
 * Artist name: Laufey
 * Year Released: 2023
 * Key: Db Major (Only C and F are not flat)
 * Tempo: 82 BPM, 4/4
 * Genre: Pop, Jazz
 * @version Tuesday, December 22th, 2026
 * Level 3 Program. 
 * 
 * Overall Reflection:
 * I choose the 3rd and most difficult level because I really, really like this song,
 * and that Rowel had suggested it to me. The beat that the song implements is very nice,
 * and the overall lyrical meaning of the song is pretty good. The hardest part of making
 * this program would probably be the manual typing of the notes and the length of the notes.
 * I would also say finding sheet music for the last 3 lines of the song for the outro,
 * as well as being able to interpret it. As well as the syncing of the notes together to 
 * ensure all of the notes are typed correctly for the righ t length. Personally, I don't
 * think I would want to do more with this specific song, however, given more time. I would
 * like to make another song by the same artist or introduce and experiment with another instrument
 * in the mix.
 * 
 *
 * Describe your song and how your program builds it:
 * 
 * This song combined Brazilian style, Bossa Nova and as
 * well as jazz pop. Characterized by smooth, breezy, and flowing lines to invoke nostalgia.
 * Song explores the feelings of conflict, frustration, and longing whilst secretly being in love.
 * 
 * This programs builds that using custom chords associated with Brazilian Bossa Nova.
 * Creates variables for instruments, arrays for the layers of instruments, volume,
 * Creates all of the parts through patterns and swaps instrument and adjust volume for the solo
 * Chords were appended only for the bass beat.
 * 
 * This program will run all of the instrumental layers together of the song.
 * 
 *
 */
public class FromTheStart {
	
	
	/**
	 * Appends chords to a pattern cleanly to create each measure
	 * 
	 * @param Pattern target, is being appended each chord
	 * @param Pattern chords, whether it be multiple or one to be appended to
	 */
	public static void addMeasure(Pattern target, Pattern... chords) {
		for(Pattern chord : chords) {
			target.add(chord);
		}
	}

    public static void main(String[] args) throws IOException {
    	
    	// ===== 3 Layers of instruments
		ArrayList<Pattern> leadMelody = new ArrayList<>();
		ArrayList<Pattern> complimentMelody = new ArrayList<>();
		ArrayList<Pattern> bassBeat = new ArrayList<>();
		
		// ===== Set tempo, instruments, volume, and short patterns
		int tempo = 82;
		String leadInstrument = "Flute";
		String complimentInstrument = "Viola"; // Potential Replacement(s): Clarinet
		String soloInstrument = "Alto_Sax";
		String soloInstrumentBackUp = "Vibraphone";
		String bassInstrument = "Electric_Jazz_Guitar"; // Potential Replacement(s): Acoustic_Bass
		
		int leadVolume = 120; //100
		int complimentVolume = 90; //75
		int soloBackUpVolume = 102; //85
		int bassVolume = 90; //70
		
		String lengthingEffect1 = "hi"; //Just thinking of 'you____'
		String lengthingEffect2 = "wi"; //I know I've loved you from the 'start____'
		
		Pattern wholeRest = new Pattern("R R R R | "); //Helps with lag :)
		Pattern twoNotes = new Pattern("A4i Bb4i | ");
		Pattern silentBass = new Pattern("Ri Ri | ");
		
		Pattern singleNote = new Pattern("F5i |");
		Pattern singleRest = new Pattern("Rq | ");
		
		
		// ===== Verse 1 (Don't you notice how I get quiet when there's...)
		Pattern verse1 = new Pattern("F5qs Bb4i F5q. Ri F5i | "
				+ "Eb5i Db5i C5i Eb5i Db5i C5i Bb4i Rs | "
				+ "F5qs Bb4i F5q. Ri F5i | "
				+ "Eb5i Db5i C5i Eb5i Db5i Bb4i Bb4i Rs | "
				+ "Bb4i. Bb5i. Ab5q. F5i Gb5i | "
				+ "Ab5i. Eb5i. D5q. Ris F5i | "
				+ "Eb5i Db5i C5i Eb5i Db5i Bb4i Bb4i C5i | "
				+ "C5i C5i Db5i Eb5i. Ri A4i Bb4i | " //Halfway point
				+ "F5qs Bb4i F5q. Ri F5i | "
				+ "Eb5i Db5i C5i Eb5i Db5i C5i Bb4i Rs| "
				+ "F5qs Bb4i F5q. Ri F5i | "
				+ "Eb5i Db5i C5i Eb5i Db5i C5i Bb4is | "
				+ "Bb4i. Bb5i. Ab5q Ri F5i Gb5i | "
				+ "Ab5i. Eb5i. D5q. Ri F5i | "
				+ "Eb5i Db5i C5i Eb5i Db5i C5i Bb4i C5i | "
				+ "C5i C5i Db5i Eb5i. Ri F5i");

		// ===== Verse 2 (What's a girl to do? Lying in my bed, staring into the blue...)
		Pattern verse2 = new Pattern("F5qs Bb4i F5q. Ri F5i | "
				+ "Eb5i Db5i C5i Eb5i Db5i C5i Bb4i Rs | "
				+ "F5qs Bb4i F5q. Ri F5i | "
				+ "Eb5i Db5i C5i Eb5i Db5i Bb4i Bb4i Rs | "
				+ "Bb4i. Bb5i. Ab5q. F5i Gb5i | "
				+ "Ab5i. Eb5i. D5q. Ris F5i | "
				+ "Eb5i Db5i C5i Eb5i Db5i Bb4i Bb4i C5i | "
				+ "C5i C5i Db5i Eb5i. Ri | " );
		
		// ===== Chorus (That when I talk to you, oh Cupid walks right through and shoots an arrow through my heart)
		Pattern chorus = new Pattern("Eb5i. F5i. Eb5i. F5i. Bb4i F5i | "
				+ "Eb5i. F5i. Eb5i. F5i. Bb4i F5i | "
				+ "Eb5i. F5i. Eb5i. F5i. Ab5i F5i | "
				+ "Eb5h. Ri Db5i | "
				+ "Eb5i. F5i. Eb5i. F5i. Bb4i F5i | "
				+ "Eb5i. F5i. Ab5i. Gb5i. F5i F5i | "
				+ "Eb5i. F5i. Eb5i. F5i. Ab4i Bb4i | "
				+ "Db5hi Rq Ri | ");

		// ===== Instrument Solo
		Pattern solo = new Pattern("Rh. Rs F5s Eb5s Db5s | "
				+ "C5hi Rs A4i Bb4s C5s Db5s | "
				+ "Bb4qs F5i Eb5qs Ab5is F5his | "
				+ "Ri Gb5i Ab5i | "
				+ "Bb5q Gb5s F5i Eb5q Ri Eb5i C6q | "
				+ "Bb5s Ab5s Gb5s F5s Eb5s D5s F5s Ab5s Bb5s B5q Bb5s Ab5s | "
				+ "Gb5qs Bb4i C5qs Db5i. Eb5hs | "
				+ "Rh | ");	
		
		// ===== Outro (Confess I loved you, Just thinking of you___, I know I've loved you from the start___)
		Pattern outro = new Pattern("Eb5i. F5is Eb5is F5is Ri F5i | "
				+ "Ab5i. Bb5is Cb6is Bb5" + lengthingEffect1 + " | " //Beat Measure off for the fermata :) 
				+ "Rt Rt Rt F5i | "
				+ "Eb5q F5q Eb5i F5i. Ab4i Bb4i | "
				+ "Db5" + lengthingEffect2 + "| "); 

		
		// ===== Custom Chords for the Brazilian beat  =====
		
		Pattern Imaj9add13hi = new Pattern("Db3hi+C4hi+Eb4hi+F4hi+Bb4hi");

		Pattern I7w = new Pattern("Db3w+C4w+F4w+Ab4w");
		Pattern I9w = new Pattern("Db3w+C4w+Eb4w+F4w");

		Pattern ii7h = new Pattern("Eb3h+Bb3h+Db4h+Gb4h");

		Pattern ii9h = new Pattern("Eb3h+Gb3h+Db4h+F4h");
		Pattern ii9qis = new Pattern("Eb3qis+Gb3qis+Db4qis+F4qis");
		Pattern ii9w = new Pattern("Eb3w+Gb3w+Db4w+F4w");

		Pattern ii11qis = new Pattern("Eb3qis+Db4qis+F4qis+Ab4qis");
		Pattern ii11h = new Pattern("Eb3h+Db4h+F4h+Ab4h");
		Pattern ii11w = new Pattern("Eb3w+Db4w+F4w+Ab4w");
		Pattern iiHalfDim7h = new Pattern("Eb3h+A3h+Db4h+Gb4h");

		Pattern iii7h = new Pattern("F2h+C4h+Eb4h+Ab4h");

		Pattern V7b13h = new Pattern("Bb2h+Ab3h+D4h+Gb4h");
		Pattern V7b13Rolled = new Pattern("Bb2t Ab3t D4t "
			    + "Bb2" + lengthingEffect1 + "+Ab3" + lengthingEffect1 
			    + "+D4" + lengthingEffect1 + "+Gb4" + lengthingEffect1);
		
		Pattern V7b13b9h = new Pattern("Bb2h+B2h+D4h+Gb4h+Ab4h");

		Pattern V13h = new Pattern("Ab2h+Gb3h+C4h+F4h");
		Pattern V13hs = new Pattern("Ab2hs+Gb3hs+C4hs+F4hs");
		Pattern V13hi = new Pattern("Ab2hi+Gb3hi+C4hi+F4hi");

		Pattern Viih = new Pattern("Bb2h+Bb3h+D4h+F4h");
		
		Pattern DbFinalChord = new Pattern("Ab3" + lengthingEffect2 + "+Db4" + lengthingEffect2 
				+ "+F4" + lengthingEffect2 + "+Ab4" + lengthingEffect2);

		Pattern silentI = new Pattern("Ri");
		Pattern silentQ = new Pattern("Rq");
		
		// =========================================
		
		Pattern verseChords = new Pattern();
		//Measures 1 - 4
		addMeasure(verseChords, ii9qis, V13hs);
		addMeasure(verseChords, I7w);
		addMeasure(verseChords, ii9h, V13h);
		addMeasure(verseChords, I7w);
		
		//Measures 5 - 8
		addMeasure(verseChords, ii7h, V13h);
		addMeasure(verseChords, iii7h, Viih);
		addMeasure(verseChords, ii11w);
		addMeasure(verseChords, V13hi, silentI, silentQ);
		
		//Measures 9 - 12
		addMeasure(verseChords, ii11qis, V13hs);
		addMeasure(verseChords, I9w);
		addMeasure(verseChords, ii11h, V13h);
		addMeasure(verseChords, I9w);
		
		//Measures 13- 16
		addMeasure(verseChords, ii9h, V13h);
		addMeasure(verseChords, iii7h, V7b13h);
		addMeasure(verseChords, ii9w);
		addMeasure(verseChords, V13hi, silentI, silentQ);
		
		
		Pattern chorusChords = new Pattern();
		//Measures 1 - 4
		for(int i = 1; i <= 2; i++) { 
			addMeasure(chorusChords, ii11h, V13h);
			addMeasure(chorusChords, I9w);
		}
		
		//Measure 5 - 8
		addMeasure(chorusChords, ii11h, V13h);
		addMeasure(chorusChords, iii7h, V7b13b9h);
		addMeasure(chorusChords, ii11h, V13h);
		addMeasure(chorusChords, Imaj9add13hi, silentI, silentQ);

		
		Pattern soloChords = new Pattern();
		
		//Measures 1 - 4
		addMeasure(soloChords, ii9qis, V13hs);
		addMeasure(soloChords, I7w);
		addMeasure(soloChords, ii9h, V13h);
		addMeasure(soloChords, I9w);
		
		//Measures 5 - 8
		addMeasure(soloChords, ii9h, V13h);
		addMeasure(soloChords, iii7h, V7b13h);
		addMeasure(soloChords, ii9w);
		addMeasure(soloChords, V13hs, silentI, silentQ);
		
		Pattern verseChordsPartial = new Pattern();
		//Measures 1 - 4
		addMeasure(verseChordsPartial, ii9qis, V13hs);
		addMeasure(verseChordsPartial, I7w);
		addMeasure(verseChordsPartial, ii9h, V13h);
		addMeasure(verseChordsPartial, I7w);
		
		//Measures 5 - 8
		addMeasure(verseChordsPartial, ii7h, V13h);
		addMeasure(verseChordsPartial, iii7h, Viih);
		addMeasure(verseChordsPartial, ii11w);
		addMeasure(verseChordsPartial, V13hi, silentI, silentQ);
		
		Pattern outroChords = new Pattern();
		
		addMeasure(outroChords, ii9h, V13h);
		addMeasure(outroChords, iii7h, V7b13Rolled);
		addMeasure(outroChords, ii7h ,iiHalfDim7h);
		addMeasure(outroChords, DbFinalChord);
		
	
		// Lead Melody
		leadMelody.add(wholeRest);
		leadMelody.add(twoNotes);
		leadMelody.add(verse1);
		leadMelody.add(chorus);
		leadMelody.add(new Pattern("I[" + soloInstrument + "]"));
		leadMelody.add(solo);
		leadMelody.add(new Pattern("I[" + leadInstrument + "]"));
		leadMelody.add(twoNotes);
		leadMelody.add(verse2);
		leadMelody.add(chorus);
		
		leadMelody.add(singleNote);
		leadMelody.add(outro);
		leadMelody.add(wholeRest);
		
		// Complimentary Melody
		complimentMelody.add(wholeRest);
		complimentMelody.add(twoNotes);
		complimentMelody.add(verse1);
		complimentMelody.add(chorus);
		complimentMelody.add(new Pattern("I[" + soloInstrumentBackUp + "] :CON(7, " + soloBackUpVolume + ")"));
		complimentMelody.add(solo);
		complimentMelody.add(new Pattern("I[" + complimentInstrument + "] :CON(7, " + complimentVolume + ") "));
		complimentMelody.add(twoNotes);
		complimentMelody.add(verse2);
		complimentMelody.add(chorus);
		
		complimentMelody.add(singleNote);
		complimentMelody.add(outro);
		complimentMelody.add(wholeRest);
		
		// Bass Beat
		bassBeat.add(wholeRest);
		bassBeat.add(silentBass);
		bassBeat.add(verseChords);
		bassBeat.add(chorusChords);
		bassBeat.add(soloChords);
		bassBeat.add(silentBass);
		bassBeat.add(verseChordsPartial);
		bassBeat.add(chorusChords);
		
		bassBeat.add(singleRest);
		bassBeat.add(outroChords);
		bassBeat.add(wholeRest);

		// New Patterns for the complete layers
		Pattern leadMelodyWhole = new Pattern();
		Pattern complimentMelodyWhole = new Pattern();
		Pattern bassMelodyWhole = new Pattern();
		
		// Adjustments to the layers
		leadMelodyWhole.setVoice(0).setTempo(tempo).setInstrument(leadInstrument).add(":CON(7," + leadVolume + ") ");
		complimentMelodyWhole.setVoice(1).setTempo(tempo).setInstrument(complimentInstrument).add(":CON(7," + complimentVolume + ") ");
		bassMelodyWhole.setVoice(2).setTempo(tempo).setInstrument(bassInstrument).add(":CON(7," + bassVolume + ") ");
		
		// Appending all the parts to the layers
		for (Pattern section : leadMelody) {
			leadMelodyWhole.add(section).add(" ");
		}
		
		for (Pattern section : complimentMelody) {
			complimentMelodyWhole.add(section).add(" ");
		}
		
		for (Pattern section : bassBeat) {
			bassMelodyWhole.add(section).add(" ");
		}

		//Created a new player & plays it
        Player player = new Player();
        player.play(leadMelodyWhole, complimentMelodyWhole, bassMelodyWhole);
        
        Pattern fromTheStartComplete = new Pattern(leadMelodyWhole, complimentMelodyWhole, bassMelodyWhole);
        
        MidiFileManager.savePatternToMidi(fromTheStartComplete, new File("FromTheStart.mid"));
        System.out.println("Saved FromTheStart.mid");
    }
}

/*
 * LYRICS to From the Start: 
 * 
Don't you notice how
I get quiet when there's no one else around?
Me and you and awkward silence
Don't you dare look at me that way
I don't need reminders of how you don't feel the same


Oh, the burning pain
Listening to you harp on 'bout some new soulmate
"She's so perfect, " blah, blah, blah
Oh, how I wish you'll wake up one day
Run to me, confess your love, at least just let me say


That when I talk to you, oh, Cupid walks right through
And shoots an arrow through my heart
And I sound like a loon, but don't you feel it too?
Confess I loved you from the start

[Instrumental

Ba-yah-ba-da, ba-ba-da-ba-da
Yah-da-da-da, ba-yah-di-yah-ba-da
Ba-bi-yah-da-da-da-da-ba-di
Ba-bi-yah-da-bi-yah-da-da

]

What's a girl to do?
Lying on my bed, staring into the blue
Unrequited, terrifying
Love is driving me a bit insane
Have to get this off my chest
I'm telling you today


That when I talk to you, oh, Cupid walks right through
And shoots an arrow through my heart
And I sound like a loon, but don't you feel it too?
Confess I loved you from the start

Confess I loved you
Just thinking of you
I know I've loved you from the start
 
 */
