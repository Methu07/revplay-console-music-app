package com.revplay.service;

import java.util.List;
import java.util.Scanner;

import com.revplay.dao.SongDAO;
import com.revplay.dao.HistoryDAO;
import com.revplay.model.Song;
import com.revplay.player.MusicPlayer;

public class PlayerService {

    private SongDAO songDAO = new SongDAO();
    private HistoryDAO historyDAO = new HistoryDAO();
    private MusicPlayer musicPlayer;

    /* =====================================================
       ENTRY METHOD — USER SEARCHES & SELECTS SONG
       ===================================================== */
    public void startPlayer(int userId, Scanner sc) {

        System.out.print("Enter song name or artist keyword: ");
        String keyword = sc.nextLine();

        List<Song> songs = songDAO.searchSongsForPlayback(keyword);

        if (songs.isEmpty()) {
            System.out.println("❌ No songs found.");
            return;
        }

        System.out.println("\n🎧 Available Songs:");
        for (Song s : songs) {
            System.out.println(
                    s.getSongId() + " | " +
                    s.getTitle() + " | " +
                    s.getArtistName()
            );
        }

        System.out.print("\nEnter Song ID to play: ");
        int selectedId = sc.nextInt();
        sc.nextLine();

        Song selectedSong = null;
        for (Song s : songs) {
            if (s.getSongId() == selectedId) {
                selectedSong = s;
                break;
            }
        }

        if (selectedSong == null) {
            System.err.println("❌ Invalid selection.");
            return;
        }

        playSong(userId, selectedSong, sc);
    }

    /* =====================================================
       PLAYER SIMULATION
       ===================================================== */
    public void playSong(int userId, Song song, Scanner sc) {


        // Update analytics
        songDAO.incrementPlayCount(song.getSongId());

        try {
            if (userId > 0) {
                historyDAO.addHistory(userId, song.getSongId());
            }
        } catch (Exception e) {
            System.out.println("⚠ Could not record history.");
        }

        boolean playing = true;

        while (playing) {
            System.out.println("1. Play");
            System.out.println("2. Pause");
            System.out.println("3. Skip");
            System.out.println("4. Repeat");
            System.out.println("5. Back");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
            
            case 1:
                if (musicPlayer == null) {
                    musicPlayer = new MusicPlayer(song.getFilepath());
                }
                musicPlayer.play();   // always starts playing
                System.out.println("▶ Playing: " + song.getTitle());
                break;

            case 2:
                if (musicPlayer != null) {
                    musicPlayer.pause();
                }
                System.out.println("⏸ Paused");
                break;

            case 3:
                if (musicPlayer != null) {
                    musicPlayer.stop();
                    musicPlayer = null;
                }
                System.out.println("⏭ Skipped");
                playing = false;
                break;

            case 4:
                if (musicPlayer != null) {
                    musicPlayer.repeat(true);
                }
                System.out.println("🔁 Repeat ON");
                break;
                
            case 5: 
            	return;
            	
            default:
                System.err.println("❌ Invalid choice!");
        }
        }
    }

	private int getIntInput(Scanner sc) {
	    while (true) {
	        try {
	            String input = sc.nextLine().trim();
	            return Integer.parseInt(input);
	        } catch (NumberFormatException e) {
	            System.err.print("❌ Please enter a valid number: ");
	        }
	    }
	}
}

