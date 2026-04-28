import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class MusicForGame {

	private Clip clip;

	public void playMusic(){
		try{
			File file = new File("/Users/masonmau/Desktop/Personal Projects/MusicForGame/Nebula - The Grey Room _ Density & Time.wav");
			AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
			clip = AudioSystem.getClip();
			clip.open(audioStream);

			clip.start();
		}catch(UnsupportedAudioFileException |IOException |
			   LineUnavailableException e){
			System.out.println("Error with music (MusicForGame");
		}
	}

	public void loopMusic(){
		if(clip != null){
			clip.loop(Clip.LOOP_CONTINUOUSLY);
		}
	}
}



