package com.example.istreamapp;

// These imports are needed for Room
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

// This DAO handles database operations for playlist videos
@Dao
public interface PlaylistDao {

    // This inserts a playlist item
    @Insert
    void insert(PlaylistVideo playlistVideo);

    // This gets all playlist items for one user
    @Query("SELECT * FROM playlist_table WHERE userId = :userId")
    List<PlaylistVideo> getVideosByUserId(int userId);
}