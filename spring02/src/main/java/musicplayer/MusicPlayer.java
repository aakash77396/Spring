package musicplayer;

public class MusicPlayer {
	private String songName;
	
	public MusicPlayer() {
		System.out.println("Music Player Object Created");
	}

	public void setSongName(String songName) {
		this.songName = songName;
	}
	
	public void init() {
		System.out.println("Music Player Initialized");
	}
	
	public void playSong() {
		System.out.println(this.songName + " playing");
	}
	
	
	
	public void destroyMusicPlayer() {
		System.out.println("Music Player Resources Released");
	}

	@Override
	public String toString() {
		return "MusicPlayer [Playing song: " + songName + "]";
	}
	
	
}
