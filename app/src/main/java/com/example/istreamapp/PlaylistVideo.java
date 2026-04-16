package com.example.istreamapp;

// These imports are needed for Room
import androidx.room.Entity;
import androidx.room.PrimaryKey;

// This creates the playlist table in Room
@Entity(tableName = "playlist_table")
public class PlaylistVideo {

    // This is the id for each playlist item
    @PrimaryKey(autoGenerate = true)
    public int id;

    // These are the playlist details
    public int userId;
    public String videoUrl;

    // This constructor sets the playlist values
    public PlaylistVideo(int userId, String videoUrl) {
        this.userId = userId;
        this.videoUrl = videoUrl;
    }
}