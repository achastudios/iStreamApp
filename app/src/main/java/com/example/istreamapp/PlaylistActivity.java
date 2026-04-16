package com.example.istreamapp;

// These imports are needed for activity actions
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

// These imports are needed for RecyclerView
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

// This activity shows the saved playlist for the logged-in user
public class PlaylistActivity extends AppCompatActivity implements OnPlaylistClickListener {

    // These variables connect to the XML views
    RecyclerView recycler_view;
    Button logout_button;

    // This stores the database instance
    AppDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        // This runs when the activity starts
        super.onCreate(savedInstanceState);

        // This connects this Java file to activity_playlist.xml
        setContentView(R.layout.activity_playlist);

        // These lines connect Java variables to XML ids
        recycler_view = findViewById(R.id.recycler_view);
        logout_button = findViewById(R.id.logout_button);

        // This gets the database
        database = AppDatabase.getInstance(this);

        // This sets the layout manager
        recycler_view.setLayoutManager(new LinearLayoutManager(this));

        // This gets the current user id
        int currentUserId = SessionManager.getUserId(this);

        // This gets the saved videos for the current user
        List<PlaylistVideo> playlistList = database.playlistDao().getVideosByUserId(currentUserId);

        // This creates the adapter
        PlaylistAdapter adapter = new PlaylistAdapter(playlistList, this);

        // This connects the adapter to the RecyclerView
        recycler_view.setAdapter(adapter);

        // This logs out the current user
        logout_button.setOnClickListener(v -> {
            SessionManager.logout(this);
            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
    }

    @Override
    public void onPlaylistClick(String videoUrl) {

        // This sends the clicked URL back to the home screen
        Intent intent = new Intent(this, HomeActivity.class);
        intent.putExtra("selected_url", videoUrl);
        startActivity(intent);
    }
}