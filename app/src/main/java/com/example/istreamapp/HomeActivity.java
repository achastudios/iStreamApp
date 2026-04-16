package com.example.istreamapp;

// These imports are needed for activity actions
import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

// This import is needed for AppCompatActivity
import androidx.appcompat.app.AppCompatActivity;

// This activity shows the player and playlist buttons
public class HomeActivity extends AppCompatActivity {

    // These variables connect to the XML views
    EditText url_input;
    Button play_button, add_playlist_button, my_playlist_button, logout_button;
    WebView youtube_player;

    // This stores the database instance
    AppDatabase database;

    @SuppressLint("SetJavaScriptEnabled")
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        // This runs when the activity starts
        super.onCreate(savedInstanceState);

        // This connects this Java file to activity_home.xml
        setContentView(R.layout.activity_home);

        // These lines connect Java variables to XML ids
        url_input = findViewById(R.id.url_input);
        play_button = findViewById(R.id.play_button);
        add_playlist_button = findViewById(R.id.add_playlist_button);
        my_playlist_button = findViewById(R.id.my_playlist_button);
        logout_button = findViewById(R.id.logout_button);
        youtube_player = findViewById(R.id.youtube_player);

        // This gets the database
        database = AppDatabase.getInstance(this);

        // This enables JavaScript for the YouTube iframe
        WebSettings settings = youtube_player.getSettings();
        settings.setJavaScriptEnabled(true);

        // This checks if a playlist URL was sent back to this screen
        String selectedUrl = getIntent().getStringExtra("selected_url");
        if (selectedUrl != null) {
            url_input.setText(selectedUrl);
        }

        // This runs when the play button is clicked
        play_button.setOnClickListener(v -> {

            // This gets the entered URL
            String url = url_input.getText().toString().trim();

            // This checks if the URL is empty
            if (TextUtils.isEmpty(url)) {
                Toast.makeText(this, "Please enter a YouTube URL", Toast.LENGTH_SHORT).show();
                return;
            }

            // This checks if the URL is valid
            if (!isValidYoutubeUrl(url)) {
                Toast.makeText(this, "Invalid YouTube URL", Toast.LENGTH_SHORT).show();
                return;
            }

            // This extracts the video id
            String videoId = extractVideoId(url);

            // This loads the YouTube player
            loadYoutubeVideo(videoId);
        });

        // This runs when the add to playlist button is clicked
        add_playlist_button.setOnClickListener(v -> {

            // This gets the entered URL
            String url = url_input.getText().toString().trim();

            // This checks if the URL is valid
            if (!isValidYoutubeUrl(url)) {
                Toast.makeText(this, "Enter a valid YouTube URL first", Toast.LENGTH_SHORT).show();
                return;
            }

            // This gets the current user id
            int currentUserId = SessionManager.getUserId(this);

            // This creates the playlist item
            PlaylistVideo playlistVideo = new PlaylistVideo(currentUserId, url);

            // This saves the playlist item into Room
            database.playlistDao().insert(playlistVideo);

            // This shows a success message
            Toast.makeText(this, "Video added to playlist", Toast.LENGTH_SHORT).show();
        });

        // This opens the playlist screen
        my_playlist_button.setOnClickListener(v -> {
            startActivity(new Intent(this, PlaylistActivity.class));
        });

        // This logs out the current user
        logout_button.setOnClickListener(v -> {
            SessionManager.logout(this);
            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
    }

    // This method checks if the URL is a YouTube link
    private boolean isValidYoutubeUrl(String url) {
        return url.contains("youtube.com/watch?v=") || url.contains("youtu.be/");
    }

    // This method extracts the video id from the URL
    private String extractVideoId(String url) {

        // This checks for the standard YouTube link
        if (url.contains("watch?v=")) {
            String videoPart = url.substring(url.indexOf("v=") + 2);

            // This removes extra parameters if they exist
            if (videoPart.contains("&")) {
                videoPart = videoPart.substring(0, videoPart.indexOf("&"));
            }

            return videoPart;
        }

        // This checks for the short YouTube link
        if (url.contains("youtu.be/")) {
            String videoPart = url.substring(url.lastIndexOf("/") + 1);

            // This removes extra parameters if they exist
            if (videoPart.contains("?")) {
                videoPart = videoPart.substring(0, videoPart.indexOf("?"));
            }

            return videoPart;
        }

        return "";
    }

    // This method loads the YouTube video into the WebView
    private void loadYoutubeVideo(String videoId) {

        // This creates the embedded HTML player
        String html = "<html><body style='margin:0;padding:0;'>" +
                "<iframe width='100%' height='100%' src='https://www.youtube.com/embed/" + videoId + "'" +
                " frameborder='0' allowfullscreen></iframe>" +
                "</body></html>";

        // This loads the player into the WebView
        youtube_player.loadData(html, "text/html", "utf-8");
    }
}