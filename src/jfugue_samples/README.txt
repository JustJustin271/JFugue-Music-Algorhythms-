
======================

These are the official example programs written by JFugue's author,
David Koelle. They come from the JFugue 5.0.9 source release (jfugue.org)
and are licensed under the Apache License, version 2.0
(see LICENSE-Apache-2.0.txt in this folder).

  website/  the examples shown on the JFugue website
  book/     examples from "The Complete Guide to JFugue"

Changes made for this class:
- Each file's package name now starts with "jfugue_samples." so the samples
  sit together in one folder of the starter project.
- In TryThis.java and AdvancedChordProgressions.java, "$_" is now written "$!".
  JFugue 5.0.8 changed this, and "$_" crashes in 5.0.9.
- In CrabCanon.java, a curly apostrophe in a comment is now a plain one.

Good ones to start with (all of these play music when you run them):
  website/HelloWorld, HelloWorld2, HelloWorld3, HelloWorld4
  website/IntroToPatterns, IntroToPatterns2      building music from Pattern objects
  website/IntroToChordProgressions1              chord progressions such as "I IV V"
  website/AdvancedChordProgressions              playing chords as arpeggios
  website/TwelveBarBlues                         a twelve-bar blues in a few lines
  website/IntroToRhythms, IntroductionToRhythms2,
  website/AdvancedRhythms, AdvancedRhythms2      drum beats with the Rhythm class
  website/TryThis                                chords and drums in one line of code
  book/CrabCanon                                 Bach's Crab Canon: a melody played
                                                 forward and backward at the same time
  book/LSystemMusic                              music that grows from rewriting rules
  book/JFugueCookbook                            short recipes
  book/VirtualInstrument                         opens a window: click and hold the
                                                 colored boxes to play notes

These need something extra before they will run:
  website/SeeMidi, ParserDemo, MyParserListenerDemo, ChainingParserListenerDemo,
  book/InstrumentToolExample
      read a MIDI file. Change the file name in the code to a .mid file you
      have, such as the one your own song saves.
  website/LoadJFugueFile
      loads a file named beethoven.jfugue. Make one first with
      pattern.save(new File("beethoven.jfugue")).
  website/RealtimeExample
      type commands in the Console while it runs.
  book/ChordGame
      needs a MIDI keyboard plugged into the computer.
