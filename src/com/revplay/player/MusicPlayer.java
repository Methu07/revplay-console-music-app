package com.revplay.player;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import javazoom.jl.player.Player;


public class MusicPlayer {
	private Player player;
	private FileInputStream fis;
	private BufferedInputStream bis;
	
	 private String filePath;
	    private long pauseLocation;
	    private long songLength;
	    private boolean paused = false;


	    private boolean repeat = false;
	    public MusicPlayer(String filePath) {
	        this.filePath = filePath;
	    }
		public void play() {
		    try {
		        if (filePath == null) {
		            System.out.println("❌ filePath is null inside MusicPlayer");
		            return;
		        }

		        // Always start fresh
		        fis = new FileInputStream(filePath);
		        bis = new BufferedInputStream(fis);
		        player = new Player(bis);

		        new Thread(() -> {
		            try {
		                player.play();
		            } catch (Exception e) {
		                e.printStackTrace();
		            }
		        }).start();

		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		}
		public void pause(){
		    if (player != null) {
		        player.close();   // stop current playback
		    }
    }

    public void resume() {
        try {
            fis = new FileInputStream(filePath);
            bis = new BufferedInputStream(fis);
            player = new Player(bis);
            fis.skip(songLength - pauseLocation);

            new Thread(() -> {
                try {
                    player.play();
                    if (repeat) play();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }).start();

        } catch (Exception e) {
            e.printStackTrace();
        }
			
		}
	public void stop() {
		repeat = false;
        paused = false;
        if (player != null) player.close();
		
	}

	public void repeat(boolean value) {
		// TODO Auto-generated method stub
		this.repeat = value;
		
	}
}
